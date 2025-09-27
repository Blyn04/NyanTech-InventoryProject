package com.honey.main;

import static com.blyn.main.MainAdminV1.PanelNames;
import com.raven.main.Login;
import com.honey.component.Header;
import com.honey.component.Menu;
import com.honey.event.EventMenuSelected;
import com.honey.event.EventShowPopupMenu;
import com.honey.form.Form1;
import com.honey.form.Form2;
import com.honey.form.Form3;
import com.honey.form.Form4;
import com.honey.form.Form5;
import com.honey.form.Form6;
import com.honey.form.Form7;
import com.honey.form.Form8;
import com.honey.form.Form_Home;
import com.honey.form.MainForm;
import com.honey.swing.MenuItem;
import com.honey.swing.PopupMenu;
import com.honey.swing.icon.GoogleMaterialDesignIcons;
import com.honey.swing.icon.IconFontSwing;
import com.raven.component.PanelLoading;
import static com.raven.component.PanelLoading.timestamp;
import com.raven.component.PanelLogin;
import java.awt.Component;
import java.awt.Toolkit;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.WindowEvent;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Vector;
import javax.swing.JFrame;
import javax.swing.JOptionPane;
import net.miginfocom.swing.MigLayout;
import org.jdesktop.animation.timing.Animator;
import org.jdesktop.animation.timing.TimingTarget;
import org.jdesktop.animation.timing.TimingTargetAdapter;

public class MainAdmin extends javax.swing.JFrame {

    private static final String username="root";
    private static final String password="Cats1224!";
    private static final String dataConn="jdbc:mysql://localhost:3306/techlogs1";
    private JFrame frame;
    
    public static String timestamp;
    
    Connection sqlConn = null;
    PreparedStatement pst = null;
    PreparedStatement pst1 = null;
    ResultSet rs = null;
    
    private MigLayout layout;
    private Menu menu;
    private Header header;
    public static MainForm main;
    private Animator animator;
    private Login log;

    public MainAdmin() {
        initComponents();
        init();
    }

    private void init() {
        layout = new MigLayout("fill", "0[]0[100%, fill]0", "0[fill, top]0");
        bg.setLayout(layout);
        menu = new Menu();
        header = new Header();
        main = new MainForm();
        log = new Login();
        menu.addEvent(new EventMenuSelected() {
            @Override
            public void menuSelected(int menuIndex, int subMenuIndex) {
                System.out.println("Menu Index : " + menuIndex + " SubMenu Index " + subMenuIndex);
                if (menuIndex == 0) {
                    if (subMenuIndex == 0) {
                        main.showForm(new Form_Home());
                    } else if (subMenuIndex == 1) {
                        main.showForm(new Form5());
                    } else if (subMenuIndex == 2) {
                        main.showForm(new Form6());
                    } else if (subMenuIndex == 3) {
                        main.showForm(new Form2());
                    } 
                } else if(menuIndex == 1) {
                    if(subMenuIndex == 0) {
                       main.showForm(new Form4());
                    } else if(subMenuIndex == 1) {
                        main.showForm(new Form3());
                    } else if(subMenuIndex == 2) {
                        main.showForm(new Form7());
                    } else if(subMenuIndex == 3) {
                        main.showForm(new Form8());
                    } 
                } else if(menuIndex == 2) {
                    if(subMenuIndex == 0) {
                        main.showForm(new Form1());
                    } else if(subMenuIndex == 1) {
                        log.setVisible(true);
                        dispose();
                        
                        String names = PanelLogin.txtUser.getText(); 
                        try {
                            Class.forName("com.mysql.cj.jdbc.Driver"); 
                            sqlConn = DriverManager.getConnection(dataConn, username, password);
                            pst = sqlConn.prepareStatement("insert into techlogs1(DateTime, Details)values" 
                                    + "(?, ?)");
                            String record_exists = ("SELECT Details from techlogs1 WHERE Details = ?"); 
                            pst1 =sqlConn.prepareStatement(record_exists);
                            pst.setString(1, PanelLoading.timestamp);
                            pst.setString(2, "User Account: " + PanelLogin.names + " has logged out.");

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
                        
                    } else if(subMenuIndex == 2) {
                        systemExit();

                        String names = PanelLogin.txtUser.getText(); 
                        try {
                            Class.forName("com.mysql.cj.jdbc.Driver"); 
                            sqlConn = DriverManager.getConnection(dataConn, username, password);
                            pst = sqlConn.prepareStatement("insert into techlogs1(DateTime, Details)values" 
                                    + "(?, ?)");
                            String record_exists = ("SELECT Details from techlogs1 WHERE Details = ?"); 
                            pst1 =sqlConn.prepareStatement(record_exists);
                            pst.setString(1, PanelLoading.timestamp);
                            pst.setString(2, "User Account: " + PanelLogin.names + " has logged out.");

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
                }
            }
        });
        menu.addEventShowPopup(new EventShowPopupMenu() {
            @Override
            public void showPopup(Component com) {
                MenuItem item = (MenuItem) com;
                PopupMenu popup = new PopupMenu(MainAdmin.this, item.getIndex(), item.getEventSelected(), item.getMenu().getSubMenu());
                int x = MainAdmin.this.getX() + 52;
                int y = MainAdmin.this.getY() + com.getY() + 86;
                popup.setLocation(x, y);
                popup.setVisible(true);
            }
        });
        menu.initMenuItem();
        bg.add(menu, "w 230!, spany 2");    // Span Y 2cell
        bg.add(header, "h 50!, wrap");
        bg.add(main, "w 100%, h 100%");
        TimingTarget target = new TimingTargetAdapter() {
            @Override
            public void timingEvent(float fraction) {
                double width;
                if (menu.isShowMenu()) {
                    width = 60 + (170 * (1f - fraction));
                } else {
                    width = 60 + (170 * fraction);
                }
                layout.setComponentConstraints(menu, "w " + width + "!, spany2");
                menu.revalidate();
            }

            @Override
            public void end() {
                menu.setShowMenu(!menu.isShowMenu());
                menu.setEnableMenu(true);
            }

        };
        animator = new Animator(500, target);
        animator.setResolution(0);
        animator.setDeceleration(0.5f);
        animator.setAcceleration(0.5f);
        header.addMenuEvent(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent ae) {
                if (!animator.isRunning()) {
                    animator.start();
                }
                menu.setEnableMenu(false);
                if (menu.isShowMenu()) {
                    menu.hideallMenu();
                }
            }
        });
        //  Init google icon font
        IconFontSwing.register(GoogleMaterialDesignIcons.getIconFont());
        //  Start with this form
        main.showForm(new Form_Home());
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

        bg = new javax.swing.JLayeredPane();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setUndecorated(true);

        bg.setBackground(new java.awt.Color(245, 245, 245));
        bg.setOpaque(true);

        javax.swing.GroupLayout bgLayout = new javax.swing.GroupLayout(bg);
        bg.setLayout(bgLayout);
        bgLayout.setHorizontalGroup(
            bgLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 1548, Short.MAX_VALUE)
        );
        bgLayout.setVerticalGroup(
            bgLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 852, Short.MAX_VALUE)
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(bg, javax.swing.GroupLayout.Alignment.TRAILING)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(bg, javax.swing.GroupLayout.Alignment.TRAILING)
        );

        pack();
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents
   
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
            java.util.logging.Logger.getLogger(MainAdmin.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(MainAdmin.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(MainAdmin.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(MainAdmin.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            @Override
            public void run() {
                new MainAdmin().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLayeredPane bg;
    // End of variables declaration//GEN-END:variables

}
