package com.mycompany.motorvaultgui;

import java.awt.Component;
import java.io.FileReader;
import java.io.IOException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.ResultSetMetaData;
import java.sql.SQLException;
import java.sql.Types;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Properties;
import java.util.Vector;
import javax.swing.JComboBox;
import javax.swing.JOptionPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.table.DefaultTableModel;

public class DB {

    private static Connection con;

    public static Connection getConnection() throws SQLException {
        if (con == null || con.isClosed()) {
            Properties settings = new Properties();
            try (FileReader reader = new FileReader("db.properties")) {
                settings.load(reader);
            } catch (IOException e) {
                throw new SQLException("Could not read db.properties. Copy db.properties.example to db.properties and fill it in.");
            }
            con = DriverManager.getConnection(settings.getProperty("url"), settings.getProperty("user"), settings.getProperty("password"));
        }
        return con;
    }

    public static PreparedStatement prepare(String sql, Object... params) throws SQLException {
        PreparedStatement ps = getConnection().prepareStatement(sql);
        for (int i = 0; i < params.length; i++) {
            if (params[i] == null) {
                ps.setNull(i + 1, Types.VARCHAR);
            } else {
                ps.setObject(i + 1, params[i]);
            }
        }
        return ps;
    }

    public static int update(String sql, Object... params) throws SQLException {
        try (PreparedStatement ps = prepare(sql, params)) {
            return ps.executeUpdate();
        }
    }

    public static void fillTable(JTable table, String sql, Object... params) throws SQLException {
        try (PreparedStatement ps = prepare(sql, params); ResultSet rs = ps.executeQuery()) {
            ResultSetMetaData md = rs.getMetaData();
            Vector<String> columns = new Vector<>();
            for (int i = 1; i <= md.getColumnCount(); i++) {
                columns.add(md.getColumnLabel(i));
            }
            Vector<Vector<Object>> rows = new Vector<>();
            while (rs.next()) {
                Vector<Object> row = new Vector<>();
                for (int i = 1; i <= md.getColumnCount(); i++) {
                    row.add(rs.getObject(i));
                }
                rows.add(row);
            }
            table.setModel(new DefaultTableModel(rows, columns) {
                @Override
                public boolean isCellEditable(int row, int column) {
                    return false;
                }
            });
        }
    }

    public static void fillCombo(JComboBox<String> box, boolean blank, String sql, Object... params) throws SQLException {
        box.removeAllItems();
        if (blank) {
            box.addItem("");
        }
        try (PreparedStatement ps = prepare(sql, params); ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                box.addItem(rs.getString(1).trim() + " - " + rs.getString(2));
            }
        }
    }

    public static String key(JComboBox<String> box) {
        Object item = box.getSelectedItem();
        if (item == null || item.toString().isEmpty()) {
            return null;
        }
        return item.toString().split(" - ")[0];
    }

    public static void selectKey(JComboBox<String> box, Object value) {
        box.setSelectedIndex(-1);
        if (value == null) {
            if (box.getItemCount() > 0 && box.getItemAt(0).isEmpty()) {
                box.setSelectedIndex(0);
            }
            return;
        }
        for (int i = 0; i < box.getItemCount(); i++) {
            if (box.getItemAt(i).equals(value.toString().trim()) || box.getItemAt(i).startsWith(value.toString().trim() + " - ")) {
                box.setSelectedIndex(i);
            }
        }
    }

    public static String cell(JTable table, int column) {
        Object value = table.getValueAt(table.getSelectedRow(), column);
        return value == null ? "" : value.toString().trim();
    }

    public static String text(JTextField field, String name, boolean required) {
        String value = field.getText().trim();
        if (required && value.isEmpty()) {
            throw new IllegalArgumentException(name + " is required.");
        }
        return value.isEmpty() ? null : value;
    }

    public static Integer integer(JTextField field, String name, boolean required) {
        String value = text(field, name, required);
        if (value == null) {
            return null;
        }
        if (!value.matches("\\d+")) {
            throw new IllegalArgumentException(name + " must be a whole number.");
        }
        return Integer.valueOf(value);
    }

    public static Double decimal(JTextField field, String name, boolean required) {
        String value = text(field, name, required);
        if (value == null) {
            return null;
        }
        if (!value.matches("\\d+(\\.\\d+)?")) {
            throw new IllegalArgumentException(name + " must be a number.");
        }
        return Double.valueOf(value);
    }

    public static java.sql.Date date(JTextField field, String name, boolean required) {
        String value = text(field, name, required);
        if (value == null) {
            return null;
        }
        SimpleDateFormat format = new SimpleDateFormat("dd-MM-yyyy");
        format.setLenient(false);
        try {
            if (!value.matches("\\d{2}-\\d{2}-\\d{4}")) {
                throw new ParseException(value, 0);
            }
            return new java.sql.Date(format.parse(value).getTime());
        } catch (ParseException e) {
            throw new IllegalArgumentException(name + " must be a valid date in DD-MM-YYYY format.");
        }
    }

    public static String vin(JTextField field) {
        String value = text(field, "VIN", true);
        if (!value.matches("[A-Z0-9]{17}")) {
            throw new IllegalArgumentException("VIN must be exactly 17 capital letters or digits.");
        }
        return value;
    }

    public static String phone(JTextField field, String name) {
        String value = text(field, name, true);
        if (!value.matches("\\+?[0-9]{7,15}")) {
            throw new IllegalArgumentException(name + " must be 7 to 15 digits, optionally starting with +.");
        }
        return value;
    }

    public static String email(JTextField field) {
        String value = text(field, "Email", true);
        if (!value.contains("@")) {
            throw new IllegalArgumentException("Email must contain @.");
        }
        return value;
    }

    public static String required(JComboBox<String> box, String name) {
        String value = key(box);
        if (value == null) {
            throw new IllegalArgumentException(name + " is required.");
        }
        return value;
    }

    public static boolean confirm(Component parent, String message) {
        return JOptionPane.showConfirmDialog(parent, message, "Confirm", JOptionPane.YES_NO_OPTION) == JOptionPane.YES_OPTION;
    }

    public static void error(Component parent, Exception e) {
        String message = e.getMessage();
        if (e instanceof SQLException && message != null) {
            message = message.split("\n")[0];
        }
        JOptionPane.showMessageDialog(parent, message, "Error", JOptionPane.ERROR_MESSAGE);
    }

    public static void info(Component parent, String message) {
        JOptionPane.showMessageDialog(parent, message);
    }
}
