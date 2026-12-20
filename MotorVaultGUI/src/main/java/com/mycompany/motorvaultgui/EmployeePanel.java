package com.mycompany.motorvaultgui;

public class EmployeePanel extends javax.swing.JPanel {

    public EmployeePanel() {
        initComponents();
    }

    private static final String SELECT = "select emp_id, first_name, last_name, position, salary, to_char(hire_date, 'DD-MM-YYYY') hire_date, trunc(months_between(sysdate, hire_date) / 12) years_of_service, branch_id, super_id from employee";
    private Object[] oldKey;

    private void load() {
        try {
            DB.fillCombo(cmbBranch, false, "select branch_id, branch_name from branch order by branch_id");
            DB.fillCombo(cmbSuper, true, "select emp_id, first_name || ' ' || last_name from employee order by emp_id");
            DB.fillTable(tbl, SELECT + " where upper(emp_id || ' ' || first_name || ' ' || last_name || ' ' || position) like upper(?) order by emp_id", "%" + txtSearch.getText().trim() + "%");
        } catch (Exception e) {
            DB.error(this, e);
        }
        clear();
    }

    private void clear() {
        txtEmpId.setText("");
        txtFirstName.setText("");
        txtLastName.setText("");
        DB.selectKey(cmbPosition, null);
        txtSalary.setText("");
        txtHireDate.setText("");
        DB.selectKey(cmbBranch, null);
        DB.selectKey(cmbSuper, null);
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
        lblEmpId = new javax.swing.JLabel();
        txtEmpId = new javax.swing.JTextField();
        lblFirstName = new javax.swing.JLabel();
        txtFirstName = new javax.swing.JTextField();
        lblLastName = new javax.swing.JLabel();
        txtLastName = new javax.swing.JTextField();
        lblPosition = new javax.swing.JLabel();
        cmbPosition = new javax.swing.JComboBox<>();
        lblSalary = new javax.swing.JLabel();
        txtSalary = new javax.swing.JTextField();
        lblHireDate = new javax.swing.JLabel();
        txtHireDate = new javax.swing.JTextField();
        lblBranch = new javax.swing.JLabel();
        cmbBranch = new javax.swing.JComboBox<>();
        lblSuper = new javax.swing.JLabel();
        cmbSuper = new javax.swing.JComboBox<>();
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

        lblEmpId.setText("Employee ID:");
        pnlFields.add(lblEmpId);
        pnlFields.add(txtEmpId);

        lblFirstName.setText("First name:");
        pnlFields.add(lblFirstName);
        pnlFields.add(txtFirstName);

        lblLastName.setText("Last name:");
        pnlFields.add(lblLastName);
        pnlFields.add(txtLastName);

        lblPosition.setText("Position:");
        pnlFields.add(lblPosition);

        cmbPosition.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "SALES", "TECHNICIAN", "MANAGER", "RECEPTIONIST", "ADMIN" }));
        pnlFields.add(cmbPosition);

        lblSalary.setText("Salary:");
        pnlFields.add(lblSalary);
        pnlFields.add(txtSalary);

        lblHireDate.setText("Hire date (DD-MM-YYYY):");
        pnlFields.add(lblHireDate);
        pnlFields.add(txtHireDate);

        lblBranch.setText("Branch:");
        pnlFields.add(lblBranch);
        pnlFields.add(cmbBranch);

        lblSuper.setText("Supervisor (optional):");
        pnlFields.add(lblSuper);
        pnlFields.add(cmbSuper);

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
        txtEmpId.setText(DB.cell(tbl, 0));
        txtFirstName.setText(DB.cell(tbl, 1));
        txtLastName.setText(DB.cell(tbl, 2));
        DB.selectKey(cmbPosition, DB.cell(tbl, 3));
        txtSalary.setText(DB.cell(tbl, 4));
        txtHireDate.setText(DB.cell(tbl, 5));
        DB.selectKey(cmbBranch, DB.cell(tbl, 7));
        DB.selectKey(cmbSuper, DB.cell(tbl, 8));
        oldKey = new Object[] {DB.cell(tbl, 0)};
    }//GEN-LAST:event_tblMouseClicked

    private void btnInsertActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnInsertActionPerformed
        try {
            DB.update("insert into employee values (?, ?, ?, ?, ?, ?, ?, ?)",
                    DB.integer(txtEmpId, "Employee ID", true),
                    DB.text(txtFirstName, "First name", true),
                    DB.text(txtLastName, "Last name", true),
                    DB.required(cmbPosition, "Position"),
                    DB.decimal(txtSalary, "Salary", true),
                    DB.date(txtHireDate, "Hire date", true),
                    DB.required(cmbBranch, "Branch"),
                    DB.key(cmbSuper));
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
            DB.update("update employee set emp_id = ?, first_name = ?, last_name = ?, position = ?, salary = ?, hire_date = ?, branch_id = ?, super_id = ? where emp_id = ?",
                    DB.integer(txtEmpId, "Employee ID", true),
                    DB.text(txtFirstName, "First name", true),
                    DB.text(txtLastName, "Last name", true),
                    DB.required(cmbPosition, "Position"),
                    DB.decimal(txtSalary, "Salary", true),
                    DB.date(txtHireDate, "Hire date", true),
                    DB.required(cmbBranch, "Branch"),
                    DB.key(cmbSuper),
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
            DB.update("delete from employee where emp_id = ?",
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
    private javax.swing.JComboBox<String> cmbPosition;
    private javax.swing.JComboBox<String> cmbSuper;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JLabel lblBranch;
    private javax.swing.JLabel lblEmpId;
    private javax.swing.JLabel lblFirstName;
    private javax.swing.JLabel lblHireDate;
    private javax.swing.JLabel lblLastName;
    private javax.swing.JLabel lblPosition;
    private javax.swing.JLabel lblSalary;
    private javax.swing.JLabel lblSearch;
    private javax.swing.JLabel lblSuper;
    private javax.swing.JPanel pnlBottom;
    private javax.swing.JPanel pnlButtons;
    private javax.swing.JPanel pnlFields;
    private javax.swing.JPanel pnlSearch;
    private javax.swing.JTable tbl;
    private javax.swing.JTextField txtEmpId;
    private javax.swing.JTextField txtFirstName;
    private javax.swing.JTextField txtHireDate;
    private javax.swing.JTextField txtLastName;
    private javax.swing.JTextField txtSalary;
    private javax.swing.JTextField txtSearch;
    // End of variables declaration//GEN-END:variables
}
