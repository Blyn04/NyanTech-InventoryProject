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
import net.proteanit.sql.DbUtils;

public class Form8 extends javax.swing.JPanel {
    
    private static final String username="root";
    private static final String password="Cats1224!";
    private static final String dataConn="jdbc:mysql://localhost:3306/techorder";
    private static final String dataConn1="jdbc:mysql://localhost:3306/techinventory";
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
    
    public Form8() {
        initComponents();
        setOpaque(false);
        initData();
    }
    
    private void initData() {
        updateDB();
        updateDBIventory();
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
    
        public void updateDBIventory() {
        int q, i;
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            sqlConn = DriverManager.getConnection(dataConn1, username, password);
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
        jScrollPane1 = new javax.swing.JScrollPane();
        tableOrder = new com.honey.swing.table.Table();
        jScrollPane3 = new javax.swing.JScrollPane();
        tableInven = new com.honey.swing.table.Table();
        jTextField1 = new javax.swing.JTextField();
        jLabel5 = new javax.swing.JLabel();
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
                        .addComponent(txtinvalid, javax.swing.GroupLayout.PREFERRED_SIZE, 225, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(0, 0, Short.MAX_VALUE))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(txtCustomer, javax.swing.GroupLayout.DEFAULT_SIZE, 240, Short.MAX_VALUE)
                            .addComponent(txtNum, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addComponent(cmboTransType, javax.swing.GroupLayout.PREFERRED_SIZE, 123, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(29, 29, 29)
                                .addComponent(cmboCustType, javax.swing.GroupLayout.PREFERRED_SIZE, 123, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addComponent(txtAmount, javax.swing.GroupLayout.PREFERRED_SIZE, 139, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(31, 31, 31)
                                .addComponent(cmdReceipt, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(18, 18, 18)
                                .addComponent(cmdReset, javax.swing.GroupLayout.PREFERRED_SIZE, 82, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(16, 16, 16)
                                .addComponent(cmdTotal, javax.swing.GroupLayout.PREFERRED_SIZE, 82, javax.swing.GroupLayout.PREFERRED_SIZE)))))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(txtTime, javax.swing.GroupLayout.DEFAULT_SIZE, 238, Short.MAX_VALUE)
                    .addComponent(txtDate, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addContainerGap())
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addContainerGap(26, Short.MAX_VALUE)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(5, 5, 5)
                        .addComponent(txtCustomer, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(txtNum, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(cmdTotal, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(cmdReset, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(cmdReceipt, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(txtAmount, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                    .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(cmboCustType, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(cmboTransType, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addComponent(txtTime, javax.swing.GroupLayout.PREFERRED_SIZE, 58, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(txtDate, javax.swing.GroupLayout.PREFERRED_SIZE, 58, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addGap(7, 7, 7)
                .addComponent(txtinvalid, javax.swing.GroupLayout.PREFERRED_SIZE, 19, javax.swing.GroupLayout.PREFERRED_SIZE))
        );

        tableOrder.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Item", "Description", "Price", "Quantity"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        tableOrder.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tableOrderMouseClicked(evt);
            }
        });
        jScrollPane1.setViewportView(tableOrder);

        tableInven.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "ID", "Item", "Description", "Price", "ItemType", "Quantity"
            }
        ));
        tableInven.setAutoResizeMode(javax.swing.JTable.AUTO_RESIZE_ALL_COLUMNS);
        tableInven.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tableInvenMouseClicked(evt);
            }
        });
        jScrollPane3.setViewportView(tableInven);

        jTextField1.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyReleased(java.awt.event.KeyEvent evt) {
                jTextField1KeyReleased(evt);
            }
        });

        jLabel5.setFont(new java.awt.Font("Dialog", 1, 18)); // NOI18N
        jLabel5.setForeground(new java.awt.Color(16, 153, 214));
        jLabel5.setIcon(new javax.swing.ImageIcon(getClass().getResource("/com/blyn/icon/search.png"))); // NOI18N
        jLabel5.setText("SEARCH");

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, Short.MAX_VALUE))
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGap(10, 10, 10)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jScrollPane1)
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addGroup(jPanel2Layout.createSequentialGroup()
                                .addComponent(jLabel5, javax.swing.GroupLayout.PREFERRED_SIZE, 116, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(2, 2, 2)
                                .addComponent(jTextField1, javax.swing.GroupLayout.PREFERRED_SIZE, 149, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addComponent(jScrollPane3, javax.swing.GroupLayout.PREFERRED_SIZE, 954, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(0, 0, Short.MAX_VALUE)))
                .addContainerGap())
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(jTextField1, javax.swing.GroupLayout.PREFERRED_SIZE, 44, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel5, javax.swing.GroupLayout.PREFERRED_SIZE, 44, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jScrollPane3, javax.swing.GroupLayout.PREFERRED_SIZE, 0, Short.MAX_VALUE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 268, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap())
        );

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
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
            .addGroup(jPanel17Layout.createSequentialGroup()
                .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 323, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, Short.MAX_VALUE))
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
                .addContainerGap(45, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(jPanel2, javax.swing.GroupLayout.PREFERRED_SIZE, 976, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jPanel17, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(5, 5, 5))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addComponent(jPanel17, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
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
                  
            }
            catch (ClassNotFoundException ex) {
                java.util.logging.Logger.getLogger(Form8.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
            } 
            catch (SQLException ex) {
                java.util.logging.Logger.getLogger(Form8.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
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
                    Logger.getLogger(Form8.class.getName()).log(Level.SEVERE, null, ex);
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
            txtVat.setText("0.00");
            txtDiscount.setText("0.00");
            txtSubTotal.setText("0.00");
            txtTotal.setText("0.00");
            jTextArea2.setText("");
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

    private void tableOrderMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tableOrderMouseClicked
        DefaultTableModel RecordTable = (DefaultTableModel)tableOrder.getModel();
        int SelectedRows = tableOrder.getSelectedRow();

    }//GEN-LAST:event_tableOrderMouseClicked

    private void tableInvenMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tableInvenMouseClicked
        DefaultTableModel RecordTable = (DefaultTableModel)tableInven.getModel();
        int SelectedRows = tableInven.getSelectedRow();
        
        Quantity q = new Quantity();
        q.setVisible(true);
//        JComponent comp = (JComponent) evt.getSource();
//        Window win = SwingUtilities.getWindowAncestor(comp);
//        win.dispose();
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
                        Logger.getLogger(Form8.class.getName()).log(Level.SEVERE, null, ex);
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
    public static com.honey.combo_suggestion.ComboBoxSuggestion cmboCustType;
    public static com.honey.combo_suggestion.ComboBoxSuggestion cmboTransType;
    private com.raven.swing.Button cmdReceipt;
    private com.raven.swing.Button cmdReset;
    private com.raven.swing.Button cmdTotal;
    private com.honey.combo_suggestion.ComboSuggestionUI comboSuggestionUI1;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel17;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JScrollPane jScrollPane3;
    public static javax.swing.JTextArea jTextArea2;
    private javax.swing.JTextField jTextField1;
    public static com.honey.swing.table.Table tableInven;
    public static com.honey.swing.table.Table tableOrder;
    private com.raven.swing.TextField1 txtAmount;
    private com.raven.swing.TextField1 txtCustomer;
    public static javax.swing.JLabel txtDate;
    public static javax.swing.JTextField txtDiscount;
    private com.raven.swing.TextField1 txtNum;
    public static javax.swing.JTextField txtSubTotal;
    public static javax.swing.JLabel txtTime;
    public static javax.swing.JTextField txtTotal;
    public static javax.swing.JTextField txtVat;
    private javax.swing.JLabel txtinvalid;
    // End of variables declaration//GEN-END:variables
}
