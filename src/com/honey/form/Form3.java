package com.honey.form;

import com.raven.component.PanelLogin;
import java.awt.event.ActionListener;
import java.awt.event.KeyEvent;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Vector;
import javax.swing.JFrame;
import javax.swing.JOptionPane;

import javax.swing.table.DefaultTableModel;
import net.proteanit.sql.DbUtils;

public class Form3 extends javax.swing.JPanel {
    
    private static final String username="root";
    private static final String password="Cats1224!";
    private static final String dataConn="jdbc:mysql://localhost:3306/techorder";
    private JFrame frame;
    public static String names = PanelLogin.txtUser.getText();
    
    Connection sqlConn = null;
    PreparedStatement pst = null;
    PreparedStatement pst1 = null;
    ResultSet rs = null;

    public Form3() {
        initComponents();
        setOpaque(false);
        initData();
    }
    
    private void initData() {
        updateDB();
    }
    
    public void updateDB() {
        int q, i;
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            sqlConn = DriverManager.getConnection(dataConn, username, password);
            pst = sqlConn.prepareStatement("select * from techorder");
            
            rs = pst.executeQuery();
            java.sql.ResultSetMetaData report = rs.getMetaData();
            
            q = report.getColumnCount();
            
            DefaultTableModel RecordTable = (DefaultTableModel)tableAdd.getModel();
            RecordTable.setRowCount(0);
            
            while(rs.next()) {
                
                Vector columnData = new Vector();
                
                for(i = 1; i <= q; i++) {
                    columnData.add(rs.getString("ID"));
                    columnData.add(rs.getString("Cashier"));
                    columnData.add(rs.getString("Customer"));
                    columnData.add(rs.getString("Number"));
                    columnData.add(rs.getString("Customer_Type"));
                    columnData.add(rs.getString("Transaction_Type"));
                    columnData.add(rs.getString("Receipt"));
                }
                RecordTable.addRow(columnData);
            }
        }
        catch (Exception ex) {
            JOptionPane.showMessageDialog(null, ex);
        }
    }
    
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        jScrollPane1 = new javax.swing.JScrollPane();
        tableAdd = new com.honey.swing.table.Table();
        txtNum = new com.raven.swing.TextField1();
        txtName = new com.raven.swing.TextField1();
        txtCust = new com.raven.swing.TextField1();
        txtinvalid = new javax.swing.JLabel();
        comboTrans = new com.honey.combo_suggestion.ComboBoxSuggestion();
        comboType = new com.honey.combo_suggestion.ComboBoxSuggestion();
        jPanel2 = new javax.swing.JPanel();
        jScrollPane2 = new javax.swing.JScrollPane();
        jTextArea1 = new javax.swing.JTextArea();
        comboReset = new com.raven.swing.Button();
        jTextField1 = new javax.swing.JTextField();
        jLabel1 = new javax.swing.JLabel();

        tableAdd.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "ID", "Cashier", "Customer", "Number", "Customer_Type", "Transaction_Type", "Receipt"
            }
        ));
        tableAdd.setFont(new java.awt.Font("Dialog", 0, 12)); // NOI18N
        tableAdd.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tableAddMouseClicked(evt);
            }
        });
        jScrollPane1.setViewportView(tableAdd);

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 870, Short.MAX_VALUE)
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 547, Short.MAX_VALUE)
                .addContainerGap())
        );

        txtNum.setBackground(new java.awt.Color(245, 245, 245));
        txtNum.setForeground(new java.awt.Color(0, 0, 0));
        txtNum.setFont(new java.awt.Font("Dialog", 1, 12)); // NOI18N
        txtNum.setLabelText("NUMBER");

        txtName.setBackground(new java.awt.Color(245, 245, 245));
        txtName.setForeground(new java.awt.Color(0, 0, 0));
        txtName.setFont(new java.awt.Font("Dialog", 1, 12)); // NOI18N
        txtName.setLabelText("CASHIER NAME");

        txtCust.setBackground(new java.awt.Color(245, 245, 245));
        txtCust.setForeground(new java.awt.Color(0, 0, 0));
        txtCust.setFont(new java.awt.Font("Dialog", 1, 12)); // NOI18N
        txtCust.setLabelText("CUSTOMER NAME");
        txtCust.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                txtCustKeyPressed(evt);
            }
        });

        txtinvalid.setForeground(new java.awt.Color(255, 0, 51));

        comboTrans.setForeground(new java.awt.Color(16, 153, 214));
        comboTrans.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Cash", "Gcash", "Bank" }));
        comboTrans.setFont(new java.awt.Font("Dialog", 0, 18)); // NOI18N

        comboType.setForeground(new java.awt.Color(16, 153, 214));
        comboType.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Regular", "PWD", "Senior" }));
        comboType.setFont(new java.awt.Font("Dialog", 0, 18)); // NOI18N

        jTextArea1.setEditable(false);
        jTextArea1.setColumns(20);
        jTextArea1.setRows(5);
        jScrollPane2.setViewportView(jTextArea1);

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jScrollPane2, javax.swing.GroupLayout.DEFAULT_SIZE, 341, Short.MAX_VALUE)
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jScrollPane2)
        );

        comboReset.setBackground(new java.awt.Color(25, 182, 247));
        comboReset.setBorder(javax.swing.BorderFactory.createEmptyBorder(10, 10, 10, 10));
        comboReset.setForeground(new java.awt.Color(255, 255, 255));
        comboReset.setText("Reset");
        comboReset.setFont(new java.awt.Font("sansserif", 1, 14)); // NOI18N
        comboReset.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                comboResetActionPerformed(evt);
            }
        });

        jTextField1.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                jTextField1KeyPressed(evt);
            }
            public void keyReleased(java.awt.event.KeyEvent evt) {
                jTextField1KeyReleased(evt);
            }
        });

        jLabel1.setFont(new java.awt.Font("Dialog", 1, 12)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(16, 153, 214));
        jLabel1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/com/blyn/icon/search.png"))); // NOI18N
        jLabel1.setText("SEARCH");

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(0, 0, Short.MAX_VALUE)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(txtName, javax.swing.GroupLayout.DEFAULT_SIZE, 260, Short.MAX_VALUE)
                            .addComponent(txtCust, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                        .addGap(18, 18, 18)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(txtinvalid, javax.swing.GroupLayout.PREFERRED_SIZE, 121, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                                .addGroup(layout.createSequentialGroup()
                                    .addComponent(comboTrans, javax.swing.GroupLayout.PREFERRED_SIZE, 130, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                    .addComponent(comboType, javax.swing.GroupLayout.PREFERRED_SIZE, 124, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                    .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 94, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                    .addComponent(jTextField1, javax.swing.GroupLayout.PREFERRED_SIZE, 133, javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addGroup(layout.createSequentialGroup()
                                    .addComponent(txtNum, javax.swing.GroupLayout.PREFERRED_SIZE, 266, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addGap(107, 107, 107)
                                    .addComponent(comboReset, javax.swing.GroupLayout.PREFERRED_SIZE, 112, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addGap(69, 69, 69))))
                        .addGap(33, 33, 33))
                    .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 12, Short.MAX_VALUE)
                .addComponent(jPanel2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, 0))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(txtName, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(txtNum, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(comboReset, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(txtCust, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(3, 3, 3)
                        .addComponent(txtinvalid, javax.swing.GroupLayout.PREFERRED_SIZE, 19, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(comboTrans, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(comboType, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jTextField1, javax.swing.GroupLayout.PREFERRED_SIZE, 31, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 31, javax.swing.GroupLayout.PREFERRED_SIZE))))
                .addGap(45, 45, 45)
                .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
            .addComponent(jPanel2, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
    }// </editor-fold>//GEN-END:initComponents

    
    public void addEventAdd(ActionListener event) {
        
    }
    
    private void clearFields() {
            txtName.setText("");
            txtName.requestFocus();
            txtNum.setText("");
            txtCust.setText("");
            comboType.setSelectedIndex(0);
            comboTrans.setSelectedIndex(0);
            jTextArea1.setText("");
    }
    
    public boolean checkUser() {
        boolean action = false;
        if (txtName.getText().trim().equals("")) {
            txtName.setHelperText("Please input Name");
            action = true;
        }
        if (String.valueOf(txtNum.getText()).trim().isEmpty()) {
            txtNum.setHelperText("Please input Price");
            action = true;
        }
        
        if (String.valueOf(txtCust.getText()).trim().isEmpty()) {
            txtCust.setHelperText("Please input Specs");
            action = true;
        }
        return action;
    }
    
    public String getUserName() {
        return txtName.getText().trim();
    }
    
    public String getAddress() {
        return txtNum.getText().trim();
    }
    
    public String getNumber() {
        return txtCust.getText().trim();
    }

    
    private void txtCustKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txtCustKeyPressed
        try {
        int i = Integer.parseInt(txtNum.getText());
        txtinvalid.setText("");
        }
        catch (NumberFormatException e1) {
            txtinvalid.setText("Invalid Number");
        }
    }//GEN-LAST:event_txtCustKeyPressed

    private void tableAddMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tableAddMouseClicked
        DefaultTableModel RecordTable = (DefaultTableModel)tableAdd.getModel();
        int SelectedRows = tableAdd.getSelectedRow();
        
        txtName.setText(RecordTable.getValueAt(SelectedRows, 1).toString());
        txtCust.setText(RecordTable.getValueAt(SelectedRows, 2).toString());
        txtNum.setText(RecordTable.getValueAt(SelectedRows, 3).toString());
        comboType.setSelectedItem(RecordTable.getValueAt(SelectedRows, 4).toString());
        comboTrans.setSelectedItem(RecordTable.getValueAt(SelectedRows, 5).toString());
        jTextArea1.setText(RecordTable.getValueAt(SelectedRows, 6).toString());
        
        txtName.setEditable(false);
        txtCust.setEditable(false);
        txtNum.setEditable(false);
        comboType.setEnabled(false);
        comboTrans.setEnabled(false);
        
    }//GEN-LAST:event_tableAddMouseClicked

    private void comboResetActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_comboResetActionPerformed
        clearFields();
        updateDB();
    }//GEN-LAST:event_comboResetActionPerformed

    private void jTextField1KeyReleased(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_jTextField1KeyReleased
    String tf=jTextField1.getText();
     try {
         String query="SELECT * FROM techorder WHERE Customer LIKE '%"+tf+"%' OR Receipt LIKE '%"+tf+"%'";
         pst = sqlConn.prepareStatement(query);
         rs=pst.executeQuery();
         tableAdd.setModel(DbUtils.resultSetToTableModel(rs));
         
     }
     catch (Exception e) {
         JOptionPane.showMessageDialog(null, e);
     }
     finally {
         try {
             if(pst!=null) {
                 rs.close();
                 pst.close();
             }
         }
         catch (Exception e) {
             
         }
     }
     
//       String n = jTextField1.getText();
//       int l1 = n.length();
//       char c1 = evt.getKeyChar();
//       
//       if(Character.isLetter(c1)) {
//           if(l1<11) {
//               jTextField1.setEditable(true);
//           } else {
//               jTextField1.setEditable(false);
//           }
//       } else {
//           if(Character.isWhitespace(c1) || Character.isISOControl(c1) || evt.getExtendedKeyCode()==KeyEvent.VK_2 || evt.getExtendedKeyCode()==KeyEvent.VK_SHIFT) {
//               jTextField1.setEditable(true);
//           } else {
//               jTextField1.setEditable(false);
//           }
//       }
    }//GEN-LAST:event_jTextField1KeyReleased

    private void jTextField1KeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_jTextField1KeyPressed
       String n = jTextField1.getText();
       int l1 = n.length();
       char c1 = evt.getKeyChar();
       
       if(Character.isLetter(c1)) {
           if(l1<11) {
               jTextField1.setEditable(true);
           } else {
               jTextField1.setEditable(false);
           }
       } else {
           if(Character.isWhitespace(c1) || Character.isISOControl(c1) || evt.getExtendedKeyCode()==KeyEvent.VK_2 || evt.getExtendedKeyCode()==KeyEvent.VK_SHIFT) {
               jTextField1.setEditable(true);
           } else {
               jTextField1.setEditable(false);
           }
       }
    }//GEN-LAST:event_jTextField1KeyPressed

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private com.raven.swing.Button comboReset;
    private com.honey.combo_suggestion.ComboBoxSuggestion comboTrans;
    private com.honey.combo_suggestion.ComboBoxSuggestion comboType;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JTextArea jTextArea1;
    private javax.swing.JTextField jTextField1;
    private com.honey.swing.table.Table tableAdd;
    private com.raven.swing.TextField1 txtCust;
    private com.raven.swing.TextField1 txtName;
    private com.raven.swing.TextField1 txtNum;
    private javax.swing.JLabel txtinvalid;
    // End of variables declaration//GEN-END:variables
}
