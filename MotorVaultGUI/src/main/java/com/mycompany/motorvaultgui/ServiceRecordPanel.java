package com.mycompany.motorvaultgui;

public class ServiceRecordPanel extends javax.swing.JPanel {

    public ServiceRecordPanel() {
        initComponents();
    }

    private static final String SELECT = "select service_no, vin, to_char(service_date, 'DD-MM-YYYY') service_date, service_type, cost, description from service_record";
    private Object[] oldKey;

    private void load() {
        try {
            DB.fillCombo(cmbVehicle, false, "select vin, model from vehicle order by vin");
            DB.fillCombo(cmbEmployee, false, "select emp_id, first_name || ' ' || last_name from employee order by emp_id");
            DB.fillTable(tbl, SELECT + " where upper(service_no || ' ' || vin || ' ' || service_type || ' ' || description) like upper(?) order by vin, service_no", "%" + txtSearch.getText().trim() + "%");
        } catch (Exception e) {
            DB.error(this, e);
        }
        clear();
    }

    private void clear() {
        txtServiceNo.setText("");
        DB.selectKey(cmbVehicle, null);
        txtServiceDate.setText("");
        DB.selectKey(cmbServiceType, null);
        txtCost.setText("");
        txtDescription.setText("");
        DB.selectKey(cmbEmployee, null);
        txtHours.setText("");
        tbl.clearSelection();
        oldKey = null;
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        pnlSearch = new javax.swing.JPanel();
        lblSearch = new javax.swing.JLabel();
        txtSearch = new javax.swing.JTextField();
        btnSearch = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        tbl = new javax.swing.JTable();
        pnlBottom = new javax.swing.JPanel();
        pnlFields = new javax.swing.JPanel();
        lblServiceNo = new javax.swing.JLabel();
        txtServiceNo = new javax.swing.JTextField();
        lblVehicle = new javax.swing.JLabel();
        cmbVehicle = new javax.swing.JComboBox<>();
        lblServiceDate = new javax.swing.JLabel();
        txtServiceDate = new javax.swing.JTextField();
        lblServiceType = new javax.swing.JLabel();
        cmbServiceType = new javax.swing.JComboBox<>();
        lblCost = new javax.swing.JLabel();
        txtCost = new javax.swing.JTextField();
        lblDescription = new javax.swing.JLabel();
        txtDescription = new javax.swing.JTextField();
        lblEmployee = new javax.swing.JLabel();
        cmbEmployee = new javax.swing.JComboBox<>();
        lblHours = new javax.swing.JLabel();
        txtHours = new javax.swing.JTextField();
        pnlButtons = new javax.swing.JPanel();
        btnInsert = new javax.swing.JButton();
        btnUpdate = new javax.swing.JButton();
        btnDelete = new javax.swing.JButton();
        btnClear = new javax.swing.JButton();

        addComponentListener(new java.awt.event.ComponentAdapter() {
            public void componentShown(java.awt.event.ComponentEvent evt) {
                formComponentShown(evt);
            }
        });
        setLayout(new java.awt.BorderLayout());

        pnlSearch.setLayout(new java.awt.FlowLayout(java.awt.FlowLayout.LEFT));

        lblSearch.setText("Search:");
        pnlSearch.add(lblSearch);

        txtSearch.setColumns(20);
        pnlSearch.add(txtSearch);

        btnSearch.setText("Search");
        btnSearch.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnSearchActionPerformed(evt);
            }
        });
        pnlSearch.add(btnSearch);

        add(pnlSearch, java.awt.BorderLayout.NORTH);

        tbl.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tblMouseClicked(evt);
            }
        });
        jScrollPane1.setViewportView(tbl);

        add(jScrollPane1, java.awt.BorderLayout.CENTER);

        pnlBottom.setLayout(new java.awt.BorderLayout());

        pnlFields.setLayout(new java.awt.GridLayout(0, 4, 8, 6));

        lblServiceNo.setText("Service number:");
        pnlFields.add(lblServiceNo);
        pnlFields.add(txtServiceNo);

        lblVehicle.setText("Vehicle:");
        pnlFields.add(lblVehicle);
        pnlFields.add(cmbVehicle);

        lblServiceDate.setText("Service date (DD-MM-YYYY):");
        pnlFields.add(lblServiceDate);
        pnlFields.add(txtServiceDate);

        lblServiceType.setText("Service type:");
        pnlFields.add(lblServiceType);

        cmbServiceType.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "MAINTENANCE", "REPAIR", "INSPECTION", "DETAILING", "WARRANTY" }));
        pnlFields.add(cmbServiceType);

        lblCost.setText("Cost:");
        pnlFields.add(lblCost);
        pnlFields.add(txtCost);

        lblDescription.setText("Description (optional):");
        pnlFields.add(lblDescription);
        pnlFields.add(txtDescription);

        lblEmployee.setText("Employee (insert only):");
        pnlFields.add(lblEmployee);
        pnlFields.add(cmbEmployee);

        lblHours.setText("Hours (insert only):");
        pnlFields.add(lblHours);
        pnlFields.add(txtHours);

        pnlBottom.add(pnlFields, java.awt.BorderLayout.CENTER);

        pnlButtons.setLayout(new java.awt.FlowLayout(java.awt.FlowLayout.LEFT));

        btnInsert.setText("Insert");
        btnInsert.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnInsertActionPerformed(evt);
            }
        });
        pnlButtons.add(btnInsert);

        btnUpdate.setText("Update");
        btnUpdate.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnUpdateActionPerformed(evt);
            }
        });
        pnlButtons.add(btnUpdate);

        btnDelete.setText("Delete");
        btnDelete.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnDeleteActionPerformed(evt);
            }
        });
        pnlButtons.add(btnDelete);

        btnClear.setText("Clear");
        btnClear.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnClearActionPerformed(evt);
            }
        });
        pnlButtons.add(btnClear);

        pnlBottom.add(pnlButtons, java.awt.BorderLayout.SOUTH);

        add(pnlBottom, java.awt.BorderLayout.SOUTH);
    }// </editor-fold>//GEN-END:initComponents

    private void formComponentShown(java.awt.event.ComponentEvent evt) {//GEN-FIRST:event_formComponentShown
        if (!java.beans.Beans.isDesignTime()) {
            load();
        }
    }//GEN-LAST:event_formComponentShown

    private void btnSearchActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnSearchActionPerformed
        load();
    }//GEN-LAST:event_btnSearchActionPerformed

    private void tblMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tblMouseClicked
        if (tbl.getSelectedRow() < 0) {
            return;
        }
        txtServiceNo.setText(DB.cell(tbl, 0));
        DB.selectKey(cmbVehicle, DB.cell(tbl, 1));
        txtServiceDate.setText(DB.cell(tbl, 2));
        DB.selectKey(cmbServiceType, DB.cell(tbl, 3));
        txtCost.setText(DB.cell(tbl, 4));
        txtDescription.setText(DB.cell(tbl, 5));
        oldKey = new Object[] {DB.cell(tbl, 0), DB.cell(tbl, 1)};
    }//GEN-LAST:event_tblMouseClicked

    private void btnInsertActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnInsertActionPerformed
        try {
            Object[] service = {DB.integer(txtServiceNo, "Service number", true), DB.required(cmbVehicle, "Vehicle"),
                DB.date(txtServiceDate, "Service date", true), DB.required(cmbServiceType, "Service type"),
                DB.decimal(txtCost, "Cost", true), DB.text(txtDescription, "Description", false)};
            Object[] work = {service[1], service[0], DB.required(cmbEmployee, "Employee"), DB.decimal(txtHours, "Hours", true)};
            java.sql.Connection con = DB.getConnection();
            con.setAutoCommit(false);
            try {
                DB.update("insert into service_record values (?, ?, ?, ?, ?, ?)", service);
                DB.update("insert into works_on values (?, ?, ?, ?)", work);
                con.commit();
            } catch (Exception e) {
                con.rollback();
                throw e;
            } finally {
                con.setAutoCommit(true);
            }
            DB.info(this, "Row inserted.");
            load();
        } catch (Exception e) {
            DB.error(this, e);
        }
    }//GEN-LAST:event_btnInsertActionPerformed

    private void btnUpdateActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnUpdateActionPerformed
        if (oldKey == null) {
            DB.info(this, "Select a row in the table first.");
            return;
        }
        try {
            DB.update("update service_record set service_no = ?, vin = ?, service_date = ?, service_type = ?, cost = ?, description = ? where service_no = ? and vin = ?",
                    DB.integer(txtServiceNo, "Service number", true),
                    DB.required(cmbVehicle, "Vehicle"),
                    DB.date(txtServiceDate, "Service date", true),
                    DB.required(cmbServiceType, "Service type"),
                    DB.decimal(txtCost, "Cost", true),
                    DB.text(txtDescription, "Description", false),
                    oldKey[0],
                    oldKey[1]);
            DB.info(this, "Row updated.");
            load();
        } catch (Exception e) {
            DB.error(this, e);
        }
    }//GEN-LAST:event_btnUpdateActionPerformed

    private void btnDeleteActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnDeleteActionPerformed
        if (oldKey == null) {
            DB.info(this, "Select a row in the table first.");
            return;
        }
        if (!DB.confirm(this, "Delete the selected service record and its work entries?")) {
            return;
        }
        try {
            DB.update("delete from service_record where service_no = ? and vin = ?",
                    oldKey[0],
                    oldKey[1]);
            DB.info(this, "Row deleted.");
            load();
        } catch (Exception e) {
            DB.error(this, e);
        }
    }//GEN-LAST:event_btnDeleteActionPerformed

    private void btnClearActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnClearActionPerformed
        clear();
    }//GEN-LAST:event_btnClearActionPerformed

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnClear;
    private javax.swing.JButton btnDelete;
    private javax.swing.JButton btnInsert;
    private javax.swing.JButton btnSearch;
    private javax.swing.JButton btnUpdate;
    private javax.swing.JComboBox<String> cmbEmployee;
    private javax.swing.JComboBox<String> cmbServiceType;
    private javax.swing.JComboBox<String> cmbVehicle;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JLabel lblCost;
    private javax.swing.JLabel lblDescription;
    private javax.swing.JLabel lblEmployee;
    private javax.swing.JLabel lblHours;
    private javax.swing.JLabel lblSearch;
    private javax.swing.JLabel lblServiceDate;
    private javax.swing.JLabel lblServiceNo;
    private javax.swing.JLabel lblServiceType;
    private javax.swing.JLabel lblVehicle;
    private javax.swing.JPanel pnlBottom;
    private javax.swing.JPanel pnlButtons;
    private javax.swing.JPanel pnlFields;
    private javax.swing.JPanel pnlSearch;
    private javax.swing.JTable tbl;
    private javax.swing.JTextField txtCost;
    private javax.swing.JTextField txtDescription;
    private javax.swing.JTextField txtHours;
    private javax.swing.JTextField txtSearch;
    private javax.swing.JTextField txtServiceDate;
    private javax.swing.JTextField txtServiceNo;
    // End of variables declaration//GEN-END:variables
}
