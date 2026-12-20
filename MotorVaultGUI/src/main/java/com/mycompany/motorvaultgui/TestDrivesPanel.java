package com.mycompany.motorvaultgui;

public class TestDrivesPanel extends javax.swing.JPanel {

    public TestDrivesPanel() {
        initComponents();
    }

    private static final String SELECT = "select customer_id, vin, to_char(drive_date, 'DD-MM-YYYY') drive_date from test_drives";
    private Object[] oldKey;

    private void load() {
        try {
            DB.fillCombo(cmbCustomer, false, "select customer_id, first_name || ' ' || last_name from customer order by customer_id");
            DB.fillCombo(cmbVehicle, false, "select vin, model from vehicle order by vin");
            DB.fillTable(tbl, SELECT + " where upper(customer_id || ' ' || vin) like upper(?) order by customer_id, vin", "%" + txtSearch.getText().trim() + "%");
        } catch (Exception e) {
            DB.error(this, e);
        }
        clear();
    }

    private void clear() {
        DB.selectKey(cmbCustomer, null);
        DB.selectKey(cmbVehicle, null);
        txtDriveDate.setText("");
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
        lblCustomer = new javax.swing.JLabel();
        cmbCustomer = new javax.swing.JComboBox<>();
        lblVehicle = new javax.swing.JLabel();
        cmbVehicle = new javax.swing.JComboBox<>();
        lblDriveDate = new javax.swing.JLabel();
        txtDriveDate = new javax.swing.JTextField();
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

        lblCustomer.setText("Customer:");
        pnlFields.add(lblCustomer);
        pnlFields.add(cmbCustomer);

        lblVehicle.setText("Vehicle:");
        pnlFields.add(lblVehicle);
        pnlFields.add(cmbVehicle);

        lblDriveDate.setText("Drive date (DD-MM-YYYY, blank = today):");
        pnlFields.add(lblDriveDate);
        pnlFields.add(txtDriveDate);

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
        DB.selectKey(cmbCustomer, DB.cell(tbl, 0));
        DB.selectKey(cmbVehicle, DB.cell(tbl, 1));
        txtDriveDate.setText(DB.cell(tbl, 2));
        oldKey = new Object[] {DB.cell(tbl, 0), DB.cell(tbl, 1)};
    }//GEN-LAST:event_tblMouseClicked

    private void btnInsertActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnInsertActionPerformed
        try {
            DB.update("insert into test_drives values (?, ?, nvl(?, sysdate))",
                    DB.required(cmbCustomer, "Customer"),
                    DB.required(cmbVehicle, "Vehicle"),
                    DB.date(txtDriveDate, "Drive date", false));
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
            DB.update("update test_drives set customer_id = ?, vin = ?, drive_date = nvl(?, sysdate) where customer_id = ? and vin = ?",
                    DB.required(cmbCustomer, "Customer"),
                    DB.required(cmbVehicle, "Vehicle"),
                    DB.date(txtDriveDate, "Drive date", false),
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
        if (!DB.confirm(this, "Delete the selected row?")) {
            return;
        }
        try {
            DB.update("delete from test_drives where customer_id = ? and vin = ?",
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
    private javax.swing.JComboBox<String> cmbCustomer;
    private javax.swing.JComboBox<String> cmbVehicle;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JLabel lblCustomer;
    private javax.swing.JLabel lblDriveDate;
    private javax.swing.JLabel lblSearch;
    private javax.swing.JLabel lblVehicle;
    private javax.swing.JPanel pnlBottom;
    private javax.swing.JPanel pnlButtons;
    private javax.swing.JPanel pnlFields;
    private javax.swing.JPanel pnlSearch;
    private javax.swing.JTable tbl;
    private javax.swing.JTextField txtDriveDate;
    private javax.swing.JTextField txtSearch;
    // End of variables declaration//GEN-END:variables
}
