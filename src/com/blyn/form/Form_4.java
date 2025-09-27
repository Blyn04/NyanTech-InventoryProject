package com.blyn.form;

import com.honey.dialog.Message;
import com.honey.main.MainAdmin;
import com.honey.model.ModelCard;
import com.honey.model.ModelStudent;
import com.honey.swing.icon.GoogleMaterialDesignIcons;
import com.honey.swing.icon.IconFontSwing;
import com.honey.swing.noticeboard.ModelNoticeBoard;
import com.honey.swing.table.EventAction;
import java.awt.Color;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Vector;
import javax.swing.Icon;
import javax.swing.ImageIcon;
import javax.swing.JFrame;
import javax.swing.JOptionPane;

public class Form_4 extends javax.swing.JPanel {

    private static final String username="root";
    private static final String password="Cats1224!";
    private static final String dataConn="jdbc:mysql://localhost:3306/techreport";
    private JFrame frame;
    
    Connection sqlConn = null;
    PreparedStatement pst = null;
    ResultSet rs = null;
    
    public Form_4() {
        initComponents();
        setOpaque(false);
        updateDB();
    }

    public void updateDB() {
        int q, i;
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            sqlConn = DriverManager.getConnection(dataConn, username, password);
            pst = sqlConn.prepareStatement("select * from techreport");
            
            rs = pst.executeQuery();
            java.sql.ResultSetMetaData techreport = rs.getMetaData();
            
            q = techreport.getColumnCount();      
            
            while(rs.next()) {
                
                Vector columnData = new Vector();
                
                for(i = 1; i <= q; i++) {
                    columnData.add(rs.getString("ID"));
                    columnData.add(rs.getString("Subject"));
                    columnData.add(rs.getString("Details"));
                    columnData.add(rs.getString("Status"));
                }

            }
        }
        catch (Exception ex) {
            JOptionPane.showMessageDialog(null, ex);
        }
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        cmdSubmit = new com.raven.swing.Button();
        txtSubject = new com.raven.swing.TextField1();
        jScrollPane1 = new javax.swing.JScrollPane();
        txtareadetails = new javax.swing.JTextArea();

        setForeground(new java.awt.Color(0, 0, 255));

        cmdSubmit.setBackground(new java.awt.Color(25, 182, 247));
        cmdSubmit.setBorder(javax.swing.BorderFactory.createEmptyBorder(10, 10, 10, 10));
        cmdSubmit.setForeground(new java.awt.Color(255, 255, 255));
        cmdSubmit.setText("Submit");
        cmdSubmit.setFont(new java.awt.Font("sansserif", 1, 14)); // NOI18N
        cmdSubmit.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cmdSubmitActionPerformed(evt);
            }
        });

        txtSubject.setBackground(new java.awt.Color(245, 245, 245));
        txtSubject.setForeground(new java.awt.Color(0, 0, 0));
        txtSubject.setFont(new java.awt.Font("Dialog", 1, 11)); // NOI18N
        txtSubject.setLabelText("SUBJECT");

        txtareadetails.setColumns(20);
        txtareadetails.setFont(new java.awt.Font("STXihei", 0, 18)); // NOI18N
        txtareadetails.setRows(5);
        jScrollPane1.setViewportView(txtareadetails);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 934, Short.MAX_VALUE)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(txtSubject, javax.swing.GroupLayout.PREFERRED_SIZE, 284, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(0, 0, Short.MAX_VALUE))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                        .addGap(0, 0, Short.MAX_VALUE)
                        .addComponent(cmdSubmit, javax.swing.GroupLayout.PREFERRED_SIZE, 125, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap())
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(txtSubject, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(29, 29, 29)
                .addComponent(cmdSubmit, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 461, Short.MAX_VALUE)
                .addContainerGap())
        );
    }// </editor-fold>//GEN-END:initComponents

    private void cmdSubmitActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cmdSubmitActionPerformed
            try {
                Class.forName("com.mysql.cj.jdbc.Driver");
                sqlConn = DriverManager.getConnection(dataConn, username, password);
                pst = sqlConn.prepareStatement("insert into techreport(Subject,Details,Status)values"
                    + "(?, ?, ?)");

                pst.setString(1, txtSubject.getText());
                pst.setString(2, txtareadetails.getText());
                pst.setString(3, "Queue");

                pst.executeUpdate();
                JOptionPane.showMessageDialog(this,"Thank You For Filling Up The Form!");
                updateDB();
            }

            catch (ClassNotFoundException ex) {
                java.util.logging.Logger.getLogger(Form_4.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
            }
            catch (SQLException ex) {
                java.util.logging.Logger.getLogger(Form_4.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
            }

    }//GEN-LAST:event_cmdSubmitActionPerformed
    
    // Variables declaration - do not modify//GEN-BEGIN:variables
    private com.raven.swing.Button cmdSubmit;
    private javax.swing.JScrollPane jScrollPane1;
    private com.raven.swing.TextField1 txtSubject;
    private javax.swing.JTextArea txtareadetails;
    // End of variables declaration//GEN-END:variables
}
