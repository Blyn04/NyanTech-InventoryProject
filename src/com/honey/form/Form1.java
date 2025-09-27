package com.honey.form;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.text.MessageFormat;
import java.util.Vector;
import javax.swing.JFrame;
import javax.swing.JOptionPane;
import javax.swing.JTable;
import javax.swing.RowFilter;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableRowSorter;

public class Form1 extends javax.swing.JPanel {
    
    private static final String username="root";
    private static final String password="Cats1224!";
    private static final String dataConn="jdbc:mysql://localhost:3306/techreport";
    private JFrame frame;
    
    Connection sqlConn = null;
    PreparedStatement pst = null;
    ResultSet rs = null;


    public Form1() {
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
            pst = sqlConn.prepareStatement("select * from techreport");
            
            rs = pst.executeQuery();
            java.sql.ResultSetMetaData report = rs.getMetaData();
            
            q = report.getColumnCount();
            
            DefaultTableModel RecordTable = (DefaultTableModel)tableReport.getModel();
            RecordTable.setRowCount(0);
            
            while(rs.next()) {
                
                Vector columnData = new Vector();
                
                for(i = 1; i <= q; i++) {
                    columnData.add(rs.getString("ID"));
                    columnData.add(rs.getString("Subject"));
                    columnData.add(rs.getString("Details"));
                    columnData.add(rs.getString("Status"));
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
        tableReport = new com.honey.swing.table.Table();
        jLabel1 = new javax.swing.JLabel();
        comboBoxSuggestion1 = new com.honey.combo_suggestion.ComboBoxSuggestion();
        cmdUpdateStats = new com.raven.swing.Button();
        jScrollPane2 = new javax.swing.JScrollPane();
        jTextArea1 = new javax.swing.JTextArea();

        jPanel1.setOpaque(false);

        tableReport.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "ID", "Subject", "Details", "Status"
            }
        ));
        tableReport.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tableReportMouseClicked(evt);
            }
        });
        jScrollPane1.setViewportView(tableReport);

        jLabel1.setFont(new java.awt.Font("Gadugi", 1, 20)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(16, 153, 214));
        jLabel1.setText("STATUS:");

        comboBoxSuggestion1.setForeground(new java.awt.Color(16, 153, 214));
        comboBoxSuggestion1.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Fix", "Queue" }));
        comboBoxSuggestion1.setFont(new java.awt.Font("Dialog", 0, 18)); // NOI18N

        cmdUpdateStats.setBackground(new java.awt.Color(25, 182, 247));
        cmdUpdateStats.setBorder(javax.swing.BorderFactory.createEmptyBorder(10, 10, 10, 10));
        cmdUpdateStats.setForeground(new java.awt.Color(255, 255, 255));
        cmdUpdateStats.setText("Update");
        cmdUpdateStats.setFont(new java.awt.Font("sansserif", 1, 14)); // NOI18N
        cmdUpdateStats.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cmdUpdateStatsActionPerformed(evt);
            }
        });

        jTextArea1.setEditable(false);
        jTextArea1.setColumns(20);
        jTextArea1.setRows(5);
        jScrollPane2.setViewportView(jTextArea1);

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addContainerGap()
                        .addComponent(jLabel1)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(comboBoxSuggestion1, javax.swing.GroupLayout.PREFERRED_SIZE, 123, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(480, 480, 480))
                    .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 708, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jScrollPane2, javax.swing.GroupLayout.DEFAULT_SIZE, 295, Short.MAX_VALUE))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(cmdUpdateStats, javax.swing.GroupLayout.PREFERRED_SIZE, 125, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addContainerGap())))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(41, 41, 41)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel1)
                    .addComponent(comboBoxSuggestion1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(cmdUpdateStats, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(50, 50, 50)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jScrollPane2)
                    .addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 532, Short.MAX_VALUE)))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, Short.MAX_VALUE))
        );
    }// </editor-fold>//GEN-END:initComponents

    private void tableReportMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tableReportMouseClicked
        DefaultTableModel RecordTable = (DefaultTableModel)tableReport.getModel();
        int SelectedRows = tableReport.getSelectedRow();
        
        jTextArea1.setText(RecordTable.getValueAt(SelectedRows, 2).toString());
        comboBoxSuggestion1.setSelectedItem(RecordTable.getValueAt(SelectedRows, 3).toString());
    }//GEN-LAST:event_tableReportMouseClicked

    private void cmdUpdateStatsActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cmdUpdateStatsActionPerformed
        DefaultTableModel RecordTable = (DefaultTableModel)tableReport.getModel();
        int SelectedRows = tableReport.getSelectedRow();
        
        try {
                    
            int ID = Integer.parseInt(RecordTable.getValueAt(SelectedRows, 0).toString());
            
            Class.forName("com.mysql.cj.jdbc.Driver"); 
            // establish connection
            sqlConn = DriverManager.getConnection(dataConn, username, password);
            pst = sqlConn.prepareStatement("update techreport set Status=? where ID=?"); 
       
            
            pst.setString(1, (String) comboBoxSuggestion1.getSelectedItem());
            pst.setInt(2, ID);
             
            pst.executeUpdate();
            JOptionPane.showMessageDialog(this, "Datebase Updated");
            updateDB();
        }
        
        catch (ClassNotFoundException ex) {
        java.util.logging.Logger.getLogger(Form1.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } 
        catch (SQLException ex) {
             System.err.println(ex);
        }
    }//GEN-LAST:event_cmdUpdateStatsActionPerformed

    
    private void filter(String query) {
    DefaultTableModel RecordTable = (DefaultTableModel)tableReport.getModel();
    TableRowSorter<DefaultTableModel>tr = new TableRowSorter<DefaultTableModel>(RecordTable);
    tableReport.setRowSorter(tr);
    tr.setRowFilter(RowFilter.regexFilter(query));
    }
    
    // Variables declaration - do not modify//GEN-BEGIN:variables
    private com.raven.swing.Button cmdUpdateStats;
    private com.honey.combo_suggestion.ComboBoxSuggestion comboBoxSuggestion1;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JTextArea jTextArea1;
    private com.honey.swing.table.Table tableReport;
    // End of variables declaration//GEN-END:variables
}
