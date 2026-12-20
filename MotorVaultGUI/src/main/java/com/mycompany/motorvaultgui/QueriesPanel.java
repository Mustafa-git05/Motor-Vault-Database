package com.mycompany.motorvaultgui;

public class QueriesPanel extends javax.swing.JPanel {

    public QueriesPanel() {
        initComponents();
    }

    private static final String[] QUERIES = {
        "select v.vin, v.model, v.year, m.name manufacturer, b.branch_name from vehicle v, manufacturer m, branch b where v.manufacturer_id = m.manufacturer_id and v.branch_id = b.branch_id order by v.vin",
        "select customer_id, first_name, last_name, vin, to_char(sale_date, 'DD-MM-YYYY') sale_date, sale_price from sale natural join customer order by customer_id",
        "select v.vin, v.model, to_char(s.sale_date, 'DD-MM-YYYY') sale_date, s.sale_price from vehicle v left outer join sale s on v.vin = s.vin order by v.vin",
        "select e.emp_id, e.first_name || ' ' || e.last_name employee, s.emp_id supervisor_id, s.first_name || ' ' || s.last_name supervisor from employee e, employee s where e.super_id = s.emp_id order by e.emp_id",
        "select branch_id, count(*) above_average, max(salary) highest_salary from employee where salary > (select avg(salary) from employee) group by branch_id order by branch_id",
        "select branch_id, count(*) vehicles from vehicle group by branch_id having count(*) > (select avg(count(*)) from vehicle group by branch_id) order by branch_id",
        "select customer_id, first_name, last_name, email from customer where customer_id in (select customer_id from sale) order by customer_id",
        "select vin, model, year, price from vehicle where vin not in (select vin from test_drives) order by vin",
        "select customer_id, first_name, last_name from customer where customer_id in (select customer_id from sale where vin in (select vin from vehicle where manufacturer_id in (select manufacturer_id from manufacturer where country = 'Japan'))) order by customer_id"
    };

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        pnlQuery = new javax.swing.JPanel();
        lblQuery = new javax.swing.JLabel();
        cmbQuery = new javax.swing.JComboBox<>();
        btnRun = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        tbl = new javax.swing.JTable();

        setLayout(new java.awt.BorderLayout());

        pnlQuery.setLayout(new java.awt.FlowLayout(java.awt.FlowLayout.LEFT));

        lblQuery.setText("Query:");
        pnlQuery.add(lblQuery);

        cmbQuery.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "1. Equi join: vehicles with manufacturer and branch", "2. Natural join: sales with customer names", "3. Outer join: all vehicles and their sale, if any", "4. Self join: employees and their supervisors", "5. Aggregate + subquery: employees above the average salary per branch", "6. Aggregate + subquery: branches stocking more vehicles than the average branch", "7. Multi-row subquery: customers who bought a vehicle", "8. Multi-row subquery: vehicles that were never test driven", "9. Three-level nested subquery: customers who bought a Japanese vehicle" }));
        pnlQuery.add(cmbQuery);

        btnRun.setText("Run");
        btnRun.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnRunActionPerformed(evt);
            }
        });
        pnlQuery.add(btnRun);

        add(pnlQuery, java.awt.BorderLayout.NORTH);

        jScrollPane1.setViewportView(tbl);

        add(jScrollPane1, java.awt.BorderLayout.CENTER);
    }// </editor-fold>//GEN-END:initComponents

    private void btnRunActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnRunActionPerformed
        try {
            DB.fillTable(tbl, QUERIES[cmbQuery.getSelectedIndex()]);
        } catch (Exception e) {
            DB.error(this, e);
        }
    }//GEN-LAST:event_btnRunActionPerformed

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnRun;
    private javax.swing.JComboBox<String> cmbQuery;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JLabel lblQuery;
    private javax.swing.JPanel pnlQuery;
    private javax.swing.JTable tbl;
    // End of variables declaration//GEN-END:variables
}
