package com.blyn.main;

import java.awt.Color;
import com.blyn.swing.ScrollBar;
import com.blyn.event.EventMenuSelected;
import com.blyn.form.Form_1;
import com.blyn.form.Form_2;
import com.blyn.form.Form_3;
import com.blyn.form.Form_4;
import com.blyn.form.Form_Home;
import com.honey.form.Form4;
import com.raven.component.PanelLoading;
import com.raven.component.PanelLogin;
import com.raven.main.Login;
import java.awt.Toolkit;
import java.awt.event.WindowEvent;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Vector;
import javax.swing.JComponent;
import javax.swing.JFrame;
import javax.swing.JOptionPane;

public class MainAdminV1 extends javax.swing.JFrame {

    private Form_Home home;
    private Form_1 form1;
    private Form_2 form2;
    private Form_3 form3;
    private Form_4 form4;
    private Form4 form5;
    private Login log;
    public static PanelLogin PanelNames;
    
    private static final String username="root";
    private static final String password="Cats1224!";
    private static final String dataConn="jdbc:mysql://localhost:3306/techlogs1";
    private JFrame frame;
    
    public static String timestamp;
    
    Connection sqlConn = null;
    PreparedStatement pst = null;
    PreparedStatement pst1 = null;
    ResultSet rs = null;
    
    public MainAdminV1() {
        initComponents();
        setBackground(new Color(0, 0, 0, 0));
        home = new Form_Home();
        form1 = new Form_1();
        form2 = new Form_2();
        form3 = new Form_3();
        form4 = new Form_4();
        form5 = new Form4();
        PanelNames = new PanelLogin();
        log = new Login();
        menu1.initMoving(MainAdminV1.this);
        menu1.addEventMenuSelected(new EventMenuSelected() {
            @Override
            public void selected(int index) {
                if (index == 0) {
                    setForm(form5);
                } else if (index == 1) {
                    setForm(form4);
                } else if (index == 2) {
                    log.setVisible(true);
                    dispose();

                        try {
                            Class.forName("com.mysql.cj.jdbc.Driver"); 
                            sqlConn = DriverManager.getConnection(dataConn, username, password);
                            pst = sqlConn.prepareStatement("insert into techlogs1(DateTime, Details)values" 
                                    + "(?, ?)");
                            String record_exists = ("SELECT Details from techlogs1 WHERE Details = ?"); 
                            pst1 =sqlConn.prepareStatement(record_exists);
                            pst.setString(1, PanelLoading.timestamp);
                            pst.setString(2, "User Account: " + PanelNames.names + " has logged out.");

                            pst.executeUpdate();
                            
//                            pst1.setString(1, Form4.Day);
//                            rs = pst1.executeQuery();
//                            boolean recordAdded = false;
//
//                            while(!rs.next()) {
//                            pst.executeUpdate();
//                            recordAdded = true;
//                            updateDB();
//                            }
//
//                            if (recordAdded) {      
//                            }
//                            else {
//                            } 
                        } catch (ClassNotFoundException ex){
                            java.util.logging.Logger.getLogger(PanelLoading.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
                        } catch (SQLException ex){
                            java.util.logging.Logger.getLogger(PanelLoading.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
                        }
                    
                } 
//                else if (index == 3) {
//                    System.exit(0);
//
//                        try {
//                            Class.forName("com.mysql.cj.jdbc.Driver"); 
//                            sqlConn = DriverManager.getConnection(dataConn, username, password);
//                            pst = sqlConn.prepareStatement("insert into techlogs1(DateTime, Details)values" 
//                                    + "(?, ?)");
//                            String record_exists = ("SELECT Details from techlogs1 WHERE Details = ?"); 
//                            pst1 =sqlConn.prepareStatement(record_exists);
//                            pst.setString(1, PanelLoading.timestamp);
//                            pst.setString(2, "User Account: " + PanelNames.names + " has logged out.");
//
//                            pst.executeUpdate();
//                            
////                            pst1.setString(1, Form4.Day);
////                            rs = pst1.executeQuery();
////                            boolean recordAdded = false;
////
////                            while(!rs.next()) {
////                            pst.executeUpdate();
////                            recordAdded = true;
////                            updateDB();
////                            }
////
////                            if (recordAdded) {      
////                            }
////                            else {
////                            } 
//                        } catch (ClassNotFoundException ex){
//                            java.util.logging.Logger.getLogger(PanelLoading.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
//                        } catch (SQLException ex){
//                            java.util.logging.Logger.getLogger(PanelLoading.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
//                        }   
//                }
            }
        });
        //  set when system open start with home form
        setForm(new Form_Home());
    }
    
    private void setForm(JComponent com) {
        mainPanel.removeAll();
        mainPanel.add(com);
        mainPanel.repaint();
        mainPanel.revalidate();
    }
    
    public void updateDB() {
        int q, i;
        try {   
            Class.forName("com.mysql.cj.jdbc.Driver");
            sqlConn = DriverManager.getConnection(dataConn, username, password);
            pst = sqlConn.prepareStatement("select * from techlogs1");
            
            rs = pst.executeQuery();
            java.sql.ResultSetMetaData report = rs.getMetaData();
            
            q = report.getColumnCount();         
            while(rs.next()) {
                
                Vector columnData = new Vector();
                
                for(i = 1; i <= q; i++) {
                    columnData.add(rs.getString("DateTime"));
                    columnData.add(rs.getString("Details"));
                }
            }
        }
        catch (Exception ex) {
            JOptionPane.showMessageDialog(null, ex);
        }
    }
    
    private void systemExit() {
        WindowEvent iClose = new WindowEvent(this, WindowEvent.WINDOW_CLOSING);
        Toolkit.getDefaultToolkit().getSystemEventQueue().postEvent(iClose);
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        panelBoard1 = new com.blyn.swing.PanelBoard();
        menu1 = new com.blyn.component.Menu();
        mainPanel = new javax.swing.JPanel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setUndecorated(true);

        panelBoard1.setBackground(new java.awt.Color(242, 242, 242));

        mainPanel.setOpaque(false);
        mainPanel.setLayout(new java.awt.BorderLayout());

        javax.swing.GroupLayout panelBoard1Layout = new javax.swing.GroupLayout(panelBoard1);
        panelBoard1.setLayout(panelBoard1Layout);
        panelBoard1Layout.setHorizontalGroup(
            panelBoard1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelBoard1Layout.createSequentialGroup()
                .addComponent(menu1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(mainPanel, javax.swing.GroupLayout.DEFAULT_SIZE, 1300, Short.MAX_VALUE))
        );
        panelBoard1Layout.setVerticalGroup(
            panelBoard1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(menu1, javax.swing.GroupLayout.DEFAULT_SIZE, 827, Short.MAX_VALUE)
            .addComponent(mainPanel, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(panelBoard1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(panelBoard1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );

        pack();
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    /**
     * @param args the command line arguments
     */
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
            java.util.logging.Logger.getLogger(MainAdminV1.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(MainAdminV1.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(MainAdminV1.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(MainAdminV1.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new MainAdminV1().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JPanel mainPanel;
    private com.blyn.component.Menu menu1;
    private com.blyn.swing.PanelBoard panelBoard1;
    // End of variables declaration//GEN-END:variables
}
