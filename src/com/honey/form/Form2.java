package com.honey.form;

import java.awt.event.ActionListener;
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

public class Form2 extends javax.swing.JPanel {
    
    private static final String username="root";
    private static final String password="Cats1224!";
    private static final String dataConn="jdbc:mysql://localhost:3306/techinventory";
    private JFrame frame;
    
    Connection sqlConn = null;
    PreparedStatement pst = null;
    PreparedStatement pst1 = null;
    ResultSet rs = null;

    public Form2() {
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
            pst = sqlConn.prepareStatement("select * from techinventory");
            
            rs = pst.executeQuery();
            java.sql.ResultSetMetaData report = rs.getMetaData();
            
            q = report.getColumnCount();
            
            DefaultTableModel RecordTable = (DefaultTableModel)tableInven.getModel();
            RecordTable.setRowCount(0);
            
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
        tableInven = new com.honey.swing.table.Table();
        cmdUpdate = new com.raven.swing.Button();
        cmdAdd = new com.raven.swing.Button();
        txtDescription = new com.raven.swing.TextField1();
        txtName = new com.raven.swing.TextField1();
        txtPrice = new com.raven.swing.TextField1();
        cmdDelete = new com.raven.swing.Button();
        cmdReset = new com.raven.swing.Button();
        txtinvalid = new javax.swing.JLabel();
        jTextField1 = new javax.swing.JTextField();
        jLabel1 = new javax.swing.JLabel();
        cmboItemType = new com.honey.combo_suggestion.ComboBoxSuggestion();
        txtQuantity = new com.raven.swing.TextField1();

        tableInven.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "ID", "Item", "Description", "Price", "ItemType", "Quantity"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                true, true, true, true, false, true
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        tableInven.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tableInvenMouseClicked(evt);
            }
        });
        jScrollPane1.setViewportView(tableInven);

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 1077, Short.MAX_VALUE)
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 575, Short.MAX_VALUE)
        );

        cmdUpdate.setBackground(new java.awt.Color(25, 182, 247));
        cmdUpdate.setBorder(javax.swing.BorderFactory.createEmptyBorder(10, 10, 10, 10));
        cmdUpdate.setForeground(new java.awt.Color(255, 255, 255));
        cmdUpdate.setText("Update");
        cmdUpdate.setFont(new java.awt.Font("sansserif", 1, 14)); // NOI18N
        cmdUpdate.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cmdUpdateActionPerformed(evt);
            }
        });

        cmdAdd.setBackground(new java.awt.Color(25, 182, 247));
        cmdAdd.setBorder(javax.swing.BorderFactory.createEmptyBorder(10, 10, 10, 10));
        cmdAdd.setForeground(new java.awt.Color(255, 255, 255));
        cmdAdd.setText("Add");
        cmdAdd.setFont(new java.awt.Font("sansserif", 1, 14)); // NOI18N
        cmdAdd.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cmdAddActionPerformed(evt);
            }
        });

        txtDescription.setBackground(new java.awt.Color(245, 245, 245));
        txtDescription.setForeground(new java.awt.Color(0, 0, 0));
        txtDescription.setFont(new java.awt.Font("Dialog", 1, 11)); // NOI18N
        txtDescription.setLabelText("DESCRIPTION");
        txtDescription.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtDescriptionActionPerformed(evt);
            }
        });

        txtName.setBackground(new java.awt.Color(245, 245, 245));
        txtName.setForeground(new java.awt.Color(0, 0, 0));
        txtName.setFont(new java.awt.Font("Dialog", 1, 11)); // NOI18N
        txtName.setLabelText("ITEM NAME");

        txtPrice.setBackground(new java.awt.Color(245, 245, 245));
        txtPrice.setForeground(new java.awt.Color(0, 0, 0));
        txtPrice.setFont(new java.awt.Font("Dialog", 1, 11)); // NOI18N
        txtPrice.setLabelText("PRICE");
        txtPrice.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                txtPriceKeyPressed(evt);
            }
        });

        cmdDelete.setBackground(new java.awt.Color(25, 182, 247));
        cmdDelete.setBorder(javax.swing.BorderFactory.createEmptyBorder(10, 10, 10, 10));
        cmdDelete.setForeground(new java.awt.Color(255, 255, 255));
        cmdDelete.setText("Delete");
        cmdDelete.setFont(new java.awt.Font("sansserif", 1, 14)); // NOI18N
        cmdDelete.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cmdDeleteActionPerformed(evt);
            }
        });

        cmdReset.setBackground(new java.awt.Color(25, 182, 247));
        cmdReset.setBorder(javax.swing.BorderFactory.createEmptyBorder(10, 10, 10, 10));
        cmdReset.setForeground(new java.awt.Color(255, 255, 255));
        cmdReset.setText("Reset");
        cmdReset.setFont(new java.awt.Font("sansserif", 1, 14)); // NOI18N
        cmdReset.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cmdResetActionPerformed(evt);
            }
        });

        txtinvalid.setForeground(new java.awt.Color(255, 0, 51));

        jTextField1.setName("Search,,,"); // NOI18N
        jTextField1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jTextField1ActionPerformed(evt);
            }
        });
        jTextField1.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyReleased(java.awt.event.KeyEvent evt) {
                jTextField1KeyReleased(evt);
            }
        });

        jLabel1.setFont(new java.awt.Font("Dialog", 1, 12)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(16, 153, 214));
        jLabel1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/com/blyn/icon/search.png"))); // NOI18N
        jLabel1.setText("SEARCH:");

        cmboItemType.setBackground(new java.awt.Color(16, 153, 214));
        cmboItemType.setForeground(new java.awt.Color(16, 153, 214));
        cmboItemType.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Gaming Laptop", "Laptop", "Mouse", "Monitor", "Key Board" }));
        cmboItemType.setFont(new java.awt.Font("Dialog", 0, 18)); // NOI18N

        txtQuantity.setBackground(new java.awt.Color(245, 245, 245));
        txtQuantity.setForeground(new java.awt.Color(0, 0, 0));
        txtQuantity.setFont(new java.awt.Font("Dialog", 1, 11)); // NOI18N
        txtQuantity.setLabelText("QUANTITY");

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addGroup(layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(txtName, javax.swing.GroupLayout.DEFAULT_SIZE, 260, Short.MAX_VALUE)
                            .addComponent(txtDescription, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(txtPrice, javax.swing.GroupLayout.DEFAULT_SIZE, 279, Short.MAX_VALUE)
                            .addComponent(txtQuantity, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(layout.createSequentialGroup()
                                .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 91, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(jTextField1))
                            .addGroup(layout.createSequentialGroup()
                                .addComponent(cmboItemType, javax.swing.GroupLayout.PREFERRED_SIZE, 226, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(0, 0, Short.MAX_VALUE)))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(cmdAdd, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(cmdDelete, javax.swing.GroupLayout.PREFERRED_SIZE, 107, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(18, 18, 18)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(cmdUpdate, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(cmdReset, javax.swing.GroupLayout.PREFERRED_SIZE, 111, javax.swing.GroupLayout.PREFERRED_SIZE)))
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(txtinvalid, javax.swing.GroupLayout.PREFERRED_SIZE, 121, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(0, 0, Short.MAX_VALUE)))
                .addContainerGap())
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(txtName, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(txtPrice, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(18, 18, 18)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                .addComponent(jTextField1, javax.swing.GroupLayout.PREFERRED_SIZE, 31, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 31, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(layout.createSequentialGroup()
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                    .addComponent(cmdUpdate, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(cmdAdd, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addGap(61, 61, 61)
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                    .addComponent(cmdDelete, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(cmdReset, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(cmboItemType, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(txtDescription, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(txtQuantity, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))))))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(txtinvalid, javax.swing.GroupLayout.PREFERRED_SIZE, 19, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(24, 24, 24)
                .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
    }// </editor-fold>//GEN-END:initComponents

    private void cmdAddActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cmdAddActionPerformed
        if(checkUser()) {

        } else {
         try {
            Class.forName("com.mysql.cj.jdbc.Driver"); 
            sqlConn = DriverManager.getConnection(dataConn, username, password);
            pst = sqlConn.prepareStatement("insert into techinventory(Item, Description, Price, ItemType, Quantity)values" 
                    + "(?, ?, ?, ?, ?)");
            String record_exists = ("SELECT Item from techinventory WHERE Item = ?"); 
            pst1 =sqlConn.prepareStatement(record_exists);
            
            pst.setString(1, txtName.getText());
            pst.setString(2, txtDescription.getText());
            pst.setString(3, txtPrice.getText());
            pst.setString(4, cmboItemType.getSelectedItem().toString());
            pst.setString(5, txtQuantity.getText());

            pst1.setString(1, txtName.getText());
            rs = pst1.executeQuery();
            boolean recordAdded = false;
            
            while(!rs.next()) {
                pst.executeUpdate();
                recordAdded = true;
                updateDB();
                JOptionPane.showMessageDialog(this,"Item Added!"); 
            }

            if (recordAdded) {
                JOptionPane.showMessageDialog(this,"Item Added!");   
            }
            else {
                JOptionPane.showMessageDialog(null, "Item already exists");
            }
            
        }
        
        catch (ClassNotFoundException ex) {
            java.util.logging.Logger.getLogger(Form2.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } 
        catch (SQLException ex) {
            java.util.logging.Logger.getLogger(Form2.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        cmdAdd.addActionListener((ActionListener) evt);
        }      
    }//GEN-LAST:event_cmdAddActionPerformed

    
    public void addEventAdd(ActionListener event) {
        cmdAdd.addActionListener(event);
    }
    
    private void cmdUpdateActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cmdUpdateActionPerformed
        DefaultTableModel RecordTable = (DefaultTableModel)tableInven.getModel();
        int SelectedRows = tableInven.getSelectedRow();
        
        try {
                    
            int ID = Integer.parseInt(RecordTable.getValueAt(SelectedRows, 0).toString());
            
            Class.forName("com.mysql.cj.jdbc.Driver"); 
            // establish connection
            sqlConn = DriverManager.getConnection(dataConn, username, password);
            pst = sqlConn.prepareStatement("update techinventory set Item=?,Description=?," 
                    + "Price=?,ItemType=?, Quantity=? where ID=?"); 
       
            
            pst.setString(1, txtName.getText());
            pst.setString(2, txtDescription.getText());
            pst.setString(3, txtPrice.getText());
            pst.setString(4, cmboItemType.getSelectedItem().toString());
            pst.setString(5, txtQuantity.getText());
            pst.setInt(6, ID);
             
            pst.executeUpdate();
            JOptionPane.showMessageDialog(this, "Datebase Updated");
            updateDB();
        }
        
        catch (ClassNotFoundException ex) {
        java.util.logging.Logger.getLogger(Form2.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } 
        catch (SQLException ex) {
             System.err.println(ex);
        }
    }//GEN-LAST:event_cmdUpdateActionPerformed

    private void cmdDeleteActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cmdDeleteActionPerformed
        DefaultTableModel RecordTable = (DefaultTableModel)tableInven.getModel();
        int SelectedRows = tableInven.getSelectedRow();
        
        try {
                    
            int ID = Integer.parseInt(RecordTable.getValueAt(SelectedRows, 0).toString());
            int deleteItem = JOptionPane.showConfirmDialog(null, "Confirm If You want to Delete Item",
                    "Warning", JOptionPane.YES_NO_OPTION);
            if (deleteItem ==JOptionPane.YES_NO_OPTION) {
                
            
            Class.forName("com.mysql.cj.jdbc.Driver"); 
            // establish connection
            sqlConn = DriverManager.getConnection(dataConn, username, password);
            pst = sqlConn.prepareStatement("delete from techinventory where ID=?"); 
            
            pst.setInt(1, ID);
            pst.executeUpdate();
            JOptionPane.showMessageDialog(this, "Record Deleted");
            updateDB();
            
            txtName.setText("");
            txtDescription.setText("");
            txtPrice.setText("");
            cmboItemType.setSelectedItem(0);
            txtQuantity.setText("");
            }
        }
        
        catch (ClassNotFoundException ex) {
        java.util.logging.Logger.getLogger(Form2.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } 
        catch (SQLException ex) {
             System.err.println(ex);
        }
    }//GEN-LAST:event_cmdDeleteActionPerformed

    private void clearFields() {
            txtName.setText("");
            txtName.requestFocus();
            txtDescription.setText("");
            txtPrice.setText("");
            cmboItemType.setSelectedItem(0);   
            txtQuantity.setText("");
    }
    
    private void cmdResetActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cmdResetActionPerformed
        clearFields();
        updateDB();
    }//GEN-LAST:event_cmdResetActionPerformed

    public boolean checkUser() {
        boolean action = false;
        if (txtName.getText().trim().equals("")) {
            txtName.setHelperText("Please input Name");
            action = true;
        }
        if (txtDescription.getText().trim().isEmpty()) {
        txtDescription.setHelperText("Please input Address");
            action = true;
        }
        
        if (String.valueOf(txtPrice.getText()).trim().isEmpty()) {
            txtPrice.setHelperText("Please input Number");
            action = true;
        }
        
        if (String.valueOf(txtQuantity.getText()).trim().isEmpty()) {
            txtQuantity.setHelperText("Please input Number");
            action = true;
        }
        
        return action;
    }
    
    public String getUserName() {
        return txtName.getText().trim();
    }
    
    public String getAddress() {
       return txtDescription.getText().trim();
    }
    
    public String getNumber() {
        return txtPrice.getText().trim();
    }
    
    
    private void txtPriceKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txtPriceKeyPressed
        try {
        int i = Integer.parseInt(txtPrice.getText());
        txtinvalid.setText("");
        }
        catch (NumberFormatException e1) {
            txtinvalid.setText("Invalid Number");
        }
    }//GEN-LAST:event_txtPriceKeyPressed

    private void tableInvenMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tableInvenMouseClicked
        DefaultTableModel RecordTable = (DefaultTableModel)tableInven.getModel();
        int SelectedRows = tableInven.getSelectedRow();
        
        txtName.setText(RecordTable.getValueAt(SelectedRows, 1).toString());
        txtDescription.setText(RecordTable.getValueAt(SelectedRows, 2).toString());
        txtPrice.setText(RecordTable.getValueAt(SelectedRows, 3).toString());
        cmboItemType.setSelectedItem(RecordTable.getValueAt(SelectedRows, 4).toString());
        txtQuantity.setText(RecordTable.getValueAt(SelectedRows, 5).toString());
    }//GEN-LAST:event_tableInvenMouseClicked

    private void jTextField1KeyReleased(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_jTextField1KeyReleased
    String tf=jTextField1.getText();
     try {
         String query="SELECT * FROM techinventory WHERE Item LIKE '%"+tf+"%'";
         pst = sqlConn.prepareStatement(query);
         rs=pst.executeQuery();
         tableInven.setModel(DbUtils.resultSetToTableModel(rs));
         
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
    }//GEN-LAST:event_jTextField1KeyReleased

    private void txtDescriptionActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtDescriptionActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtDescriptionActionPerformed

    private void jTextField1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jTextField1ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jTextField1ActionPerformed

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private com.honey.combo_suggestion.ComboBoxSuggestion cmboItemType;
    private com.raven.swing.Button cmdAdd;
    private com.raven.swing.Button cmdDelete;
    private com.raven.swing.Button cmdReset;
    private com.raven.swing.Button cmdUpdate;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTextField jTextField1;
    public com.honey.swing.table.Table tableInven;
    private com.raven.swing.TextField1 txtDescription;
    private com.raven.swing.TextField1 txtName;
    private com.raven.swing.TextField1 txtPrice;
    private com.raven.swing.TextField1 txtQuantity;
    private javax.swing.JLabel txtinvalid;
    // End of variables declaration//GEN-END:variables
}
