package com.honey.form;

import java.awt.Color;
import java.awt.event.ActionListener;
import java.awt.event.KeyEvent;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Vector;
import java.util.logging.Filter;
import javax.swing.JFrame;
import javax.swing.JOptionPane;
import javax.swing.RowFilter;
import javax.swing.SwingUtilities;

import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableModel;
import javax.swing.table.TableRowSorter;
import net.proteanit.sql.DbUtils;

public class Form5 extends javax.swing.JPanel {
    
    private static final String username="root";
    private static final String password="Cats1224!";
    private static final String dataConn="jdbc:mysql://localhost:3306/techlogin1";
    private JFrame frame;
    public static String ConfirmPass, Name, Model;
    
    Connection sqlConn = null;
    PreparedStatement pst = null;
    PreparedStatement pst1 = null;
    ResultSet rs = null;

    public Form5() {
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
            pst = sqlConn.prepareStatement("select * from techlogin1");
            
            rs = pst.executeQuery();
            java.sql.ResultSetMetaData report = rs.getMetaData();
            
            q = report.getColumnCount();
            
            DefaultTableModel RecordTable = (DefaultTableModel)tableStaff.getModel();
            RecordTable.setRowCount(0);
            
            while(rs.next()) {
                
                Vector columnData = new Vector();
                
                for(i = 1; i <= q; i++) {
                    columnData.add(rs.getString("ID"));
                    columnData.add(rs.getString("username"));
                    columnData.add(rs.getString("password"));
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
        tableStaff = new com.honey.swing.table.Table();
        cmdUpdate = new com.raven.swing.Button();
        cmdAdd = new com.raven.swing.Button();
        txtName = new com.raven.swing.TextField1();
        cmdDelete = new com.raven.swing.Button();
        cmdReset = new com.raven.swing.Button();
        txtinvalid = new javax.swing.JLabel();
        txtRePass = new com.raven.swing.PasswordField1();
        txtPass = new com.raven.swing.PasswordField1();
        txtAdminPass = new com.raven.swing.PasswordField1();
        jCheckBox1 = new javax.swing.JCheckBox();

        tableStaff.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "ID", "username", "password"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        tableStaff.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tableStaffMouseClicked(evt);
            }
        });
        jScrollPane1.setViewportView(tableStaff);

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jScrollPane1)
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                .addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 432, Short.MAX_VALUE)
                .addContainerGap())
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

        txtName.setBackground(new java.awt.Color(245, 245, 245));
        txtName.setForeground(new java.awt.Color(0, 0, 0));
        txtName.setFont(new java.awt.Font("Dialog", 1, 11)); // NOI18N
        txtName.setLabelText("NAME");
        txtName.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtNameActionPerformed(evt);
            }
        });
        txtName.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                txtNameKeyPressed(evt);
            }
            public void keyReleased(java.awt.event.KeyEvent evt) {
                txtNameKeyReleased(evt);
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

        txtinvalid.setFont(new java.awt.Font("Dialog", 1, 18)); // NOI18N
        txtinvalid.setForeground(new java.awt.Color(255, 0, 51));
        txtinvalid.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);

        txtRePass.setBackground(new java.awt.Color(245, 245, 245));
        txtRePass.setFont(new java.awt.Font("Dialog", 1, 11)); // NOI18N
        txtRePass.setLabelText("RE-TYPE PASSWORD");
        txtRePass.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                txtRePassKeyPressed(evt);
            }
            public void keyReleased(java.awt.event.KeyEvent evt) {
                txtRePassKeyReleased(evt);
            }
        });

        txtPass.setBackground(new java.awt.Color(245, 245, 245));
        txtPass.setFont(new java.awt.Font("Dialog", 1, 11)); // NOI18N
        txtPass.setLabelText("PASSWORD");
        txtPass.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                txtPassKeyPressed(evt);
            }
            public void keyReleased(java.awt.event.KeyEvent evt) {
                txtPassKeyReleased(evt);
            }
        });

        txtAdminPass.setBackground(new java.awt.Color(245, 245, 245));
        txtAdminPass.setFont(new java.awt.Font("Dialog", 1, 11)); // NOI18N
        txtAdminPass.setLabelText("ADMIN'S PASSWORD");
        txtAdminPass.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                txtAdminPassKeyPressed(evt);
            }
            public void keyReleased(java.awt.event.KeyEvent evt) {
                txtAdminPassKeyReleased(evt);
            }
        });

        jCheckBox1.setFont(new java.awt.Font("Dialog", 1, 11)); // NOI18N
        jCheckBox1.setForeground(new java.awt.Color(16, 153, 214));
        jCheckBox1.setText("SHOW PASSWORD");
        jCheckBox1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jCheckBox1ActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(txtName, javax.swing.GroupLayout.DEFAULT_SIZE, 260, Short.MAX_VALUE)
                            .addComponent(txtRePass, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(txtPass, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(layout.createSequentialGroup()
                                .addComponent(txtAdminPass, javax.swing.GroupLayout.DEFAULT_SIZE, 261, Short.MAX_VALUE)
                                .addGap(69, 69, 69)
                                .addComponent(cmdUpdate, javax.swing.GroupLayout.PREFERRED_SIZE, 106, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(18, 18, 18)
                                .addComponent(cmdAdd, javax.swing.GroupLayout.PREFERRED_SIZE, 106, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(18, 18, 18)
                                .addComponent(cmdDelete, javax.swing.GroupLayout.PREFERRED_SIZE, 106, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(18, 18, 18)
                                .addComponent(cmdReset, javax.swing.GroupLayout.PREFERRED_SIZE, 106, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(0, 49, Short.MAX_VALUE))
                            .addGroup(layout.createSequentialGroup()
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(txtinvalid, javax.swing.GroupLayout.PREFERRED_SIZE, 231, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(jCheckBox1, javax.swing.GroupLayout.PREFERRED_SIZE, 134, javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addGap(0, 0, Short.MAX_VALUE)))))
                .addContainerGap())
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(txtName, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(txtAdminPass, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(layout.createSequentialGroup()
                        .addContainerGap()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(cmdReset, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(cmdDelete, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(cmdAdd, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(cmdUpdate, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))))
                .addGap(12, 12, 12)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(txtPass, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jCheckBox1))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(txtinvalid, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(txtRePass, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
        );
    }// </editor-fold>//GEN-END:initComponents

    private void cmdAddActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cmdAddActionPerformed
        if(checkUser()) {
        
        } else if(!txtRePass.getText().equals(txtPass.getText())){
            JOptionPane.showMessageDialog(null, "Password Not Match");
            
        } else if (txtAdminPass.getText().isBlank()){
            JOptionPane.showMessageDialog(null, "Type the Admin's Password");
            
        } else if(!txtAdminPass.getText().equals("1234")) {
            JOptionPane.showMessageDialog(null, "Admin's Password Not Match");
            
        } else {   
        try {
            Class.forName("com.mysql.cj.jdbc.Driver"); 
            sqlConn = DriverManager.getConnection(dataConn, username, password);
            pst = sqlConn.prepareStatement("insert into techlogin1(username, password)values" 
                    + "(?, ?)");
            String record_exists = ("SELECT username from techlogin1 WHERE username= ?"); 
            pst1 =sqlConn.prepareStatement(record_exists);
            
            pst.setString(1, txtName.getText());
            pst.setString(2, txtPass.getText());

            pst.executeUpdate();
            updateDB();
            JOptionPane.showMessageDialog(this,"Account Added!"); 
            
            pst.setString(1, txtName.getText());
            rs = pst.executeQuery();
            boolean recordAdded = false;
            
            while(!rs.next()) {
                pst.executeUpdate();
                recordAdded = true;
                updateDB();
                JOptionPane.showMessageDialog(this,"Account Added!!!"); 
            }

            if (recordAdded) {
                JOptionPane.showMessageDialog(this,"Account Added!");        
            }
            else {
                JOptionPane.showMessageDialog(null, "Acount already exists");
            }
            
        }
        
        catch (ClassNotFoundException ex) {
            java.util.logging.Logger.getLogger(Form5.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } 
        catch (SQLException ex) {
            java.util.logging.Logger.getLogger(Form5.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
//        cmdAdd.addActionListener((ActionListener) evt);
        }
    }//GEN-LAST:event_cmdAddActionPerformed
  
    public void addEventAdd(ActionListener event) {
        cmdAdd.addActionListener(event);
    }
    
    private void cmdUpdateActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cmdUpdateActionPerformed
        if(txtAdminPass.getText().isBlank()) {
            JOptionPane.showMessageDialog(null, "Type the Admin's Password");            
            
        } else if(!txtRePass.getText().equals(txtPass.getText())){
            JOptionPane.showMessageDialog(null, "Password Not Match");
            
        } else if(!txtAdminPass.getText().equals("1234")){
            JOptionPane.showMessageDialog(null, "Admin's Password Not Match");
            
        } else {
        DefaultTableModel RecordTable = (DefaultTableModel)tableStaff.getModel();
        int SelectedRows = tableStaff.getSelectedRow();

        try {
                    
            int ID = Integer.parseInt(RecordTable.getValueAt(SelectedRows, 0).toString());
            
            Class.forName("com.mysql.cj.jdbc.Driver"); 
            // establish connection
            sqlConn = DriverManager.getConnection(dataConn, username, password);
            pst = sqlConn.prepareStatement("update techlogin1 set username=?,password=? where ID=?"); 
       
            
            pst.setString(1, txtName.getText());
            pst.setString(2, txtPass.getText());
            pst.setInt(3, ID);
             
            pst.executeUpdate();
            JOptionPane.showMessageDialog(this, "Datebase Updated");
            updateDB();
        }
        
        catch (ClassNotFoundException ex) {
        java.util.logging.Logger.getLogger(Form5.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } 
        catch (SQLException ex) {
             System.err.println(ex);
        }
        }
    }//GEN-LAST:event_cmdUpdateActionPerformed

    private void cmdDeleteActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cmdDeleteActionPerformed
        if(txtName.getText().equals("Admin")) {
            JOptionPane.showMessageDialog(null, "You cannot delete this Account");
            
        } else if(txtAdminPass.getText().isBlank()) {
            JOptionPane.showMessageDialog(null, "Type the Admin's Password");            
            
        } else if(!txtAdminPass.getText().equals("1234")){
            JOptionPane.showMessageDialog(null, "Admin's Password Not Match");
            
        } else {
        
        DefaultTableModel RecordTable = (DefaultTableModel)tableStaff.getModel();
        int SelectedRows = tableStaff.getSelectedRow();
        
        try {
                    
            int ID = Integer.parseInt(RecordTable.getValueAt(SelectedRows, 0).toString());
            int deleteItem = JOptionPane.showConfirmDialog(null, "Confirm If You want to Delete Item",
                    "Warning", JOptionPane.YES_NO_OPTION);
            if (deleteItem ==JOptionPane.YES_NO_OPTION) {
                
            
            Class.forName("com.mysql.cj.jdbc.Driver"); 
            // establish connection
            sqlConn = DriverManager.getConnection(dataConn, username, password);
            pst = sqlConn.prepareStatement("delete from techlogin1 where ID=?"); 
            
            pst.setInt(1, ID);
            pst.execute();
            JOptionPane.showMessageDialog(this, "Record Deleted");
            updateDB();
            
            txtName.setText("");
            txtName.requestFocus();
            txtPass.setText("");   
            txtRePass.setText(""); 
            txtAdminPass.setText("");   
            }
        }
        
        catch (ClassNotFoundException ex) {
        java.util.logging.Logger.getLogger(Form5.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } 
        catch (SQLException ex) {
             System.err.println(ex);
        }
        }
    }//GEN-LAST:event_cmdDeleteActionPerformed
   
    private void clearFields() {
            txtName.setText("");
            txtName.requestFocus();
            txtPass.setText("");      
            txtRePass.setText(""); 
            txtAdminPass.setText(""); 
            txtinvalid.setText("");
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
        
        if (String.valueOf(txtPass.getText()).trim().isEmpty()) {
            txtPass.setHelperText("Please input Password");
            action = true;
        }
        
        if (String.valueOf(txtRePass.getText()).trim().isEmpty()) {
            txtRePass.setHelperText("Please input Password");
            action = true;
        }
        
        if (String.valueOf(txtAdminPass.getText()).trim().isEmpty()) {
            txtAdminPass.setHelperText("Please input Admin's Password");
            action = true;
        }
        
        return action;
    }
    
    public String getUserName() {
        return txtName.getText().trim();
    }
    
    public String getAddress() {
        return txtPass.getText().trim();
    }
    

    
    
    
    private void tableStaffMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tableStaffMouseClicked
        DefaultTableModel RecordTable = (DefaultTableModel)tableStaff.getModel();
        int SelectedRows = tableStaff.getSelectedRow();

        txtName.setText(RecordTable.getValueAt(SelectedRows, 1).toString());
        txtPass.setText(RecordTable.getValueAt(SelectedRows, 2).toString());
        
        if(txtName.getText().equals("Admin")) {
            JOptionPane.showMessageDialog(null, "You cannot uppdate this Account");
            txtName.setEditable(false);
            txtPass.setEditable(false);
        } else {
            txtName.setEditable(true);
            txtPass.setEditable(true);
        }
                    
    }//GEN-LAST:event_tableStaffMouseClicked

    private void txtRePassKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txtRePassKeyPressed
//      String n = txtRePass.getText();
//       int l1 = n.length();
//       char c1 = evt.getKeyChar();
//       
//       if(Character.isLetter(c1)) {
//           if(l1<11) {
//               txtRePass.setEditable(true);
//           } else {
//               txtRePass.setEditable(false);
//           }
//       } else {
//           if(Character.isWhitespace(c1) || Character.isISOControl(c1) || evt.getExtendedKeyCode()==KeyEvent.VK_2 || evt.getExtendedKeyCode()==KeyEvent.VK_SHIFT) {
//               txtRePass.setEditable(true);
//           } else {
//               txtRePass.setEditable(false);
//           }
//       }
    }//GEN-LAST:event_txtRePassKeyPressed

    private void txtRePassKeyReleased(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txtRePassKeyReleased
        if(!txtPass.getText().equals(txtRePass.getText())) {
            txtinvalid.setText("PASSWORD NOT MATCH");
            txtinvalid.setForeground(Color.red);
        } else {
            txtinvalid.setText("PASSWORD MATCH");
            txtinvalid.setForeground(Color.green);
        }
        
//      String n = txtRePass.getText();
//       int l1 = n.length();
//       char c1 = evt.getKeyChar();
//       
//       if(Character.isLetter(c1)) {
//           if(l1<11) {
//               txtRePass.setEditable(true);
//           } else {
//               txtRePass.setEditable(false);
//           }
//       } else {
//           if(Character.isWhitespace(c1) || Character.isISOControl(c1) || evt.getExtendedKeyCode()==KeyEvent.VK_2 || evt.getExtendedKeyCode()==KeyEvent.VK_SHIFT) {
//               txtRePass.setEditable(true);
//           } else {
//               txtRePass.setEditable(false);
//           }
//       }
    }//GEN-LAST:event_txtRePassKeyReleased

    private void jCheckBox1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jCheckBox1ActionPerformed
        if(jCheckBox1.isSelected()) {
            txtPass.setEchoChar('\u0000');
            txtRePass.setEchoChar('\u0000');
        } else {
            txtPass.setEchoChar('*');
            txtRePass.setEchoChar('*');
        }
    }//GEN-LAST:event_jCheckBox1ActionPerformed

    private void txtNameKeyReleased(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txtNameKeyReleased
//       String n = txtName.getText();
//       int l1 = n.length();
//       char c1 = evt.getKeyChar();
//       
//       if(Character.isLetter(c1)) {
//           if(l1<11) {
//               txtName.setEditable(true);
//           } else {
//               txtName.setEditable(false);
//           }
//       } else {
//           if(Character.isWhitespace(c1) || Character.isISOControl(c1) || evt.getExtendedKeyCode()==KeyEvent.VK_2 || evt.getExtendedKeyCode()==KeyEvent.VK_SHIFT) {
//               txtName.setEditable(true);
//           } else {
//               txtName.setEditable(false);
//           }
//       }
    }//GEN-LAST:event_txtNameKeyReleased

    private void txtPassKeyReleased(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txtPassKeyReleased
//       String n = txtPass.getText();
//       int l1 = n.length();
//       char c1 = evt.getKeyChar();
//       
//       if(Character.isLetter(c1)) {
//           if(l1<11) {
//               txtPass.setEditable(true);
//           } else {
//               txtPass.setEditable(false);
//           }
//       } else {
//           if(Character.isWhitespace(c1) || Character.isISOControl(c1) || evt.getExtendedKeyCode()==KeyEvent.VK_2 || evt.getExtendedKeyCode()==KeyEvent.VK_SHIFT) {
//               txtPass.setEditable(true);
//           } else {
//               txtPass.setEditable(false);
//           }
//       }
    }//GEN-LAST:event_txtPassKeyReleased

    private void txtAdminPassKeyReleased(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txtAdminPassKeyReleased
//       String n = txtAdminPass.getText();
//       int l1 = n.length();
//       char c1 = evt.getKeyChar();
//       
//       if(Character.isLetter(c1)) {
//           if(l1<16) {
//               txtAdminPass.setEditable(true);
//           } else {
//               txtAdminPass.setEditable(false);
//           }
//       } else {
//           if(Character.isWhitespace(c1) || Character.isISOControl(c1) || evt.getExtendedKeyCode()==KeyEvent.VK_2 || evt.getExtendedKeyCode()==KeyEvent.VK_SHIFT) {
//               txtAdminPass.setEditable(true);
//           } else {
//               txtAdminPass.setEditable(false);
//           }
//       }
    }//GEN-LAST:event_txtAdminPassKeyReleased

    private void txtAdminPassKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txtAdminPassKeyPressed
//                      String n = txtAdminPass.getText();
//       int l1 = n.length();
//       char c1 = evt.getKeyChar();
//       
//       if(Character.isLetter(c1)) {
//           if(l1<11) {
//               txtAdminPass.setEditable(true);
//           } else {
//               txtAdminPass.setEditable(false);
//           }
//       } else {
//           if(Character.isWhitespace(c1) || Character.isISOControl(c1) || evt.getExtendedKeyCode()==KeyEvent.VK_2 || evt.getExtendedKeyCode()==KeyEvent.VK_SHIFT) {
//               txtAdminPass.setEditable(true);
//           } else {
//               txtAdminPass.setEditable(false);
//           }
//       }
    }//GEN-LAST:event_txtAdminPassKeyPressed

    private void txtPassKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txtPassKeyPressed
//       String n = txtPass.getText();
//       int l1 = n.length();
//       char c1 = evt.getKeyChar();
//       
//       if(Character.isLetter(c1)) {
//           if(l1<11) {
//               txtPass.setEditable(true);
//           } else {
//               txtPass.setEditable(false);
//           }
//       } else {
//           if(Character.isWhitespace(c1) || Character.isISOControl(c1) || evt.getExtendedKeyCode()==KeyEvent.VK_2 || evt.getExtendedKeyCode()==KeyEvent.VK_SHIFT) {
//               txtPass.setEditable(true);
//           } else {
//               txtPass.setEditable(false);
//           }
//       }
    }//GEN-LAST:event_txtPassKeyPressed

    private void txtNameKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txtNameKeyPressed
//       String n = txtName.getText();
//       int l1 = n.length();
//       char c1 = evt.getKeyChar();
//       
//       if(Character.isLetter(c1)) {
//           if(l1<11) {
//               txtName.setEditable(true);
//           } else {
//               txtName.setEditable(false);
//           }
//       } else {
//           if(Character.isWhitespace(c1) || Character.isISOControl(c1) || evt.getExtendedKeyCode()==KeyEvent.VK_2 || evt.getExtendedKeyCode()==KeyEvent.VK_SHIFT) {
//               txtName.setEditable(true);
//           } else {
//               txtName.setEditable(false);
//           }
//       }
    }//GEN-LAST:event_txtNameKeyPressed

    private void txtNameActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtNameActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtNameActionPerformed

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private com.raven.swing.Button cmdAdd;
    private com.raven.swing.Button cmdDelete;
    private com.raven.swing.Button cmdReset;
    private com.raven.swing.Button cmdUpdate;
    private javax.swing.JCheckBox jCheckBox1;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JScrollPane jScrollPane1;
    public static com.honey.swing.table.Table tableStaff;
    public static com.raven.swing.PasswordField1 txtAdminPass;
    public static com.raven.swing.TextField1 txtName;
    public static com.raven.swing.PasswordField1 txtPass;
    public static com.raven.swing.PasswordField1 txtRePass;
    private javax.swing.JLabel txtinvalid;
    // End of variables declaration//GEN-END:variables
}
