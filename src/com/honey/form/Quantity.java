/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.honey.form;

import com.blyn.form.Form_4;
import static com.honey.form.Form4.jTextArea2;
import static com.honey.form.Form8.txtDiscount;
import static com.honey.form.Form8.txtVat;
import com.honey.main.MainAdmin;
import java.awt.Window;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.text.DecimalFormat;
import java.util.Vector;
import javax.swing.JComponent;
import javax.swing.JFrame;
import javax.swing.JOptionPane;
import javax.swing.SwingUtilities;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableModel;

/**
 *
 * @author Berlene
 */
public class Quantity extends javax.swing.JFrame {

    DecimalFormat formatter = new DecimalFormat("##,###.00");
    public static String quantity;
    private double x = 0.0;
    
    private static final String username="root";
    private static final String password="Cats1224!";
    private static final String dataConn="jdbc:mysql://localhost:3306/techinventory";
    private JFrame frame;
    private MainForm main;
    public static int totalStock;
    public static double subTotal;
    public static double totalPrice;
    public double Vat = 0.00;
    public double discount = 0.00;    
    DecimalFormat formats = new DecimalFormat("##,###.00");
    
    double Price;
    
    Connection sqlConn = null;
    PreparedStatement pst = null;
    ResultSet rs = null;
    
    public Quantity() {
        initComponents();
        Quantity.this.setLocationRelativeTo(null);
        updateDB();
    }

    public void updateDB() {
        int q, i;
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            sqlConn = DriverManager.getConnection(dataConn, username, password);
            pst = sqlConn.prepareStatement("select * from techinventory");
            
            rs = pst.executeQuery();
            java.sql.ResultSetMetaData report = rs.getMetaData();
            
            q = report.getColumnCount();
            
//            DefaultTableModel RecordTable = (DefaultTableModel)Form8.tableInven.getModel();
//            RecordTable.setRowCount(0);
            
            while(rs.next()) {
                
                Vector columnData = new Vector();
                
                for(i = 1; i <= q; i++) {
                    columnData.add(rs.getString("ID"));
                    columnData.add(rs.getString("Item"));
                    columnData.add(rs.getString("Description"));
                    columnData.add(rs.getString("Price"));
                    columnData.add(rs.getString("ItemType"));
                    columnData.add(rs.getString("Quantity"));
                }
//                RecordTable.addRow(columnData);
            }
        }
        catch (Exception ex) {
            JOptionPane.showMessageDialog(null, ex);
        }
    }
    
    public void getSum() {
        int NumofRow = Form8.tableOrder.getRowCount();
        double sum = 0;
        
        for (int i = 0; i < NumofRow; i++) {
            double value = Double.valueOf(Form8.tableOrder.getValueAt(i, 2).toString());
            sum += value;
        }
        Form8.txtSubTotal.setText(formatter.format(sum));
    }
    
    public void addTable(String name) {
        DefaultTableModel DTM = (DefaultTableModel) Form8.tableOrder.getModel();    
        for (int row = 0; row < Form8.tableOrder.getRowCount(); row++) {
            if(name == Form8.tableOrder.getValueAt(row, 1)) {
                DTM.removeRow(Form8.tableOrder.convertRowIndexToModel(row));
            }
        }
    }
    
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        jTextField1 = new javax.swing.JTextField();
        cmdEnter = new com.raven.swing.Button();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setUndecorated(true);

        jPanel1.setBackground(new java.awt.Color(15, 48, 113));

        jLabel1.setBackground(new java.awt.Color(255, 255, 255));
        jLabel1.setFont(new java.awt.Font("Dialog", 1, 36)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(255, 255, 255));
        jLabel1.setText("QUANTITY");

        jTextField1.setFont(new java.awt.Font("Dialog", 1, 36)); // NOI18N
        jTextField1.setHorizontalAlignment(javax.swing.JTextField.CENTER);
        jTextField1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jTextField1ActionPerformed(evt);
            }
        });

        cmdEnter.setBackground(new java.awt.Color(25, 182, 247));
        cmdEnter.setBorder(javax.swing.BorderFactory.createEmptyBorder(10, 10, 10, 10));
        cmdEnter.setForeground(new java.awt.Color(255, 255, 255));
        cmdEnter.setText("ENTER");
        cmdEnter.setFont(new java.awt.Font("sansserif", 1, 14)); // NOI18N
        cmdEnter.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cmdEnterActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(115, 115, 115)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jTextField1, javax.swing.GroupLayout.PREFERRED_SIZE, 184, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel1))
                .addContainerGap(101, Short.MAX_VALUE))
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(cmdEnter, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(163, 163, 163))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(23, 23, 23)
                .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 52, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(jTextField1, javax.swing.GroupLayout.PREFERRED_SIZE, 77, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(41, 41, 41)
                .addComponent(cmdEnter, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(41, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private boolean qtyIsZero(int qty) {
        if(qty == 0) {
            JOptionPane.showMessageDialog(null, "Please increase the item quantity");
            return false;
        }
        return true;
    }
    
    
    private void cmdEnterActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cmdEnterActionPerformed
        String Quant = jTextField1.getText();
        DefaultTableModel RecordTable = (DefaultTableModel)Form8.tableInven.getModel();
        DefaultTableModel modelOrder = (DefaultTableModel) Form8.tableOrder.getModel();
        TableModel modelInven = Form8.tableInven.getModel();
        TableModel modelOr = Form8.tableOrder.getModel();
        int SelectedRows = Form8.tableInven.getSelectedRow();  
        int SelectedRowsOrder = Form8.tableOrder.getSelectedRow(); 
        int minus = Integer.parseInt((String) RecordTable.getValueAt(SelectedRows, 5));
        int multiply = Integer.parseInt((String) modelInven.getValueAt(SelectedRows, 3));
        int[] indexs = Form8.tableInven.getSelectedRows();  
        
        
        if(jTextField1.getText().isBlank()) {
            JOptionPane.showMessageDialog(null, "You haven't input yet");
            
        } else if (Integer.parseInt(Quant) < 0){
            JOptionPane.showMessageDialog(null, "Wrong Input");
            
        } else if(Integer.parseInt(Quant) > minus){
            JOptionPane.showMessageDialog(null, "Not Enough stocks");
            
        } else {
        Object[] row = new Object[4];

        subTotal = Double.parseDouble(Quant) * multiply;
        
        for (int i = 0; i < indexs.length; i++) {
            row[0] = modelInven.getValueAt(indexs[i], 1);
            row[1] = modelInven.getValueAt(indexs[i], 2);
            row[2] = (subTotal);
            row[3] = (jTextField1.getText());
            modelOrder.addRow(row);
        }
        
        Price += subTotal;
        
        getVat(Price);
        discounts(Price);
        totalPrice = (Price + Vat) - discount;
        totalStock = minus - Integer.parseInt(Quant);
        Form8.txtVat.setText(formats.format(Vat));
        Form8.txtSubTotal.setText(formatter.format(Price));
        Form8.txtTotal.setText(formatter.format(totalPrice));       
        dispose();
        }
//        try {
//                    
//            int ID = Integer.parseInt(RecordTable.getValueAt(SelectedRows, 0).toString());
//            Class.forName("com.mysql.cj.jdbc.Driver"); 
//            // establish connection
//            sqlConn = DriverManager.getConnection(dataConn, username, password);
//            pst = sqlConn.prepareStatement("update techinventory set Quantity=? where ID=?"); 
//
//            pst.setInt(1, total);
//            pst.setInt(2, ID);
//             
//            pst.executeUpdate();
//            updateDB();
//        } catch (ClassNotFoundException ex) {
//        java.util.logging.Logger.getLogger(Quantity.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
//        } catch (SQLException ex) {
//             System.err.println(ex);
//        }
//        Form8 F8 = new Form8();
//        main = new MainForm();
//        MainAdmin MA = new MainAdmin();
//        
//        MA.main.showForm(F8);
//        MA.setVisible(true);     
    }//GEN-LAST:event_cmdEnterActionPerformed

    private void jTextField1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jTextField1ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jTextField1ActionPerformed
    
    public int percentage(int base, int percent) {
        return (int) ((float) (base * percent) / 100);
    }
    
    public void discounts(double t) {
        if(Form8.cmboCustType.getSelectedItem().toString().equals("PWD") || Form8.cmboCustType.getSelectedItem().toString().equals("Senior")) {
            discount = percentage((int)Price, 20);
        } else if(Form8.cmboCustType.getSelectedItem().toString().equals("Regular")){
            discount = 0.00;
        }
//        Form8.txtDiscount.setText(formatter.format(discount));
    }
    
    public void getVat(double t) {
        if(Form8.cmboCustType.getSelectedItem().toString().equals("Senior") || Form8.cmboCustType.getSelectedItem().toString().equals("PWD")) {
            Vat = 0.00;
        } else if(Form8.cmboCustType.getSelectedItem().toString().equals("Regular")){
            Vat = percentage((int)Price, 12);
        }
//        Form8.txtVat.setText(formats.format(Vat));
    }
    
    public static void main(String args[]) {
        /* Set the Nimbus look and feel */
        //<editor-fold defaultstate="collapsed" desc=" Look and feel setting code (optional) ">
        /* If Nimbus (introduced in Java SE 6) is not available, stay with the default look and feel.
         * For details see http://download.oracle.com/javase/tutorial/uiswing/lookandfeel/plaf.html 
         */
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ClassNotFoundException ex) {
            java.util.logging.Logger.getLogger(Quantity.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(Quantity.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(Quantity.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(Quantity.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new Quantity().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    public static com.raven.swing.Button cmdEnter;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JTextField jTextField1;
    // End of variables declaration//GEN-END:variables
}
