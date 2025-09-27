package com.honey.form;

import com.honey.form.Form3;
import java.awt.Color;
import com.honey.form.Form2;
import com.honey.main.MainAdmin;
import com.raven.component.PanelLogin;
import java.awt.Window;
import java.awt.event.ActionListener;
import java.awt.event.KeyEvent;
import java.awt.event.MouseEvent;
import java.awt.print.PrinterException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.text.DecimalFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.Vector;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.JComponent;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JTextField;
import javax.swing.SwingUtilities;
import javax.swing.table.DefaultTableModel;

public class Form4 extends javax.swing.JPanel {
    
    private static final String username="root";
    private static final String password="Cats1224!";
    private static final String dataConn="jdbc:mysql://localhost:3306/techorder";
    private JFrame frame;
    
    Connection sqlConn = null;
    PreparedStatement pst = null;
    PreparedStatement pst1 = null;
    ResultSet rs = null;
    ArrayList<String> categories = new ArrayList<>();

    public double Total = 0.00;
    public int x = 0;
    public double Vat = 0.00;
    public double discount = 0.00;
    public double amount = 0.00;
    public static  String names = PanelLogin.txtUser.getText();
    DecimalFormat formatter = new DecimalFormat("##,###.00");
    public static String item;
    public static String Pric;
    public static int Q1, Q2, Q3, Q4, Q5, Q6, Q7, Q8;   
    public static String TA;
        
    public static String Timees;
    public static String Day;
    
    public Form4() {
        initComponents();
        setOpaque(false);
        initData();
    }
    
    private void initData() {
        updateDB();
        setTime();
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
            }
        }
        catch (Exception ex) {
            JOptionPane.showMessageDialog(null, ex);
        }
    }
    
    public void duDate() {
        txtVat.setText(formatter.format(Vat));
        txtDiscount.setText(formatter.format(discount));
        txtSubTotal.setText(formatter.format(Total));
        txtTotal.setText(formatter.format((Total + Vat) - discount));
    }
    
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        comboSuggestionUI1 = new com.honey.combo_suggestion.ComboSuggestionUI();
        jPanel2 = new javax.swing.JPanel();
        jPanel3 = new javax.swing.JPanel();
        txtImageLaptop1 = new javax.swing.JLabel();
        labelName = new javax.swing.JLabel();
        LabelPrice = new javax.swing.JLabel();
        LabelQuantity = new javax.swing.JLabel();
        LabelPurchase = new javax.swing.JLabel();
        LabelType = new javax.swing.JLabel();
        LabelSpecs = new javax.swing.JLabel();
        LabelType1 = new javax.swing.JLabel();
        LabelPrice1 = new javax.swing.JLabel();
        jCheckBox1 = new javax.swing.JCheckBox();
        jSpinner1 = new javax.swing.JSpinner();
        LabelType4 = new javax.swing.JLabel();
        LabelType5 = new javax.swing.JLabel();
        jPanel9 = new javax.swing.JPanel();
        txtImageLaptop6 = new javax.swing.JLabel();
        labelName5 = new javax.swing.JLabel();
        LabelPrice10 = new javax.swing.JLabel();
        LabelQuantity5 = new javax.swing.JLabel();
        LabelPurchase5 = new javax.swing.JLabel();
        LabelType10 = new javax.swing.JLabel();
        LabelSpecs5 = new javax.swing.JLabel();
        LabelType11 = new javax.swing.JLabel();
        LabelPrice11 = new javax.swing.JLabel();
        jCheckBox6 = new javax.swing.JCheckBox();
        jSpinner3 = new javax.swing.JSpinner();
        LabelType12 = new javax.swing.JLabel();
        LabelType13 = new javax.swing.JLabel();
        jPanel1 = new javax.swing.JPanel();
        txtCustomer = new com.raven.swing.TextField1();
        cmdReset = new com.raven.swing.Button();
        cmdReceipt = new com.raven.swing.Button();
        cmdTotal = new com.raven.swing.Button();
        cmboTransType = new com.honey.combo_suggestion.ComboBoxSuggestion();
        cmboCustType = new com.honey.combo_suggestion.ComboBoxSuggestion();
        txtDate = new javax.swing.JLabel();
        txtTime = new javax.swing.JLabel();
        txtNum = new com.raven.swing.TextField1();
        txtinvalid = new javax.swing.JLabel();
        txtAmount = new com.raven.swing.TextField1();
        jPanel5 = new javax.swing.JPanel();
        txtImageLaptop2 = new javax.swing.JLabel();
        labelName1 = new javax.swing.JLabel();
        LabelPrice2 = new javax.swing.JLabel();
        LabelQuantity1 = new javax.swing.JLabel();
        LabelPurchase1 = new javax.swing.JLabel();
        LabelType2 = new javax.swing.JLabel();
        LabelSpecs1 = new javax.swing.JLabel();
        LabelType3 = new javax.swing.JLabel();
        LabelPrice3 = new javax.swing.JLabel();
        jCheckBox2 = new javax.swing.JCheckBox();
        jSpinner2 = new javax.swing.JSpinner();
        LabelType6 = new javax.swing.JLabel();
        jPanel13 = new javax.swing.JPanel();
        txtImageLaptop10 = new javax.swing.JLabel();
        labelName9 = new javax.swing.JLabel();
        LabelPrice18 = new javax.swing.JLabel();
        LabelQuantity9 = new javax.swing.JLabel();
        LabelPurchase9 = new javax.swing.JLabel();
        LabelType18 = new javax.swing.JLabel();
        LabelSpecs9 = new javax.swing.JLabel();
        LabelType19 = new javax.swing.JLabel();
        LabelPrice19 = new javax.swing.JLabel();
        jCheckBox10 = new javax.swing.JCheckBox();
        jSpinner6 = new javax.swing.JSpinner();
        LabelType20 = new javax.swing.JLabel();
        LabelType21 = new javax.swing.JLabel();
        jPanel15 = new javax.swing.JPanel();
        txtImageLaptop12 = new javax.swing.JLabel();
        labelName11 = new javax.swing.JLabel();
        LabelPrice22 = new javax.swing.JLabel();
        LabelQuantity11 = new javax.swing.JLabel();
        LabelPurchase11 = new javax.swing.JLabel();
        LabelType22 = new javax.swing.JLabel();
        LabelSpecs11 = new javax.swing.JLabel();
        LabelType23 = new javax.swing.JLabel();
        LabelPrice23 = new javax.swing.JLabel();
        jCheckBox12 = new javax.swing.JCheckBox();
        jSpinner5 = new javax.swing.JSpinner();
        LabelType30 = new javax.swing.JLabel();
        LabelType31 = new javax.swing.JLabel();
        jPanel16 = new javax.swing.JPanel();
        txtImageLaptop13 = new javax.swing.JLabel();
        labelName12 = new javax.swing.JLabel();
        LabelPrice24 = new javax.swing.JLabel();
        LabelQuantity12 = new javax.swing.JLabel();
        LabelPurchase12 = new javax.swing.JLabel();
        LabelType24 = new javax.swing.JLabel();
        LabelSpecs12 = new javax.swing.JLabel();
        LabelType25 = new javax.swing.JLabel();
        LabelPrice25 = new javax.swing.JLabel();
        jCheckBox13 = new javax.swing.JCheckBox();
        jSpinner4 = new javax.swing.JSpinner();
        LabelType32 = new javax.swing.JLabel();
        LabelType33 = new javax.swing.JLabel();
        jPanel18 = new javax.swing.JPanel();
        txtImageLaptop14 = new javax.swing.JLabel();
        labelName13 = new javax.swing.JLabel();
        LabelPrice26 = new javax.swing.JLabel();
        LabelQuantity13 = new javax.swing.JLabel();
        LabelPurchase13 = new javax.swing.JLabel();
        LabelType26 = new javax.swing.JLabel();
        LabelSpecs13 = new javax.swing.JLabel();
        LabelType27 = new javax.swing.JLabel();
        LabelPrice27 = new javax.swing.JLabel();
        jCheckBox14 = new javax.swing.JCheckBox();
        jSpinner7 = new javax.swing.JSpinner();
        LabelType34 = new javax.swing.JLabel();
        LabelType35 = new javax.swing.JLabel();
        jPanel19 = new javax.swing.JPanel();
        txtImageLaptop15 = new javax.swing.JLabel();
        labelName14 = new javax.swing.JLabel();
        LabelPrice28 = new javax.swing.JLabel();
        LabelQuantity14 = new javax.swing.JLabel();
        LabelPurchase14 = new javax.swing.JLabel();
        LabelType28 = new javax.swing.JLabel();
        LabelSpecs14 = new javax.swing.JLabel();
        LabelType29 = new javax.swing.JLabel();
        LabelPrice29 = new javax.swing.JLabel();
        jCheckBox15 = new javax.swing.JCheckBox();
        jSpinner8 = new javax.swing.JSpinner();
        LabelType36 = new javax.swing.JLabel();
        LabelType37 = new javax.swing.JLabel();
        jPanel17 = new javax.swing.JPanel();
        txtTotal = new javax.swing.JTextField();
        txtVat = new javax.swing.JTextField();
        txtDiscount = new javax.swing.JTextField();
        jLabel4 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        jScrollPane2 = new javax.swing.JScrollPane();
        jTextArea2 = new javax.swing.JTextArea();
        txtSubTotal = new javax.swing.JTextField();
        jLabel1 = new javax.swing.JLabel();

        jPanel2.setBackground(new java.awt.Color(255, 255, 255));
        jPanel2.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(230, 230, 230), 2));

        jPanel3.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(230, 230, 230), 2));

        txtImageLaptop1.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        txtImageLaptop1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/com/honey/icon/items/asus_rog_strix_g151-removebg-preview.png"))); // NOI18N
        txtImageLaptop1.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                txtImageLaptop1MouseClicked(evt);
            }
        });

        labelName.setText("Name");

        LabelPrice.setText("Price");

        LabelQuantity.setText("Quantity");

        LabelPurchase.setText("Purchase");

        LabelType.setText("ASUS ROG STRIX G15");

        LabelSpecs.setText("Specs");

        LabelType1.setText("i5 9300h, 32GB RAM");

        LabelPrice1.setText("Php 50,000.00");

        jCheckBox1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jCheckBox1ActionPerformed(evt);
            }
        });

        jSpinner1.setModel(new javax.swing.SpinnerNumberModel(0, 0, 50, 1));

        LabelType4.setText("NVIDIA GTX 1650 Ti ");

        LabelType5.setText("4GB GDDR6 512GB SSD");

        javax.swing.GroupLayout jPanel3Layout = new javax.swing.GroupLayout(jPanel3);
        jPanel3.setLayout(jPanel3Layout);
        jPanel3Layout.setHorizontalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(txtImageLaptop1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(LabelSpecs)
                    .addComponent(LabelPurchase)
                    .addComponent(LabelPrice)
                    .addComponent(LabelQuantity)
                    .addComponent(labelName))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel3Layout.createSequentialGroup()
                            .addComponent(jCheckBox1)
                            .addGap(129, 129, 129))
                        .addGroup(jPanel3Layout.createSequentialGroup()
                            .addComponent(LabelType)
                            .addContainerGap()))
                    .addGroup(jPanel3Layout.createSequentialGroup()
                        .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                .addComponent(LabelType1, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 138, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addComponent(LabelType4, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 138, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addComponent(LabelType5, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 138, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addComponent(LabelPrice1))
                            .addComponent(jSpinner1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addContainerGap())))
        );
        jPanel3Layout.setVerticalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addComponent(txtImageLaptop1, javax.swing.GroupLayout.PREFERRED_SIZE, 110, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(labelName)
                    .addComponent(LabelType))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(LabelType1)
                    .addComponent(LabelSpecs))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(LabelType4)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(LabelType5)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(LabelPrice1)
                    .addComponent(LabelPrice))
                .addGap(5, 5, 5)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(LabelQuantity)
                    .addComponent(jSpinner1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jCheckBox1)
                    .addComponent(LabelPurchase))
                .addContainerGap())
        );

        jCheckBox1.getAccessibleContext().setAccessibleName("jCheckBox");
        jSpinner1.getAccessibleContext().setAccessibleName("jSpinner");
        jSpinner1.getAccessibleContext().setAccessibleDescription("");

        jPanel9.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(230, 230, 230), 2));
        jPanel9.setPreferredSize(new java.awt.Dimension(226, 275));

        txtImageLaptop6.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        txtImageLaptop6.setIcon(new javax.swing.ImageIcon(getClass().getResource("/com/honey/icon/items/HP_Pavilion_Gaming_15-Inch_Laptop__Intel_Core_i5-9300H__NVIDIA_GeForce_GTX_1650__12GB_RAM__512GB_SSD__Windows_10__15-dk0042nr__Black_-removebg-preview.png"))); // NOI18N

        labelName5.setText("Name");

        LabelPrice10.setText("Price");

        LabelQuantity5.setText("Quantity");

        LabelPurchase5.setText("Purchase");

        LabelType10.setText("HP PAVILLION GAMING 15");

        LabelSpecs5.setText("Specs");

        LabelType11.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        LabelType11.setText("i5 9300h, 12GB RAM");

        LabelPrice11.setText("Php 48,000.00");

        jCheckBox6.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jCheckBox6ActionPerformed(evt);
            }
        });

        jSpinner3.setModel(new javax.swing.SpinnerNumberModel(0, 0, 50, 1));

        LabelType12.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        LabelType12.setText("4GB GDDR6 512GB SSD");

        LabelType13.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        LabelType13.setText("NVIDIA GTX 1650");

        javax.swing.GroupLayout jPanel9Layout = new javax.swing.GroupLayout(jPanel9);
        jPanel9.setLayout(jPanel9Layout);
        jPanel9Layout.setHorizontalGroup(
            jPanel9Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(txtImageLaptop6, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addGroup(jPanel9Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel9Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel9Layout.createSequentialGroup()
                        .addComponent(LabelPurchase5)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(jCheckBox6))
                    .addGroup(jPanel9Layout.createSequentialGroup()
                        .addComponent(LabelQuantity5)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(jSpinner3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(jPanel9Layout.createSequentialGroup()
                        .addGroup(jPanel9Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(labelName5)
                            .addComponent(LabelSpecs5)
                            .addComponent(LabelPrice10))
                        .addGap(18, 18, 18)
                        .addGroup(jPanel9Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(LabelPrice11)
                            .addComponent(LabelType11)
                            .addComponent(LabelType10)
                            .addComponent(LabelType12)
                            .addComponent(LabelType13))))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        jPanel9Layout.setVerticalGroup(
            jPanel9Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel9Layout.createSequentialGroup()
                .addComponent(txtImageLaptop6, javax.swing.GroupLayout.PREFERRED_SIZE, 110, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel9Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(labelName5)
                    .addComponent(LabelType10))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel9Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(LabelType11)
                    .addComponent(LabelSpecs5))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(LabelType12)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(LabelType13)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 7, Short.MAX_VALUE)
                .addGroup(jPanel9Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(LabelPrice10)
                    .addComponent(LabelPrice11))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(jPanel9Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(LabelQuantity5)
                    .addComponent(jSpinner3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel9Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jCheckBox6)
                    .addComponent(LabelPurchase5))
                .addContainerGap())
        );

        jCheckBox6.getAccessibleContext().setAccessibleName("jCheckBox");
        jSpinner3.getAccessibleContext().setAccessibleName("jSpinner");
        jSpinner3.getAccessibleContext().setAccessibleDescription("");

        jPanel1.setBackground(new java.awt.Color(255, 255, 255));

        txtCustomer.setBackground(new java.awt.Color(255, 255, 255));
        txtCustomer.setForeground(new java.awt.Color(0, 0, 0));
        txtCustomer.setFont(new java.awt.Font("Dialog", 1, 12)); // NOI18N
        txtCustomer.setLabelText("CUSTOMER NAME");
        txtCustomer.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                txtCustomerKeyPressed(evt);
            }
            public void keyReleased(java.awt.event.KeyEvent evt) {
                txtCustomerKeyReleased(evt);
            }
        });

        cmdReset.setBackground(new java.awt.Color(25, 182, 247));
        cmdReset.setBorder(javax.swing.BorderFactory.createEmptyBorder(10, 10, 10, 10));
        cmdReset.setForeground(new java.awt.Color(255, 255, 255));
        cmdReset.setText("RESET");
        cmdReset.setFont(new java.awt.Font("sansserif", 1, 14)); // NOI18N
        cmdReset.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cmdResetActionPerformed(evt);
            }
        });

        cmdReceipt.setBackground(new java.awt.Color(25, 182, 247));
        cmdReceipt.setBorder(javax.swing.BorderFactory.createEmptyBorder(10, 10, 10, 10));
        cmdReceipt.setForeground(new java.awt.Color(255, 255, 255));
        cmdReceipt.setText("RECEIPT");
        cmdReceipt.setFont(new java.awt.Font("sansserif", 1, 14)); // NOI18N
        cmdReceipt.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cmdReceiptActionPerformed(evt);
            }
        });

        cmdTotal.setBackground(new java.awt.Color(25, 182, 247));
        cmdTotal.setBorder(javax.swing.BorderFactory.createEmptyBorder(10, 10, 10, 10));
        cmdTotal.setForeground(new java.awt.Color(255, 255, 255));
        cmdTotal.setText("TOTAL");
        cmdTotal.setFont(new java.awt.Font("sansserif", 1, 14)); // NOI18N
        cmdTotal.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cmdTotalActionPerformed(evt);
            }
        });

        cmboTransType.setBackground(new java.awt.Color(16, 153, 214));
        cmboTransType.setForeground(new java.awt.Color(16, 153, 214));
        cmboTransType.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Cash", "Gcash", "Bank" }));
        cmboTransType.setFont(new java.awt.Font("Dialog", 0, 18)); // NOI18N

        cmboCustType.setBackground(new java.awt.Color(16, 153, 214));
        cmboCustType.setForeground(new java.awt.Color(16, 153, 214));
        cmboCustType.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Regular", "PWD", "Senior" }));
        cmboCustType.setFont(new java.awt.Font("Dialog", 0, 18)); // NOI18N

        txtDate.setBackground(new java.awt.Color(255, 255, 255));
        txtDate.setFont(new java.awt.Font("Leelawadee UI", 1, 25)); // NOI18N
        txtDate.setForeground(new java.awt.Color(16, 153, 214));
        txtDate.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);

        txtTime.setBackground(new java.awt.Color(255, 255, 255));
        txtTime.setFont(new java.awt.Font("Leelawadee UI Semilight", 1, 48)); // NOI18N
        txtTime.setForeground(new java.awt.Color(16, 153, 214));
        txtTime.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);

        txtNum.setBackground(new java.awt.Color(255, 255, 255));
        txtNum.setForeground(new java.awt.Color(0, 0, 0));
        txtNum.setFont(new java.awt.Font("Dialog", 1, 12)); // NOI18N
        txtNum.setLabelText("NUMBER");
        txtNum.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtNumActionPerformed(evt);
            }
        });
        txtNum.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                txtNumKeyPressed(evt);
            }
            public void keyReleased(java.awt.event.KeyEvent evt) {
                txtNumKeyReleased(evt);
            }
        });

        txtinvalid.setFont(new java.awt.Font("Dialog", 1, 11)); // NOI18N
        txtinvalid.setForeground(new java.awt.Color(255, 0, 0));

        txtAmount.setBackground(new java.awt.Color(255, 255, 255));
        txtAmount.setForeground(new java.awt.Color(0, 0, 0));
        txtAmount.setFont(new java.awt.Font("Dialog", 1, 12)); // NOI18N
        txtAmount.setLabelText("AMOUNT");
        txtAmount.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                txtAmountKeyPressed(evt);
            }
            public void keyReleased(java.awt.event.KeyEvent evt) {
                txtAmountKeyReleased(evt);
            }
        });

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(txtCustomer, javax.swing.GroupLayout.DEFAULT_SIZE, 237, Short.MAX_VALUE)
                            .addComponent(txtNum, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(cmdReceipt, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                                .addComponent(txtAmount, javax.swing.GroupLayout.PREFERRED_SIZE, 225, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(39, 39, 39)
                                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                    .addComponent(cmdReset, javax.swing.GroupLayout.DEFAULT_SIZE, 82, Short.MAX_VALUE)
                                    .addComponent(cmdTotal, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))))
                    .addComponent(txtinvalid, javax.swing.GroupLayout.PREFERRED_SIZE, 225, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(26, 26, 26)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(txtDate, javax.swing.GroupLayout.DEFAULT_SIZE, 304, Short.MAX_VALUE)
                            .addComponent(txtTime, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(cmboTransType, javax.swing.GroupLayout.PREFERRED_SIZE, 123, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(29, 29, 29)
                        .addComponent(cmboCustType, javax.swing.GroupLayout.PREFERRED_SIZE, 123, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addContainerGap())))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(5, 5, 5)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(cmdReceipt, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addComponent(txtCustomer, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                    .addComponent(txtNum, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(txtAmount, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(txtinvalid, javax.swing.GroupLayout.PREFERRED_SIZE, 19, javax.swing.GroupLayout.PREFERRED_SIZE))))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(cmboCustType, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(cmboTransType, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addComponent(cmdReset, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(txtTime, javax.swing.GroupLayout.PREFERRED_SIZE, 58, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(txtDate, javax.swing.GroupLayout.PREFERRED_SIZE, 58, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(cmdTotal, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))))
                .addContainerGap(38, Short.MAX_VALUE))
        );

        jPanel5.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(230, 230, 230), 2));

        txtImageLaptop2.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        txtImageLaptop2.setIcon(new javax.swing.ImageIcon(getClass().getResource("/com/honey/icon/items/HP_Laptop_i5_i7_32gb_ram_512_gb_1tb_ssd1-removebg-preview.png"))); // NOI18N
        txtImageLaptop2.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                txtImageLaptop2MouseClicked(evt);
            }
        });

        labelName1.setText("Name");

        LabelPrice2.setText("Price");

        LabelQuantity1.setText("Quantity");

        LabelPurchase1.setText("Purchase");

        LabelType2.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        LabelType2.setText("HP LAPTOP");

        LabelSpecs1.setText("Specs");

        LabelType3.setText("i5 10300h, 32GB RAM");

        LabelPrice3.setText("Php 38,000.00");

        jCheckBox2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jCheckBox2ActionPerformed(evt);
            }
        });

        jSpinner2.setModel(new javax.swing.SpinnerNumberModel(0, 0, 50, 1));

        LabelType6.setText("512GB SSD");

        javax.swing.GroupLayout jPanel5Layout = new javax.swing.GroupLayout(jPanel5);
        jPanel5.setLayout(jPanel5Layout);
        jPanel5Layout.setHorizontalGroup(
            jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(txtImageLaptop2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addGroup(jPanel5Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel5Layout.createSequentialGroup()
                        .addComponent(LabelPurchase1)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(jCheckBox2)
                        .addGap(129, 129, 129))
                    .addGroup(jPanel5Layout.createSequentialGroup()
                        .addComponent(LabelPrice2)
                        .addGap(34, 34, 34)
                        .addComponent(LabelPrice3)
                        .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                    .addGroup(jPanel5Layout.createSequentialGroup()
                        .addGroup(jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanel5Layout.createSequentialGroup()
                                .addComponent(LabelQuantity1)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                .addComponent(jSpinner2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(jPanel5Layout.createSequentialGroup()
                                .addGroup(jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                                    .addComponent(LabelSpecs1)
                                    .addComponent(labelName1))
                                .addGap(29, 29, 29)
                                .addGroup(jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(LabelType2)
                                    .addComponent(LabelType3)
                                    .addComponent(LabelType6))))
                        .addGap(0, 0, Short.MAX_VALUE))))
        );
        jPanel5Layout.setVerticalGroup(
            jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel5Layout.createSequentialGroup()
                .addComponent(txtImageLaptop2, javax.swing.GroupLayout.PREFERRED_SIZE, 98, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(15, 15, 15)
                .addGroup(jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(labelName1)
                    .addComponent(LabelType2))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(LabelType3, javax.swing.GroupLayout.PREFERRED_SIZE, 15, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(LabelSpecs1))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(LabelType6, javax.swing.GroupLayout.PREFERRED_SIZE, 15, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGroup(jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(LabelPrice3)
                    .addComponent(LabelPrice2))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(LabelQuantity1, javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(jSpinner2, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(LabelPurchase1)
                    .addComponent(jCheckBox2))
                .addContainerGap())
        );

        jCheckBox2.getAccessibleContext().setAccessibleName("jCheckBox");
        jSpinner2.getAccessibleContext().setAccessibleName("jSpinner");
        jSpinner2.getAccessibleContext().setAccessibleDescription("");

        jPanel13.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(230, 230, 230), 2));
        jPanel13.setPreferredSize(new java.awt.Dimension(226, 275));

        txtImageLaptop10.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        txtImageLaptop10.setIcon(new javax.swing.ImageIcon(getClass().getResource("/com/honey/icon/items/tuf_gaming_f15_rtx_3050_4g_ddr6__15_fhd_i7_12700h_8gb_512_gb_pice3_ssd-removebg-preview.png"))); // NOI18N

        labelName9.setText("Name");

        LabelPrice18.setText("Price");

        LabelQuantity9.setText("Quantity");

        LabelPurchase9.setText("Purchase");

        LabelType18.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        LabelType18.setText("TUF GAMING F15");

        LabelSpecs9.setText("Specs");

        LabelType19.setText("i7 12700h, 512GB SSD");

        LabelPrice19.setText("Php 52,000.00");

        jCheckBox10.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jCheckBox10ActionPerformed(evt);
            }
        });

        jSpinner6.setModel(new javax.swing.SpinnerNumberModel(0, 0, 50, 1));

        LabelType20.setText("8GB RAM, NVIDIA RTX 3050 ");

        LabelType21.setText("4GB DDR6");

        javax.swing.GroupLayout jPanel13Layout = new javax.swing.GroupLayout(jPanel13);
        jPanel13.setLayout(jPanel13Layout);
        jPanel13Layout.setHorizontalGroup(
            jPanel13Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(txtImageLaptop10, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addGroup(jPanel13Layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGroup(jPanel13Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel13Layout.createSequentialGroup()
                        .addGroup(jPanel13Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(LabelSpecs9)
                            .addComponent(labelName9))
                        .addGap(35, 35, 35)
                        .addGroup(jPanel13Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(LabelType19)
                            .addComponent(LabelType18)
                            .addComponent(LabelType20)))
                    .addGroup(jPanel13Layout.createSequentialGroup()
                        .addGroup(jPanel13Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(LabelPurchase9)
                            .addComponent(LabelQuantity9)
                            .addComponent(LabelPrice18))
                        .addGap(18, 18, 18)
                        .addGroup(jPanel13Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(LabelPrice19)
                            .addComponent(jSpinner6, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jCheckBox10)
                            .addComponent(LabelType21)))))
        );
        jPanel13Layout.setVerticalGroup(
            jPanel13Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel13Layout.createSequentialGroup()
                .addComponent(txtImageLaptop10, javax.swing.GroupLayout.PREFERRED_SIZE, 124, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel13Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(labelName9)
                    .addComponent(LabelType18))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel13Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(LabelSpecs9)
                    .addComponent(LabelType19))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(LabelType20)
                .addGap(5, 5, 5)
                .addComponent(LabelType21)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel13Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(LabelPrice18)
                    .addComponent(LabelPrice19))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGroup(jPanel13Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(LabelQuantity9)
                    .addComponent(jSpinner6, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(1, 1, 1)
                .addGroup(jPanel13Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(LabelPurchase9)
                    .addComponent(jCheckBox10))
                .addContainerGap())
        );

        jCheckBox10.getAccessibleContext().setAccessibleName("jCheckBox");
        jSpinner6.getAccessibleContext().setAccessibleName("jSpinner");
        jSpinner6.getAccessibleContext().setAccessibleDescription("");

        jPanel15.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(230, 230, 230), 2));

        txtImageLaptop12.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        txtImageLaptop12.setIcon(new javax.swing.ImageIcon(getClass().getResource("/com/honey/icon/items/acer-predator-helios-300-173-gaming-laptop-144hz-i7-12700h-rtx-3060-6gb-16gb-ddr5-512gb-ssd-black--removebg-preview.png"))); // NOI18N

        labelName11.setText("Name");

        LabelPrice22.setText("Price");

        LabelQuantity11.setText("Quantity");

        LabelPurchase11.setText("Purchase");

        LabelType22.setText("PREDATOR HELIOUS");

        LabelSpecs11.setText("Specs");

        LabelType23.setText("i7 12700h, RTX 3060");

        LabelPrice23.setText("Php 52,000.00");

        jCheckBox12.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jCheckBox12ActionPerformed(evt);
            }
        });

        jSpinner5.setModel(new javax.swing.SpinnerNumberModel(0, 0, 50, 1));

        LabelType30.setText("6GB DDR5 512GB SSD");

        LabelType31.setText("8GB RAM");

        javax.swing.GroupLayout jPanel15Layout = new javax.swing.GroupLayout(jPanel15);
        jPanel15.setLayout(jPanel15Layout);
        jPanel15Layout.setHorizontalGroup(
            jPanel15Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel15Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel15Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel15Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addGroup(jPanel15Layout.createSequentialGroup()
                            .addGroup(jPanel15Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                .addComponent(LabelPrice22)
                                .addComponent(LabelQuantity11))
                            .addGap(18, 18, 18))
                        .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel15Layout.createSequentialGroup()
                            .addComponent(LabelPurchase11)
                            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)))
                    .addGroup(jPanel15Layout.createSequentialGroup()
                        .addGroup(jPanel15Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(labelName11)
                            .addComponent(LabelSpecs11))
                        .addGap(29, 29, 29)))
                .addGroup(jPanel15Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jSpinner5, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jCheckBox12)
                    .addComponent(LabelType23)
                    .addComponent(LabelType22)
                    .addComponent(LabelType30)
                    .addComponent(LabelType31)
                    .addComponent(LabelPrice23))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
            .addComponent(txtImageLaptop12, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        jPanel15Layout.setVerticalGroup(
            jPanel15Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel15Layout.createSequentialGroup()
                .addComponent(txtImageLaptop12, javax.swing.GroupLayout.PREFERRED_SIZE, 107, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGroup(jPanel15Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel15Layout.createSequentialGroup()
                        .addComponent(labelName11)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(LabelSpecs11)
                        .addGap(54, 54, 54)
                        .addComponent(LabelPrice22))
                    .addGroup(jPanel15Layout.createSequentialGroup()
                        .addComponent(LabelType22)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(LabelType23)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(LabelType30)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(LabelType31)
                        .addGap(12, 12, 12)
                        .addComponent(LabelPrice23)))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(jPanel15Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(LabelQuantity11)
                    .addComponent(jSpinner5, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(5, 5, 5)
                .addGroup(jPanel15Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jCheckBox12)
                    .addComponent(LabelPurchase11))
                .addContainerGap())
        );

        jCheckBox12.getAccessibleContext().setAccessibleName("jCheckBox");
        jSpinner5.getAccessibleContext().setAccessibleName("jSpinner");
        jSpinner5.getAccessibleContext().setAccessibleDescription("");

        jPanel16.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(230, 230, 230), 2));

        txtImageLaptop13.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        txtImageLaptop13.setIcon(new javax.swing.ImageIcon(getClass().getResource("/com/honey/icon/items/Lenovo_Ideapad_Gaming_3_AMD_Ryzen_7_5800H_15.6__FHD_IPS_15.6_inch_NVIDIA_GeForce_GTX_1650_4GB_GDDR6_16GB_ram_512GB_SSD-removebg-preview.png"))); // NOI18N

        labelName12.setText("Name");

        LabelPrice24.setText("Price");

        LabelQuantity12.setText("Quantity");

        LabelPurchase12.setText("Purchase");

        LabelType24.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        LabelType24.setText("LENOVO IDEALPAD 3");

        LabelSpecs12.setText("Specs");

        LabelType25.setText("AMD Ryzen 7 5800h");

        LabelPrice25.setText("Php 47,000.00");

        jCheckBox13.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jCheckBox13ActionPerformed(evt);
            }
        });

        jSpinner4.setModel(new javax.swing.SpinnerNumberModel(0, 0, 50, 1));

        LabelType32.setText("NVIDIA GTX 1650, 16GB RAM");

        LabelType33.setText("4GB GDDR6, 512GB SSD");

        javax.swing.GroupLayout jPanel16Layout = new javax.swing.GroupLayout(jPanel16);
        jPanel16.setLayout(jPanel16Layout);
        jPanel16Layout.setHorizontalGroup(
            jPanel16Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel16Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel16Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel16Layout.createSequentialGroup()
                        .addGroup(jPanel16Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(LabelSpecs12)
                            .addComponent(labelName12))
                        .addGap(18, 18, 18)
                        .addGroup(jPanel16Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(LabelType25)
                            .addComponent(LabelType33)
                            .addComponent(LabelType24, javax.swing.GroupLayout.PREFERRED_SIZE, 128, javax.swing.GroupLayout.PREFERRED_SIZE)))
                    .addGroup(jPanel16Layout.createSequentialGroup()
                        .addGroup(jPanel16Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(LabelPurchase12)
                            .addComponent(LabelPrice24)
                            .addComponent(LabelQuantity12))
                        .addGap(1, 1, 1)
                        .addGroup(jPanel16Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jSpinner4, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jCheckBox13)
                            .addComponent(LabelPrice25))))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
            .addGroup(jPanel16Layout.createSequentialGroup()
                .addComponent(txtImageLaptop13, javax.swing.GroupLayout.PREFERRED_SIZE, 220, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 4, Short.MAX_VALUE))
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel16Layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(LabelType32)
                .addContainerGap())
        );
        jPanel16Layout.setVerticalGroup(
            jPanel16Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel16Layout.createSequentialGroup()
                .addComponent(txtImageLaptop13, javax.swing.GroupLayout.PREFERRED_SIZE, 137, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel16Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(labelName12)
                    .addComponent(LabelType24))
                .addGap(5, 5, 5)
                .addGroup(jPanel16Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(LabelSpecs12)
                    .addComponent(LabelType25))
                .addGap(5, 5, 5)
                .addComponent(LabelType32)
                .addGap(5, 5, 5)
                .addComponent(LabelType33)
                .addGap(5, 5, 5)
                .addGroup(jPanel16Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(LabelPrice24)
                    .addComponent(LabelPrice25, javax.swing.GroupLayout.Alignment.TRAILING))
                .addGap(5, 5, 5)
                .addGroup(jPanel16Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(LabelQuantity12)
                    .addComponent(jSpinner4, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(5, 5, 5)
                .addGroup(jPanel16Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(LabelPurchase12)
                    .addComponent(jCheckBox13))
                .addContainerGap())
        );

        jCheckBox13.getAccessibleContext().setAccessibleName("jCheckBox");
        jSpinner4.getAccessibleContext().setAccessibleName("jSpinner");
        jSpinner4.getAccessibleContext().setAccessibleDescription("");

        jPanel18.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(230, 230, 230), 2));

        txtImageLaptop14.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        txtImageLaptop14.setIcon(new javax.swing.ImageIcon(getClass().getResource("/com/honey/icon/items/Acer_Nitro_5_Gaming_Laptop__9th_Gen_Intel_Core_i5-9300H__NVIDIA_GeForce_GTX_1650__15.6_Full_HD_IPS_Display__8GB_DDR4__256GB_NVMe_SSD-removebg-preview.png"))); // NOI18N

        labelName13.setText("Name");

        LabelPrice26.setText("Price");

        LabelQuantity13.setText("Quantity");

        LabelPurchase13.setText("Purchase");

        LabelType26.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        LabelType26.setText("ACER NITRO 5");

        LabelSpecs13.setText("Specs");

        LabelType27.setText("i5-9300H NVIDIA GTX 1650");

        LabelPrice27.setText("Php 45,000.00");

        jCheckBox14.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jCheckBox14ActionPerformed(evt);
            }
        });

        jSpinner7.setModel(new javax.swing.SpinnerNumberModel(0, 0, 50, 1));

        LabelType34.setText("8GB DDR4, 256GB SSD");

        LabelType35.setText("8 GB RAM");

        javax.swing.GroupLayout jPanel18Layout = new javax.swing.GroupLayout(jPanel18);
        jPanel18.setLayout(jPanel18Layout);
        jPanel18Layout.setHorizontalGroup(
            jPanel18Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel18Layout.createSequentialGroup()
                .addGap(0, 0, Short.MAX_VALUE)
                .addComponent(txtImageLaptop14, javax.swing.GroupLayout.PREFERRED_SIZE, 220, javax.swing.GroupLayout.PREFERRED_SIZE))
            .addGroup(jPanel18Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel18Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel18Layout.createSequentialGroup()
                        .addGroup(jPanel18Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanel18Layout.createSequentialGroup()
                                .addComponent(LabelPurchase13)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(jCheckBox14))
                            .addGroup(jPanel18Layout.createSequentialGroup()
                                .addComponent(LabelQuantity13)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                .addComponent(jSpinner7, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                        .addGap(0, 0, Short.MAX_VALUE))
                    .addGroup(jPanel18Layout.createSequentialGroup()
                        .addGroup(jPanel18Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanel18Layout.createSequentialGroup()
                                .addComponent(labelName13)
                                .addGap(18, 18, 18)
                                .addComponent(LabelType26, javax.swing.GroupLayout.PREFERRED_SIZE, 86, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(jPanel18Layout.createSequentialGroup()
                                .addGroup(jPanel18Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(LabelSpecs13)
                                    .addComponent(LabelPrice26))
                                .addGap(18, 18, 18)
                                .addGroup(jPanel18Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(LabelType34)
                                    .addComponent(LabelType27)
                                    .addComponent(LabelType35)
                                    .addComponent(LabelPrice27))))
                        .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))))
        );
        jPanel18Layout.setVerticalGroup(
            jPanel18Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel18Layout.createSequentialGroup()
                .addComponent(txtImageLaptop14, javax.swing.GroupLayout.PREFERRED_SIZE, 130, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel18Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(labelName13)
                    .addComponent(LabelType26))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel18Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(LabelSpecs13)
                    .addComponent(LabelType27))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(LabelType34)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(LabelType35)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel18Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(LabelPrice26)
                    .addComponent(LabelPrice27))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel18Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jSpinner7, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(LabelQuantity13))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel18Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jCheckBox14)
                    .addComponent(LabelPurchase13))
                .addGap(23, 23, 23))
        );

        jPanel19.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(230, 230, 230), 2));

        txtImageLaptop15.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        txtImageLaptop15.setIcon(new javax.swing.ImageIcon(getClass().getResource("/com/honey/icon/items/Asus_ROG_Zephyrus_Duo_15_GX550LXS_Intel_Comet_Lake_i9-10980HK_NVIDIA_GeForce_RTX_2080_Super_Max-Q_8192_MB_15.60_inch-removebg-preview.png"))); // NOI18N

        labelName14.setText("Name");

        LabelPrice28.setText("Price");

        LabelQuantity14.setText("Quantity");

        LabelPurchase14.setText("Purchase");

        LabelType28.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        LabelType28.setText("ROG ZEPHYRUS DUO");

        LabelSpecs14.setText("Specs");

        LabelType29.setText("Intel Comet Lake i9-10980HK");

        LabelPrice29.setText("Php 95,000.00");

        jCheckBox15.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jCheckBox15ActionPerformed(evt);
            }
        });

        jSpinner8.setModel(new javax.swing.SpinnerNumberModel(0, 0, 50, 1));

        LabelType36.setText("NVIDIA RTX 208, 512GB SSD ");

        LabelType37.setText("SuperMaxQ 8192MB, 8GB RAM");

        javax.swing.GroupLayout jPanel19Layout = new javax.swing.GroupLayout(jPanel19);
        jPanel19.setLayout(jPanel19Layout);
        jPanel19Layout.setHorizontalGroup(
            jPanel19Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel19Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel19Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel19Layout.createSequentialGroup()
                        .addGroup(jPanel19Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanel19Layout.createSequentialGroup()
                                .addComponent(LabelPrice28)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                .addComponent(LabelPrice29))
                            .addGroup(jPanel19Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                                .addGroup(jPanel19Layout.createSequentialGroup()
                                    .addComponent(LabelQuantity14)
                                    .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                    .addComponent(jSpinner8, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addGroup(javax.swing.GroupLayout.Alignment.LEADING, jPanel19Layout.createSequentialGroup()
                                    .addComponent(LabelPurchase14)
                                    .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                    .addComponent(jCheckBox15))))
                        .addGap(96, 96, 96))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel19Layout.createSequentialGroup()
                        .addComponent(labelName14)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addGroup(jPanel19Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(LabelType29)
                            .addComponent(LabelType28)
                            .addComponent(LabelType36)
                            .addComponent(LabelType37))
                        .addContainerGap())))
            .addGroup(jPanel19Layout.createSequentialGroup()
                .addGroup(jPanel19Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(txtImageLaptop15, javax.swing.GroupLayout.PREFERRED_SIZE, 220, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(jPanel19Layout.createSequentialGroup()
                        .addContainerGap()
                        .addComponent(LabelSpecs14)))
                .addGap(0, 0, Short.MAX_VALUE))
        );
        jPanel19Layout.setVerticalGroup(
            jPanel19Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel19Layout.createSequentialGroup()
                .addComponent(txtImageLaptop15, javax.swing.GroupLayout.PREFERRED_SIZE, 101, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(jPanel19Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(labelName14)
                    .addComponent(LabelType28))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel19Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(LabelSpecs14)
                    .addComponent(LabelType29))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(LabelType36)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(LabelType37)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGroup(jPanel19Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(LabelPrice28, javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(LabelPrice29, javax.swing.GroupLayout.Alignment.TRAILING))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(jPanel19Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(LabelQuantity14)
                    .addComponent(jSpinner8, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(7, 7, 7)
                .addGroup(jPanel19Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jCheckBox15)
                    .addComponent(LabelPurchase14))
                .addContainerGap())
        );

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(jPanel3, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jPanel15, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addGap(6, 6, 6)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(jPanel5, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jPanel16, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(jPanel13, javax.swing.GroupLayout.DEFAULT_SIZE, 229, Short.MAX_VALUE)
                    .addComponent(jPanel18, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addGap(6, 6, 6)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(jPanel9, javax.swing.GroupLayout.DEFAULT_SIZE, 220, Short.MAX_VALUE)
                    .addComponent(jPanel19, javax.swing.GroupLayout.PREFERRED_SIZE, 220, javax.swing.GroupLayout.PREFERRED_SIZE)))
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGap(0, 0, 0)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                    .addComponent(jPanel13, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.PREFERRED_SIZE, 286, Short.MAX_VALUE)
                    .addComponent(jPanel9, javax.swing.GroupLayout.DEFAULT_SIZE, 286, Short.MAX_VALUE)
                    .addComponent(jPanel5, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jPanel3, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                    .addComponent(jPanel15, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jPanel16, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jPanel18, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.PREFERRED_SIZE, 0, Short.MAX_VALUE)
                    .addComponent(jPanel19, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(64, 64, 64))
        );

        jPanel15.getAccessibleContext().setAccessibleName("JSpinner");

        txtTotal.setEditable(false);
        txtTotal.setFont(new java.awt.Font("Dialog", 1, 14)); // NOI18N
        txtTotal.setHorizontalAlignment(javax.swing.JTextField.CENTER);
        txtTotal.setText("0.00");
        txtTotal.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtTotalActionPerformed(evt);
            }
        });

        txtVat.setEditable(false);
        txtVat.setFont(new java.awt.Font("Dialog", 1, 14)); // NOI18N
        txtVat.setHorizontalAlignment(javax.swing.JTextField.CENTER);
        txtVat.setText("0.00");

        txtDiscount.setEditable(false);
        txtDiscount.setFont(new java.awt.Font("Dialog", 1, 14)); // NOI18N
        txtDiscount.setHorizontalAlignment(javax.swing.JTextField.CENTER);
        txtDiscount.setText("0.00");
        txtDiscount.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtDiscountActionPerformed(evt);
            }
        });

        jLabel4.setFont(new java.awt.Font("Dialog", 1, 14)); // NOI18N
        jLabel4.setText("Discount (PHP)");

        jLabel2.setFont(new java.awt.Font("Dialog", 1, 14)); // NOI18N
        jLabel2.setText("Sub Total (PHP)");

        jLabel3.setFont(new java.awt.Font("Dialog", 1, 14)); // NOI18N
        jLabel3.setText("Total (PHP)");

        jTextArea2.setEditable(false);
        jTextArea2.setColumns(20);
        jTextArea2.setRows(5);
        jScrollPane2.setViewportView(jTextArea2);

        txtSubTotal.setEditable(false);
        txtSubTotal.setFont(new java.awt.Font("Dialog", 1, 14)); // NOI18N
        txtSubTotal.setHorizontalAlignment(javax.swing.JTextField.CENTER);
        txtSubTotal.setText("0.00");
        txtSubTotal.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtSubTotalActionPerformed(evt);
            }
        });

        jLabel1.setFont(new java.awt.Font("Dialog", 1, 14)); // NOI18N
        jLabel1.setText("VAT (PHP)");

        javax.swing.GroupLayout jPanel17Layout = new javax.swing.GroupLayout(jPanel17);
        jPanel17.setLayout(jPanel17Layout);
        jPanel17Layout.setHorizontalGroup(
            jPanel17Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel17Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel17Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel3)
                    .addComponent(jLabel4)
                    .addComponent(jLabel2)
                    .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 82, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel17Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                    .addComponent(txtDiscount, javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(txtTotal, javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(txtSubTotal, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, 174, Short.MAX_VALUE)
                    .addComponent(txtVat))
                .addContainerGap(38, Short.MAX_VALUE))
            .addComponent(jScrollPane2)
        );
        jPanel17Layout.setVerticalGroup(
            jPanel17Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel17Layout.createSequentialGroup()
                .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 560, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel17Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel1)
                    .addComponent(txtVat, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(jPanel17Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel2)
                    .addComponent(txtSubTotal, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(jPanel17Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel4)
                    .addComponent(txtDiscount, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(jPanel17Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(txtTotal, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel3))
                .addContainerGap(98, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(jPanel2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jPanel17, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel17, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
            .addComponent(jPanel2, javax.swing.GroupLayout.PREFERRED_SIZE, 839, javax.swing.GroupLayout.PREFERRED_SIZE)
        );
    }// </editor-fold>//GEN-END:initComponents

    private void cmdTotalActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cmdTotalActionPerformed
        if(Total == 0.0) {
            JOptionPane.showMessageDialog(null, "You haven't selected any item!");
        } else if(txtAmount.getText().isBlank()){
            JOptionPane.showMessageDialog(null, "You haven't input any amount!");
        } else {
            amount = Double.parseDouble(txtAmount.getText());
            double TotalPrice = (Total + Vat) - discount;
            if(amount < TotalPrice) {
            JOptionPane.showMessageDialog(null, "Amount is insufficient");
        } else {
            jTextArea2.setText(jTextArea2.getText() + "\n****************************************************************\n" + "VAT: \t\t\t" 
                    + (formatter.format(Vat)) + "\n" + "Sub Total: \t\t\t" + (formatter.format(Total)) + " \n" + "Discounts: \t\t\t" + (formatter.format(discount)) + "\n" + "Total: \t\t\t" + (formatter.format(((Total + Vat) - discount))) + "\n" + "Amount: \t\t\t" + (formatter.format(amount)) + "\n" + "Change: \t\t\t" + (formatter.format((amount - ((Total + Vat) - discount)))) + "\n\n"
                    + "****************************************************************\n" + "2 YEARS WARRANTY \n Additional Information: NyanTech line support: 02-798-5700 \n\n" + "*************************THANK YOU**************************\n");
            cmdTotal.setEnabled(false);
             try {
                Class.forName("com.mysql.cj.jdbc.Driver"); 
                sqlConn = DriverManager.getConnection(dataConn, username, password);
                pst = sqlConn.prepareStatement("insert into techorder(Cashier, Customer, Number, Customer_Type, Transaction_Type, Receipt)values" 
                        + "(?, ?, ?, ?, ?, ?)");
                String record_exists = ("SELECT Customer from techorder WHERE Customer = ?"); 
                pst1 =sqlConn.prepareStatement(record_exists);
                String names = PanelLogin.txtUser.getText();

                pst.setString(1, PanelLogin.names);
                pst.setString(2, txtCustomer.getText());
                pst.setString(3, txtNum.getText());
                pst.setString(4, (String) cmboCustType.getSelectedItem());
                pst.setString(5, (String) cmboTransType.getSelectedItem());
                pst.setString(6, jTextArea2.getText());

                pst.executeUpdate();
                updateDB();
                JOptionPane.showMessageDialog(this,"Order Added!"); 
                
//                pst1.setString(1, PanelLogin.names);
//                rs = pst1.executeQuery();
//                boolean recordAdded = false;
//
//                while(!rs.next()) {
//                    pst.executeUpdate();
//                    recordAdded = true;
//                    updateDB();
//                    JOptionPane.showMessageDialog(this,"Order Added!"); 
//                }
//
//                if (recordAdded) {
//                    JOptionPane.showMessageDialog(this,"Order Added!");        
//                }
//                else {
//                    JOptionPane.showMessageDialog(null, "Order already exists");
//                }   
            }
            catch (ClassNotFoundException ex) {
                java.util.logging.Logger.getLogger(Form4.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
            } 
            catch (SQLException ex) {
                java.util.logging.Logger.getLogger(Form4.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
            }
        }
        }    
//            cmdTotal.addActionListener((ActionListener) evt);
    }//GEN-LAST:event_cmdTotalActionPerformed

    
    public void addEventAdd(ActionListener event) {
        cmdTotal.addActionListener(event);
    }
    
    
    private void cmdReceiptActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cmdReceiptActionPerformed
        if(Total != 0) {
            if(!cmdTotal.isEnabled()) {
                try {
                    jTextArea2.print();
                } catch (PrinterException ex) {
                    Logger.getLogger(Form4.class.getName()).log(Level.SEVERE, null, ex);
                }
            }
        } else {
            JOptionPane.showMessageDialog(null, "You should calculate the Total Price first");
        }
    }//GEN-LAST:event_cmdReceiptActionPerformed

    private boolean qtyIsZero(int qty) {
        if(qty == 0) {
            JOptionPane.showMessageDialog(null, "Please increase the item quantity");
            return false;
        }
        return true;
    }
        
    private void clearFields() {
            Total = 0.00;
            x = 0;
            Vat = 0.00;
            discount = 0.00;
            txtAmount.setText("");
            cmdTotal.setEnabled(true);
            txtCustomer.requestFocus();
            txtCustomer.setText(""); 
            txtNum.setText(""); 
            jSpinner1.setValue(0);
            jSpinner2.setValue(0);
            jSpinner3.setValue(0);
            jSpinner4.setValue(0);
            jSpinner5.setValue(0);
            jSpinner6.setValue(0);
            jSpinner7.setValue(0);
            jSpinner8.setValue(0);
            txtVat.setText("0.00");
            txtDiscount.setText("0.00");
            txtSubTotal.setText("0.00");
            txtTotal.setText("0.00");
            jTextArea2.setText("");
            jCheckBox1.setSelected(false);
            jCheckBox2.setSelected(false);
            jCheckBox10.setSelected(false);
            jCheckBox6.setSelected(false);
            jCheckBox12.setSelected(false);
            jCheckBox13.setSelected(false);
            jCheckBox14.setSelected(false);
            jCheckBox15.setSelected(false);
        
    }
    
    public void nyanTech() {
        int purchaseId = 15020 + (int) (Math.random() * 80800);
        jTextArea2.setText("*************************NYAN TECH**************************\n" + " Time: " + txtTime.getText() + "                Date: " + txtDate.getText()
                + "\n" + "****************************************************************\n" + "Customer Name: "+ txtCustomer.getText() + "\n" + "Customer's Number: " + txtNum.getText() + "\n" + "Purchase ID: " + purchaseId + "\n"+ "Item Name \t\t" + "Quantity \t" +"Price (Php) \n");
    }
    
    private void cmdResetActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cmdResetActionPerformed
        clearFields();
        updateDB();
    }//GEN-LAST:event_cmdResetActionPerformed

    private void txtDiscountActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtDiscountActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtDiscountActionPerformed

    private void txtTotalActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtTotalActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtTotalActionPerformed

    private void jCheckBox1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jCheckBox1ActionPerformed
        int qty = Integer.parseInt(jSpinner1.getValue().toString());
        Q1 = Integer.parseInt(jSpinner1.getValue().toString());
        if(qtyIsZero(qty) && jCheckBox1.isSelected()) {
            x++;
            if(x == 1){
                nyanTech();
            }
            double price = qty * 50000.00;
            Total += price;
            getVat(Total);
            discounts(Total);
            jTextArea2.setText(jTextArea2.getText() + x + ". " + LabelType.getText() + "\t" + qty + "\t" + (formatter.format(price)) + "\n");
            duDate();
            
        } else {
            jCheckBox1.setSelected(false);
        }
    }//GEN-LAST:event_jCheckBox1ActionPerformed

    private void jCheckBox2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jCheckBox2ActionPerformed
        int qty = Integer.parseInt(jSpinner2.getValue().toString());
        Q2 = Integer.parseInt(jSpinner2.getValue().toString());
        if(qtyIsZero(qty) && jCheckBox2.isSelected()) {
            x++;
            if(x == 1){
                nyanTech();
            }
            double price = qty * 38000.00;
            Total += price;
            getVat(Total);
            discounts(Total);
            jTextArea2.setText(jTextArea2.getText() + x + ". " + LabelType2.getText() + "\t\t" + qty + "\t" + (formatter.format(price)) + "\n");
            duDate();
            
        } else {
            jCheckBox2.setSelected(false);
        }
    }//GEN-LAST:event_jCheckBox2ActionPerformed

    private void jCheckBox10ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jCheckBox10ActionPerformed
        int qty = Integer.parseInt(jSpinner6.getValue().toString());
        Q3 = Integer.parseInt(jSpinner6.getValue().toString());
        if(qtyIsZero(qty) && jCheckBox10.isSelected()) {
            x++;
            if(x == 1){
                nyanTech();
            }
            double price = qty * 52000.00;
            Total += price;
            getVat(Total);
            discounts(Total);
            jTextArea2.setText(jTextArea2.getText() + x + ". " + LabelType18.getText() + "\t" + qty + "\t" + (formatter.format(price)) + "\n");
            duDate();
            
        } else {
            jCheckBox10.setSelected(false);
        }
    }//GEN-LAST:event_jCheckBox10ActionPerformed

    private void jCheckBox6ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jCheckBox6ActionPerformed
        int qty = Integer.parseInt(jSpinner3.getValue().toString());
        Q4 = Integer.parseInt(jSpinner3.getValue().toString());
        if(qtyIsZero(qty) && jCheckBox6.isSelected()) {
            x++;
            if(x == 1){
                nyanTech();
            }
            double price = qty * 48000.00;
            Total += price;
            getVat(Total);
            discounts(Total);
            jTextArea2.setText(jTextArea2.getText() + x + ". " + LabelType10.getText() + "\t" + qty + "\t" + (formatter.format(price)) + "\n");
            duDate();
            
        } else {
            jCheckBox6.setSelected(false);
        }
    }//GEN-LAST:event_jCheckBox6ActionPerformed

    private void jCheckBox12ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jCheckBox12ActionPerformed
        int qty = Integer.parseInt(jSpinner5.getValue().toString());
        Q5 = Integer.parseInt(jSpinner5.getValue().toString());
        if(qtyIsZero(qty) && jCheckBox12.isSelected()) {
            x++;
            if(x == 1){
                nyanTech();
            }
            double price = qty * 52000.00;
            Total += price;
            getVat(Total);
            discounts(Total);
            jTextArea2.setText(jTextArea2.getText() + x + ". " + LabelType22.getText() + "\t" + qty + "\t" + (formatter.format(price)) + "\n");
            duDate();
            
        } else {
            jCheckBox12.setSelected(false);
        }
    }//GEN-LAST:event_jCheckBox12ActionPerformed

    private void jCheckBox13ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jCheckBox13ActionPerformed
        int qty = Integer.parseInt(jSpinner4.getValue().toString());
        Q6 = Integer.parseInt(jSpinner4.getValue().toString());
        if(qtyIsZero(qty) && jCheckBox13.isSelected()) {
            x++;
            if(x == 1){
                nyanTech();
            }
            double price = qty * 47000.00;
            Total += price;
            getVat(Total);
            discounts(Total);
            jTextArea2.setText(jTextArea2.getText() + x + ". " + LabelType24.getText() + "\t" + qty + "\t" + (formatter.format(price)) + "\n");
            duDate();
            
        } else {
            jCheckBox13.setSelected(false);
        }
    }//GEN-LAST:event_jCheckBox13ActionPerformed

    private void jCheckBox14ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jCheckBox14ActionPerformed
        int qty = Integer.parseInt(jSpinner7.getValue().toString());
        Q7 = Integer.parseInt(jSpinner7.getValue().toString());
        if(qtyIsZero(qty) && jCheckBox14.isSelected()) {
            x++;
            if(x == 1){
                nyanTech();
            }
            double price = qty * 45000.00;
            Total += price;
            getVat(Total);
            discounts(Total);
            jTextArea2.setText(jTextArea2.getText() + x + ". " + LabelType26.getText() + "\t" + qty + "\t" + (formatter.format(price)) + "\n");
            duDate();
            
        } else {
            jCheckBox14.setSelected(false);
        }
    }//GEN-LAST:event_jCheckBox14ActionPerformed

    private void jCheckBox15ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jCheckBox15ActionPerformed
        int qty = Integer.parseInt(jSpinner8.getValue().toString());
        Q8 = Integer.parseInt(jSpinner8.getValue().toString());
        if(qtyIsZero(qty) && jCheckBox15.isSelected()) {
            x++;
            if(x == 1){
                nyanTech();
            }
            double price = qty * 95000.00;
            Total += price;
            getVat(Total);
            discounts(Total);
            jTextArea2.setText(jTextArea2.getText() + x + ". " + LabelType28.getText() + "\t" + qty + "\t" + (formatter.format(price)) + "\n");
            duDate();
            
        } else {
            jCheckBox15.setSelected(false);
        }
    }//GEN-LAST:event_jCheckBox15ActionPerformed

    private void txtSubTotalActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtSubTotalActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtSubTotalActionPerformed

    private void txtNumKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txtNumKeyPressed
        try {
            int i = Integer.parseInt(txtNum.getText());
            txtinvalid.setText("");
        }
        catch (NumberFormatException e1) {
            txtinvalid.setText("Invalid Number");
        }
        
       String pn = txtNum.getText();
       int l = pn.length();
       char c = evt.getKeyChar();
       
       if(Character.isDigit(c)) {
           if(l<12) {
               txtNum.setEditable(true);
           } else {
               txtNum.setEditable(false);
           }
       } else {
           if(Character.isISOControl(c)) {
               txtNum.setEditable(true);
           } else {
               txtNum.setEditable(false);
           }
       }
    }//GEN-LAST:event_txtNumKeyPressed

    private void txtAmountKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txtAmountKeyPressed
       String pn = txtAmount.getText();
       int l = pn.length();
       char c = evt.getKeyChar();
       
       if(Character.isDigit(c)) {
           if(l<10) {
               txtAmount.setEditable(true);
           } else {
               txtAmount.setEditable(false);
           }
       } else {
           if(Character.isISOControl(c)) {
               txtAmount.setEditable(true);
           } else {
               txtAmount.setEditable(false);
           }
       }
    }//GEN-LAST:event_txtAmountKeyPressed

    private void txtImageLaptop1MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_txtImageLaptop1MouseClicked
        TA = jTextArea2.getText();
        MainAdmin AH = new MainAdmin();       
        Quantity Q = new Quantity();
        item = LabelType.getText();
        Pric = LabelPrice1.getText();
        Q.setVisible(true);
//        Form4.this.setVisible(false);
//        AH.setVisible(false);
      
    }//GEN-LAST:event_txtImageLaptop1MouseClicked

    private void txtImageLaptop2MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_txtImageLaptop2MouseClicked
        TA = jTextArea2.getText();
        MainAdmin AH = new MainAdmin();       
        Quantity Q = new Quantity();
        item = LabelType2.getText();
        Pric = LabelPrice3.getText();
        Q.setVisible(true);
    }//GEN-LAST:event_txtImageLaptop2MouseClicked

    private void txtCustomerKeyReleased(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txtCustomerKeyReleased
       String n = txtCustomer.getText();
       int l1 = n.length();
       char c1 = evt.getKeyChar();
       
       if(Character.isLetter(c1)) {
           if(l1<16) {
               txtCustomer.setEditable(true);
           } else {
               txtCustomer.setEditable(false);
           }
       } else {
           if(Character.isWhitespace(c1) || Character.isISOControl(c1) || evt.getExtendedKeyCode()==KeyEvent.VK_2 || evt.getExtendedKeyCode()==KeyEvent.VK_SHIFT)
           {
               txtCustomer.setEditable(true);
           } else {
               txtCustomer.setEditable(false);
           }
       }
    }//GEN-LAST:event_txtCustomerKeyReleased

    private void txtAmountKeyReleased(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txtAmountKeyReleased
               String n = txtAmount.getText();
       int l1 = n.length();
       char c1 = evt.getKeyChar();
       
       if(Character.isLetter(c1)) {
           if(l1<11) {
               txtAmount.setEditable(true);
           } else {
               txtAmount.setEditable(false);
           }
       } else {
           if(Character.isWhitespace(c1) || Character.isISOControl(c1) || evt.getExtendedKeyCode()==KeyEvent.VK_2 || evt.getExtendedKeyCode()==KeyEvent.VK_SHIFT)
           {
               txtAmount.setEditable(true);
           } else {
               txtAmount.setEditable(false);
           }
       }
    }//GEN-LAST:event_txtAmountKeyReleased

    private void txtNumKeyReleased(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txtNumKeyReleased
       String n = txtNum.getText();
       int l1 = n.length();
       char c1 = evt.getKeyChar();
       
       if(Character.isLetter(c1)) {
           if(l1<12) {
               txtNum.setEditable(true);
           } else {
               txtNum.setEditable(false);
           }
       } else {
           if(Character.isWhitespace(c1) || Character.isISOControl(c1) || evt.getExtendedKeyCode()==KeyEvent.VK_2 || evt.getExtendedKeyCode()==KeyEvent.VK_SHIFT) {
               txtNum.setEditable(true);
           } else {
               txtNum.setEditable(false);
           }
       }
    }//GEN-LAST:event_txtNumKeyReleased

    private void txtCustomerKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txtCustomerKeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtCustomerKeyPressed

    private void txtNumActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtNumActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtNumActionPerformed

    public String getEmail() {
        return txtCustomer.getText().trim();
    }
    
    public String getNumber() {
        return txtNum.getText().trim();
    }
    
    public int percentage(int base, int percent) {
        return (int) ((float) (base * percent) / 100);
    }
    
    public void discounts(double t) {
        if(cmboCustType.getSelectedItem().toString().equals("PWD") || cmboCustType.getSelectedItem().toString().equals("Senior")) {
            discount = percentage((int)Total, 20);
        } else if(cmboCustType.getSelectedItem().toString().equals("Regular")){
            discount = 0.00;
        }
    }
    
    public void getVat(double t) {
        if(cmboCustType.getSelectedItem().toString().equals("Senior") || cmboCustType.getSelectedItem().toString().equals("PWD")) {
            Vat = 0.00;
        } else if(cmboCustType.getSelectedItem().toString().equals("Regular")){
            Vat = percentage((int)Total, 12);
        }
    }
    
    public void setTime() {
        new Thread(new Runnable() {
            @Override
            public void run() {
                while(true) {
                    try {
                        Thread.sleep(1000);
                    } catch (InterruptedException ex) {
                        Logger.getLogger(Form4.class.getName()).log(Level.SEVERE, null, ex);
                    }
                    Date date = new Date();
                    SimpleDateFormat tf = new SimpleDateFormat("h:mm:ss aa");
                    SimpleDateFormat df = new SimpleDateFormat("EEEE, dd-MM-yyyy");
                    String time = tf.format(date);
                    txtTime.setText(time.split(" ")[0] + " " + time.split(" ")[1]);
                    txtDate.setText(df.format(date));
                    
                    Timees = txtTime.getText();
                    Day = txtDate.getText();
                }
            }
        }).start(); 
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLabel LabelPrice;
    private javax.swing.JLabel LabelPrice1;
    private javax.swing.JLabel LabelPrice10;
    private javax.swing.JLabel LabelPrice11;
    private javax.swing.JLabel LabelPrice18;
    private javax.swing.JLabel LabelPrice19;
    private javax.swing.JLabel LabelPrice2;
    private javax.swing.JLabel LabelPrice22;
    private javax.swing.JLabel LabelPrice23;
    private javax.swing.JLabel LabelPrice24;
    private javax.swing.JLabel LabelPrice25;
    private javax.swing.JLabel LabelPrice26;
    private javax.swing.JLabel LabelPrice27;
    private javax.swing.JLabel LabelPrice28;
    private javax.swing.JLabel LabelPrice29;
    private javax.swing.JLabel LabelPrice3;
    private javax.swing.JLabel LabelPurchase;
    private javax.swing.JLabel LabelPurchase1;
    private javax.swing.JLabel LabelPurchase11;
    private javax.swing.JLabel LabelPurchase12;
    private javax.swing.JLabel LabelPurchase13;
    private javax.swing.JLabel LabelPurchase14;
    private javax.swing.JLabel LabelPurchase5;
    private javax.swing.JLabel LabelPurchase9;
    private javax.swing.JLabel LabelQuantity;
    private javax.swing.JLabel LabelQuantity1;
    private javax.swing.JLabel LabelQuantity11;
    private javax.swing.JLabel LabelQuantity12;
    private javax.swing.JLabel LabelQuantity13;
    private javax.swing.JLabel LabelQuantity14;
    private javax.swing.JLabel LabelQuantity5;
    private javax.swing.JLabel LabelQuantity9;
    private javax.swing.JLabel LabelSpecs;
    private javax.swing.JLabel LabelSpecs1;
    private javax.swing.JLabel LabelSpecs11;
    private javax.swing.JLabel LabelSpecs12;
    private javax.swing.JLabel LabelSpecs13;
    private javax.swing.JLabel LabelSpecs14;
    private javax.swing.JLabel LabelSpecs5;
    private javax.swing.JLabel LabelSpecs9;
    private javax.swing.JLabel LabelType;
    private javax.swing.JLabel LabelType1;
    private javax.swing.JLabel LabelType10;
    private javax.swing.JLabel LabelType11;
    private javax.swing.JLabel LabelType12;
    private javax.swing.JLabel LabelType13;
    private javax.swing.JLabel LabelType18;
    private javax.swing.JLabel LabelType19;
    private javax.swing.JLabel LabelType2;
    private javax.swing.JLabel LabelType20;
    private javax.swing.JLabel LabelType21;
    private javax.swing.JLabel LabelType22;
    private javax.swing.JLabel LabelType23;
    private javax.swing.JLabel LabelType24;
    private javax.swing.JLabel LabelType25;
    private javax.swing.JLabel LabelType26;
    private javax.swing.JLabel LabelType27;
    private javax.swing.JLabel LabelType28;
    private javax.swing.JLabel LabelType29;
    private javax.swing.JLabel LabelType3;
    private javax.swing.JLabel LabelType30;
    private javax.swing.JLabel LabelType31;
    private javax.swing.JLabel LabelType32;
    private javax.swing.JLabel LabelType33;
    private javax.swing.JLabel LabelType34;
    private javax.swing.JLabel LabelType35;
    private javax.swing.JLabel LabelType36;
    private javax.swing.JLabel LabelType37;
    private javax.swing.JLabel LabelType4;
    private javax.swing.JLabel LabelType5;
    private javax.swing.JLabel LabelType6;
    private com.honey.combo_suggestion.ComboBoxSuggestion cmboCustType;
    private com.honey.combo_suggestion.ComboBoxSuggestion cmboTransType;
    private com.raven.swing.Button cmdReceipt;
    private com.raven.swing.Button cmdReset;
    private com.raven.swing.Button cmdTotal;
    private com.honey.combo_suggestion.ComboSuggestionUI comboSuggestionUI1;
    private javax.swing.JCheckBox jCheckBox1;
    private javax.swing.JCheckBox jCheckBox10;
    private javax.swing.JCheckBox jCheckBox12;
    private javax.swing.JCheckBox jCheckBox13;
    private javax.swing.JCheckBox jCheckBox14;
    private javax.swing.JCheckBox jCheckBox15;
    private javax.swing.JCheckBox jCheckBox2;
    private javax.swing.JCheckBox jCheckBox6;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel13;
    private javax.swing.JPanel jPanel15;
    private javax.swing.JPanel jPanel16;
    private javax.swing.JPanel jPanel17;
    private javax.swing.JPanel jPanel18;
    private javax.swing.JPanel jPanel19;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JPanel jPanel5;
    private javax.swing.JPanel jPanel9;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JSpinner jSpinner1;
    private javax.swing.JSpinner jSpinner2;
    private javax.swing.JSpinner jSpinner3;
    private javax.swing.JSpinner jSpinner4;
    private javax.swing.JSpinner jSpinner5;
    private javax.swing.JSpinner jSpinner6;
    private javax.swing.JSpinner jSpinner7;
    private javax.swing.JSpinner jSpinner8;
    public static javax.swing.JTextArea jTextArea2;
    private javax.swing.JLabel labelName;
    private javax.swing.JLabel labelName1;
    private javax.swing.JLabel labelName11;
    private javax.swing.JLabel labelName12;
    private javax.swing.JLabel labelName13;
    private javax.swing.JLabel labelName14;
    private javax.swing.JLabel labelName5;
    private javax.swing.JLabel labelName9;
    private com.raven.swing.TextField1 txtAmount;
    private com.raven.swing.TextField1 txtCustomer;
    public static javax.swing.JLabel txtDate;
    private javax.swing.JTextField txtDiscount;
    private javax.swing.JLabel txtImageLaptop1;
    private javax.swing.JLabel txtImageLaptop10;
    private javax.swing.JLabel txtImageLaptop12;
    private javax.swing.JLabel txtImageLaptop13;
    private javax.swing.JLabel txtImageLaptop14;
    private javax.swing.JLabel txtImageLaptop15;
    private javax.swing.JLabel txtImageLaptop2;
    private javax.swing.JLabel txtImageLaptop6;
    private com.raven.swing.TextField1 txtNum;
    private javax.swing.JTextField txtSubTotal;
    public static javax.swing.JLabel txtTime;
    private javax.swing.JTextField txtTotal;
    private javax.swing.JTextField txtVat;
    private javax.swing.JLabel txtinvalid;
    // End of variables declaration//GEN-END:variables
}
