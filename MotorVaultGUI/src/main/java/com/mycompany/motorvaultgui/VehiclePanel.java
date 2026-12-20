package com.mycompany.motorvaultgui;

public class VehiclePanel extends javax.swing.JPanel {

    public VehiclePanel() {
        initComponents();
    }

    private static final String SELECT = "select vin, model, year, extract(year from sysdate) - year vehicle_age, condition, color, mileage, price, branch_id, manufacturer_id from vehicle";
    private Object[] oldKey;

    private void load() {
        try {
            DB.fillCombo(cmbBranch, false, "select branch_id, branch_name from branch order by branch_id");
            DB.fillCombo(cmbManufacturer, false, "select manufacturer_id, name from manufacturer order by manufacturer_id");
            DB.fillTable(tbl, SELECT + " where upper(vin || ' ' || model || ' ' || condition || ' ' || color) like upper(?) order by vin", "%" + txtSearch.getText().trim() + "%");
        } catch (Exception e) {
            DB.error(this, e);
        }
        clear();
    }

    private void clear() {
        txtVin.setText("");
        txtModel.setText("");
        txtYear.setText("");
        DB.selectKey(cmbCondition, null);
        txtColor.setText("");
        txtMileage.setText("");
        txtPrice.setText("");
        DB.selectKey(cmbBranch, null);
        DB.selectKey(cmbManufacturer, null);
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
        lblVin = new javax.swing.JLabel();
        txtVin = new javax.swing.JTextField();
        lblModel = new javax.swing.JLabel();
        txtModel = new javax.swing.JTextField();
        lblYear = new javax.swing.JLabel();
        txtYear = new javax.swing.JTextField();
        lblCondition = new javax.swing.JLabel();
        cmbCondition = new javax.swing.JComboBox<>();
        lblColor = new javax.swing.JLabel();
        txtColor = new javax.swing.JTextField();
        lblMileage = new javax.swing.JLabel();
        txtMileage = new javax.swing.JTextField();
        lblPrice = new javax.swing.JLabel();
        txtPrice = new javax.swing.JTextField();
        lblBranch = new javax.swing.JLabel();
        cmbBranch = new javax.swing.JComboBox<>();
        lblManufacturer = new javax.swing.JLabel();
        cmbManufacturer = new javax.swing.JComboBox<>();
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

        lblVin.setText("VIN:");
        pnlFields.add(lblVin);
        pnlFields.add(txtVin);

        lblModel.setText("Model:");
        pnlFields.add(lblModel);
        pnlFields.add(txtModel);

        lblYear.setText("Year:");
        pnlFields.add(lblYear);
        pnlFields.add(txtYear);

        lblCondition.setText("Condition:");
        pnlFields.add(lblCondition);

        cmbCondition.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "NEW", "USED", "CERTIFIED" }));
        pnlFields.add(cmbCondition);

        lblColor.setText("Color:");
        pnlFields.add(lblColor);
        pnlFields.add(txtColor);

        lblMileage.setText("Mileage (blank = 0):");
        pnlFields.add(lblMileage);
        pnlFields.add(txtMileage);

        lblPrice.setText("Price:");
        pnlFields.add(lblPrice);
        pnlFields.add(txtPrice);

        lblBranch.setText("Branch:");
        pnlFields.add(lblBranch);
        pnlFields.add(cmbBranch);

        lblManufacturer.setText("Manufacturer:");
        pnlFields.add(lblManufacturer);
        pnlFields.add(cmbManufacturer);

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
        txtVin.setText(DB.cell(tbl, 0));
        txtModel.setText(DB.cell(tbl, 1));
        txtYear.setText(DB.cell(tbl, 2));
        DB.selectKey(cmbCondition, DB.cell(tbl, 4));
        txtColor.setText(DB.cell(tbl, 5));
        txtMileage.setText(DB.cell(tbl, 6));
        txtPrice.setText(DB.cell(tbl, 7));
        DB.selectKey(cmbBranch, DB.cell(tbl, 8));
        DB.selectKey(cmbManufacturer, DB.cell(tbl, 9));
        oldKey = new Object[] {DB.cell(tbl, 0)};
    }//GEN-LAST:event_tblMouseClicked

    private void btnInsertActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnInsertActionPerformed
        try {
            DB.update("insert into vehicle values (?, nvl(?, 0), ?, ?, ?, ?, ?, ?, ?)",
                    DB.vin(txtVin),
                    DB.integer(txtMileage, "Mileage", false),
                    DB.text(txtModel, "Model", true),
                    DB.integer(txtYear, "Year", true),
                    DB.required(cmbCondition, "Condition"),
                    DB.text(txtColor, "Color", true),
                    DB.decimal(txtPrice, "Price", true),
                    DB.required(cmbBranch, "Branch"),
                    DB.required(cmbManufacturer, "Manufacturer"));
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
            DB.update("update vehicle set vin = ?, mileage = nvl(?, 0), model = ?, year = ?, condition = ?, color = ?, price = ?, branch_id = ?, manufacturer_id = ? where vin = ?",
                    DB.vin(txtVin),
                    DB.integer(txtMileage, "Mileage", false),
                    DB.text(txtModel, "Model", true),
                    DB.integer(txtYear, "Year", true),
                    DB.required(cmbCondition, "Condition"),
                    DB.text(txtColor, "Color", true),
                    DB.decimal(txtPrice, "Price", true),
                    DB.required(cmbBranch, "Branch"),
                    DB.required(cmbManufacturer, "Manufacturer"),
                    oldKey[0]);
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
        if (!DB.confirm(this, "Delete the selected row?")) {
            return;
        }
        try {
            DB.update("delete from vehicle where vin = ?",
                    oldKey[0]);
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
    private javax.swing.JComboBox<String> cmbBranch;
    private javax.swing.JComboBox<String> cmbCondition;
    private javax.swing.JComboBox<String> cmbManufacturer;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JLabel lblBranch;
    private javax.swing.JLabel lblColor;
    private javax.swing.JLabel lblCondition;
    private javax.swing.JLabel lblManufacturer;
    private javax.swing.JLabel lblMileage;
    private javax.swing.JLabel lblModel;
    private javax.swing.JLabel lblPrice;
    private javax.swing.JLabel lblSearch;
    private javax.swing.JLabel lblVin;
    private javax.swing.JLabel lblYear;
    private javax.swing.JPanel pnlBottom;
    private javax.swing.JPanel pnlButtons;
    private javax.swing.JPanel pnlFields;
    private javax.swing.JPanel pnlSearch;
    private javax.swing.JTable tbl;
    private javax.swing.JTextField txtColor;
    private javax.swing.JTextField txtMileage;
    private javax.swing.JTextField txtModel;
    private javax.swing.JTextField txtPrice;
    private javax.swing.JTextField txtSearch;
    private javax.swing.JTextField txtVin;
    private javax.swing.JTextField txtYear;
    // End of variables declaration//GEN-END:variables
}
