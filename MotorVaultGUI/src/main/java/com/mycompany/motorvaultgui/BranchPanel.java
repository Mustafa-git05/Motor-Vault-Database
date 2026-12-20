package com.mycompany.motorvaultgui;

public class BranchPanel extends javax.swing.JPanel {

    public BranchPanel() {
        initComponents();
    }

    private static final String SELECT = "select b.branch_id, b.branch_name, to_char(b.opening_date, 'DD-MM-YYYY') opening_date, b.street, b.city, b.emirate, b.mgr_id, (select count(*) from employee e where e.branch_id = b.branch_id) no_of_employees from branch b";
    private Object[] oldKey;

    private void load() {
        try {
            DB.fillCombo(cmbMgr, true, "select emp_id, first_name || ' ' || last_name from employee order by emp_id");
            DB.fillTable(tbl, SELECT + " where upper(b.branch_id || ' ' || b.branch_name || ' ' || b.city || ' ' || b.emirate) like upper(?) order by b.branch_id", "%" + txtSearch.getText().trim() + "%");
        } catch (Exception e) {
            DB.error(this, e);
        }
        clear();
    }

    private void clear() {
        txtBranchId.setText("");
        txtBranchName.setText("");
        txtOpeningDate.setText("");
        txtStreet.setText("");
        txtCity.setText("");
        DB.selectKey(cmbEmirate, null);
        DB.selectKey(cmbMgr, null);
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
        lblBranchId = new javax.swing.JLabel();
        txtBranchId = new javax.swing.JTextField();
        lblBranchName = new javax.swing.JLabel();
        txtBranchName = new javax.swing.JTextField();
        lblOpeningDate = new javax.swing.JLabel();
        txtOpeningDate = new javax.swing.JTextField();
        lblStreet = new javax.swing.JLabel();
        txtStreet = new javax.swing.JTextField();
        lblCity = new javax.swing.JLabel();
        txtCity = new javax.swing.JTextField();
        lblEmirate = new javax.swing.JLabel();
        cmbEmirate = new javax.swing.JComboBox<>();
        lblMgr = new javax.swing.JLabel();
        cmbMgr = new javax.swing.JComboBox<>();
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

        lblBranchId.setText("Branch ID:");
        pnlFields.add(lblBranchId);
        pnlFields.add(txtBranchId);

        lblBranchName.setText("Branch name:");
        pnlFields.add(lblBranchName);
        pnlFields.add(txtBranchName);

        lblOpeningDate.setText("Opening date (DD-MM-YYYY):");
        pnlFields.add(lblOpeningDate);
        pnlFields.add(txtOpeningDate);

        lblStreet.setText("Street:");
        pnlFields.add(lblStreet);
        pnlFields.add(txtStreet);

        lblCity.setText("City:");
        pnlFields.add(lblCity);
        pnlFields.add(txtCity);

        lblEmirate.setText("Emirate:");
        pnlFields.add(lblEmirate);

        cmbEmirate.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "ABU DHABI", "DUBAI", "SHARJAH", "AJMAN", "UMM AL QUWAIN", "RAS AL KHAIMAH", "FUJAIRAH" }));
        pnlFields.add(cmbEmirate);

        lblMgr.setText("Manager (optional):");
        pnlFields.add(lblMgr);
        pnlFields.add(cmbMgr);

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
        txtBranchId.setText(DB.cell(tbl, 0));
        txtBranchName.setText(DB.cell(tbl, 1));
        txtOpeningDate.setText(DB.cell(tbl, 2));
        txtStreet.setText(DB.cell(tbl, 3));
        txtCity.setText(DB.cell(tbl, 4));
        DB.selectKey(cmbEmirate, DB.cell(tbl, 5));
        DB.selectKey(cmbMgr, DB.cell(tbl, 6));
        oldKey = new Object[] {DB.cell(tbl, 0)};
    }//GEN-LAST:event_tblMouseClicked

    private void btnInsertActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnInsertActionPerformed
        try {
            DB.update("insert into branch values (?, ?, ?, ?, ?, ?, ?)",
                    DB.integer(txtBranchId, "Branch ID", true),
                    DB.text(txtBranchName, "Branch name", true),
                    DB.date(txtOpeningDate, "Opening date", true),
                    DB.text(txtStreet, "Street", true),
                    DB.text(txtCity, "City", true),
                    DB.required(cmbEmirate, "Emirate"),
                    DB.key(cmbMgr));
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
            DB.update("update branch set branch_id = ?, branch_name = ?, opening_date = ?, street = ?, city = ?, emirate = ?, mgr_id = ? where branch_id = ?",
                    DB.integer(txtBranchId, "Branch ID", true),
                    DB.text(txtBranchName, "Branch name", true),
                    DB.date(txtOpeningDate, "Opening date", true),
                    DB.text(txtStreet, "Street", true),
                    DB.text(txtCity, "City", true),
                    DB.required(cmbEmirate, "Emirate"),
                    DB.key(cmbMgr),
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
            DB.update("delete from branch where branch_id = ?",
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
    private javax.swing.JComboBox<String> cmbEmirate;
    private javax.swing.JComboBox<String> cmbMgr;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JLabel lblBranchId;
    private javax.swing.JLabel lblBranchName;
    private javax.swing.JLabel lblCity;
    private javax.swing.JLabel lblEmirate;
    private javax.swing.JLabel lblMgr;
    private javax.swing.JLabel lblOpeningDate;
    private javax.swing.JLabel lblSearch;
    private javax.swing.JLabel lblStreet;
    private javax.swing.JPanel pnlBottom;
    private javax.swing.JPanel pnlButtons;
    private javax.swing.JPanel pnlFields;
    private javax.swing.JPanel pnlSearch;
    private javax.swing.JTable tbl;
    private javax.swing.JTextField txtBranchId;
    private javax.swing.JTextField txtBranchName;
    private javax.swing.JTextField txtCity;
    private javax.swing.JTextField txtOpeningDate;
    private javax.swing.JTextField txtSearch;
    private javax.swing.JTextField txtStreet;
    // End of variables declaration//GEN-END:variables
}
