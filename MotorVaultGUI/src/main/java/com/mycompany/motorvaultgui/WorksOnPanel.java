package com.mycompany.motorvaultgui;

public class WorksOnPanel extends javax.swing.JPanel {

    public WorksOnPanel() {
        initComponents();
    }

    private static final String SELECT = "select vin, service_no, emp_id, hours from works_on";
    private Object[] oldKey;

    private void load() {
        try {
            DB.fillCombo(cmbService, false, "select vin || ' / ' || service_no, service_type from service_record order by vin, service_no");
            DB.fillCombo(cmbEmployee, false, "select emp_id, first_name || ' ' || last_name from employee order by emp_id");
            DB.fillTable(tbl, SELECT + " where upper(vin || ' ' || service_no || ' ' || emp_id) like upper(?) order by vin, service_no, emp_id", "%" + txtSearch.getText().trim() + "%");
        } catch (Exception e) {
            DB.error(this, e);
        }
        clear();
    }

    private void clear() {
        DB.selectKey(cmbService, null);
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
        lblService = new javax.swing.JLabel();
        cmbService = new javax.swing.JComboBox<>();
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

        lblService.setText("Service record:");
        pnlFields.add(lblService);
        pnlFields.add(cmbService);

        lblEmployee.setText("Employee:");
        pnlFields.add(lblEmployee);
        pnlFields.add(cmbEmployee);

        lblHours.setText("Hours:");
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
        DB.selectKey(cmbService, DB.cell(tbl, 0) + " / " + DB.cell(tbl, 1));
        DB.selectKey(cmbEmployee, DB.cell(tbl, 2));
        txtHours.setText(DB.cell(tbl, 3));
        oldKey = new Object[] {DB.cell(tbl, 0), DB.cell(tbl, 1), DB.cell(tbl, 2)};
    }//GEN-LAST:event_tblMouseClicked

    private void btnInsertActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnInsertActionPerformed
        try {
            String[] service = DB.required(cmbService, "Service record").split(" / ");
            DB.update("insert into works_on values (?, ?, ?, ?)",
                    service[0],
                    service[1],
                    DB.required(cmbEmployee, "Employee"),
                    DB.decimal(txtHours, "Hours", true));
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
            String[] service = DB.required(cmbService, "Service record").split(" / ");
            DB.update("update works_on set vin = ?, service_no = ?, emp_id = ?, hours = ? where vin = ? and service_no = ? and emp_id = ?",
                    service[0],
                    service[1],
                    DB.required(cmbEmployee, "Employee"),
                    DB.decimal(txtHours, "Hours", true),
                    oldKey[0],
                    oldKey[1],
                    oldKey[2]);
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
            DB.update("delete from works_on where vin = ? and service_no = ? and emp_id = ?",
                    oldKey[0],
                    oldKey[1],
                    oldKey[2]);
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
    private javax.swing.JComboBox<String> cmbService;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JLabel lblEmployee;
    private javax.swing.JLabel lblHours;
    private javax.swing.JLabel lblSearch;
    private javax.swing.JLabel lblService;
    private javax.swing.JPanel pnlBottom;
    private javax.swing.JPanel pnlButtons;
    private javax.swing.JPanel pnlFields;
    private javax.swing.JPanel pnlSearch;
    private javax.swing.JTable tbl;
    private javax.swing.JTextField txtHours;
    private javax.swing.JTextField txtSearch;
    // End of variables declaration//GEN-END:variables
}
