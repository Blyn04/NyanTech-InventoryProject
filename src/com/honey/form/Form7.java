package com.honey.form;

import com.honey.form.Form3;
import java.awt.Color;
import com.honey.form.Form2;
import com.raven.component.PanelLogin;
import java.awt.event.ActionListener;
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
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JTextField;
import javax.swing.table.DefaultTableModel;

public class Form7 extends javax.swing.JPanel {
    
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
    
    
    public Form7() {
        initComponents();
        setOpaque(false);
        initData();
        LabelPrice1.setText(Integer.toString(Form4.Q1));
        LabelPrice3.setText(Integer.toString(Form4.Q2));
        LabelPrice19.setText(Integer.toString(Form4.Q3));
        LabelPrice11.setText(Integer.toString(Form4.Q4));
        LabelPrice23.setText(Integer.toString(Form4.Q5));
        LabelPrice25.setText(Integer.toString(Form4.Q6));
        LabelPrice27.setText(Integer.toString(Form4.Q7));
        LabelPrice29.setText(Integer.toString(Form4.Q8));
    }
    
    private void initData() {
        setTime();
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
        LabelType = new javax.swing.JLabel();
        LabelSpecs = new javax.swing.JLabel();
        LabelType1 = new javax.swing.JLabel();
        LabelPrice1 = new javax.swing.JLabel();
        LabelType4 = new javax.swing.JLabel();
        LabelType5 = new javax.swing.JLabel();
        jPanel9 = new javax.swing.JPanel();
        txtImageLaptop6 = new javax.swing.JLabel();
        labelName5 = new javax.swing.JLabel();
        LabelPrice10 = new javax.swing.JLabel();
        LabelType10 = new javax.swing.JLabel();
        LabelSpecs5 = new javax.swing.JLabel();
        LabelType11 = new javax.swing.JLabel();
        LabelPrice11 = new javax.swing.JLabel();
        LabelType12 = new javax.swing.JLabel();
        LabelType13 = new javax.swing.JLabel();
        jPanel5 = new javax.swing.JPanel();
        txtImageLaptop2 = new javax.swing.JLabel();
        labelName1 = new javax.swing.JLabel();
        LabelPrice2 = new javax.swing.JLabel();
        LabelType2 = new javax.swing.JLabel();
        LabelSpecs1 = new javax.swing.JLabel();
        LabelType3 = new javax.swing.JLabel();
        LabelPrice3 = new javax.swing.JLabel();
        LabelType6 = new javax.swing.JLabel();
        jPanel13 = new javax.swing.JPanel();
        txtImageLaptop10 = new javax.swing.JLabel();
        labelName9 = new javax.swing.JLabel();
        LabelPrice18 = new javax.swing.JLabel();
        LabelType18 = new javax.swing.JLabel();
        LabelSpecs9 = new javax.swing.JLabel();
        LabelType19 = new javax.swing.JLabel();
        LabelPrice19 = new javax.swing.JLabel();
        LabelType20 = new javax.swing.JLabel();
        LabelType21 = new javax.swing.JLabel();
        jPanel15 = new javax.swing.JPanel();
        txtImageLaptop12 = new javax.swing.JLabel();
        labelName11 = new javax.swing.JLabel();
        LabelPrice22 = new javax.swing.JLabel();
        LabelType22 = new javax.swing.JLabel();
        LabelSpecs11 = new javax.swing.JLabel();
        LabelType23 = new javax.swing.JLabel();
        LabelPrice23 = new javax.swing.JLabel();
        LabelType30 = new javax.swing.JLabel();
        LabelType31 = new javax.swing.JLabel();
        jPanel16 = new javax.swing.JPanel();
        txtImageLaptop13 = new javax.swing.JLabel();
        labelName12 = new javax.swing.JLabel();
        LabelPrice24 = new javax.swing.JLabel();
        LabelType24 = new javax.swing.JLabel();
        LabelSpecs12 = new javax.swing.JLabel();
        LabelType25 = new javax.swing.JLabel();
        LabelPrice25 = new javax.swing.JLabel();
        LabelType32 = new javax.swing.JLabel();
        LabelType33 = new javax.swing.JLabel();
        jPanel18 = new javax.swing.JPanel();
        txtImageLaptop14 = new javax.swing.JLabel();
        labelName13 = new javax.swing.JLabel();
        LabelPrice26 = new javax.swing.JLabel();
        LabelType26 = new javax.swing.JLabel();
        LabelSpecs13 = new javax.swing.JLabel();
        LabelType27 = new javax.swing.JLabel();
        LabelPrice27 = new javax.swing.JLabel();
        LabelType34 = new javax.swing.JLabel();
        LabelType35 = new javax.swing.JLabel();
        jPanel19 = new javax.swing.JPanel();
        txtImageLaptop15 = new javax.swing.JLabel();
        labelName14 = new javax.swing.JLabel();
        LabelPrice28 = new javax.swing.JLabel();
        LabelType28 = new javax.swing.JLabel();
        LabelSpecs14 = new javax.swing.JLabel();
        LabelType29 = new javax.swing.JLabel();
        LabelPrice29 = new javax.swing.JLabel();
        LabelType36 = new javax.swing.JLabel();
        LabelType37 = new javax.swing.JLabel();

        jPanel2.setBackground(new java.awt.Color(255, 255, 255));
        jPanel2.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(230, 230, 230), 2));

        jPanel3.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(230, 230, 230), 2));
        jPanel3.setPreferredSize(new java.awt.Dimension(289, 287));

        txtImageLaptop1.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        txtImageLaptop1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/com/honey/icon/items/asus_rog_strix_g151-removebg-preview.png"))); // NOI18N
        txtImageLaptop1.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                txtImageLaptop1MouseClicked(evt);
            }
        });

        labelName.setText("Name");

        LabelPrice.setText("Number of Sold Items");

        LabelType.setText("ASUS ROG STRIX G15");

        LabelSpecs.setText("Specs");

        LabelType1.setText("i5 9300h, 32GB RAM");

        LabelPrice1.setText("Php 50,000.00");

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
                    .addGroup(jPanel3Layout.createSequentialGroup()
                        .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(LabelSpecs)
                            .addComponent(labelName))
                        .addGap(18, 18, 18)
                        .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                .addComponent(LabelType1, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 138, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addComponent(LabelType4, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 138, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addComponent(LabelType5, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 138, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addComponent(LabelType))
                        .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                    .addGroup(jPanel3Layout.createSequentialGroup()
                        .addComponent(LabelPrice)
                        .addGap(18, 18, 18)
                        .addComponent(LabelPrice1)
                        .addGap(0, 0, Short.MAX_VALUE))))
        );
        jPanel3Layout.setVerticalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addComponent(txtImageLaptop1, javax.swing.GroupLayout.PREFERRED_SIZE, 110, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(labelName)
                    .addComponent(LabelType, javax.swing.GroupLayout.Alignment.TRAILING))
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel3Layout.createSequentialGroup()
                        .addGap(0, 0, Short.MAX_VALUE)
                        .addComponent(LabelSpecs)
                        .addGap(0, 0, Short.MAX_VALUE))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel3Layout.createSequentialGroup()
                        .addComponent(LabelType1)
                        .addGap(10, 10, 10)
                        .addComponent(LabelType4)
                        .addGap(10, 10, 10)
                        .addComponent(LabelType5)))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(LabelPrice)
                    .addComponent(LabelPrice1))
                .addGap(30, 30, 30))
        );

        jPanel9.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(230, 230, 230), 2));
        jPanel9.setPreferredSize(new java.awt.Dimension(289, 287));

        txtImageLaptop6.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        txtImageLaptop6.setIcon(new javax.swing.ImageIcon(getClass().getResource("/com/honey/icon/items/HP_Pavilion_Gaming_15-Inch_Laptop__Intel_Core_i5-9300H__NVIDIA_GeForce_GTX_1650__12GB_RAM__512GB_SSD__Windows_10__15-dk0042nr__Black_-removebg-preview.png"))); // NOI18N

        labelName5.setText("Name");

        LabelPrice10.setText("Number of Sold Items");

        LabelType10.setText("HP PAVILLION GAMING 15");

        LabelSpecs5.setText("Specs");

        LabelType11.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        LabelType11.setText("i5 9300h, 12GB RAM");

        LabelPrice11.setText("Php 48,000.00");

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
                        .addGroup(jPanel9Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(labelName5)
                            .addComponent(LabelSpecs5))
                        .addGap(33, 33, 33)
                        .addGroup(jPanel9Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(LabelType11)
                            .addComponent(LabelType10)
                            .addComponent(LabelType12)
                            .addComponent(LabelType13)))
                    .addGroup(jPanel9Layout.createSequentialGroup()
                        .addComponent(LabelPrice10)
                        .addGap(18, 18, 18)
                        .addComponent(LabelPrice11)))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        jPanel9Layout.setVerticalGroup(
            jPanel9Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel9Layout.createSequentialGroup()
                .addComponent(txtImageLaptop6, javax.swing.GroupLayout.PREFERRED_SIZE, 110, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGroup(jPanel9Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel9Layout.createSequentialGroup()
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(labelName5)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel9Layout.createSequentialGroup()
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(LabelType10)
                        .addGap(27, 27, 27)
                        .addGroup(jPanel9Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(LabelSpecs5)
                            .addGroup(jPanel9Layout.createSequentialGroup()
                                .addComponent(LabelType11)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(LabelType12)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(LabelType13)))
                        .addGap(18, 18, 18)))
                .addGroup(jPanel9Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(LabelPrice10)
                    .addComponent(LabelPrice11))
                .addGap(34, 34, 34))
        );

        jPanel5.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(230, 230, 230), 2));
        jPanel5.setPreferredSize(new java.awt.Dimension(289, 287));

        txtImageLaptop2.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        txtImageLaptop2.setIcon(new javax.swing.ImageIcon(getClass().getResource("/com/honey/icon/items/HP_Laptop_i5_i7_32gb_ram_512_gb_1tb_ssd1-removebg-preview.png"))); // NOI18N

        labelName1.setText("Name");

        LabelPrice2.setText("Number of Sold Items");

        LabelType2.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        LabelType2.setText("HP LAPTOP");

        LabelSpecs1.setText("Specs");

        LabelType3.setText("i5 10300h, 32GB RAM");

        LabelPrice3.setText("Php 38,000.00");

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
                        .addGroup(jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanel5Layout.createSequentialGroup()
                                .addGap(2, 2, 2)
                                .addComponent(labelName1))
                            .addComponent(LabelSpecs1))
                        .addGap(29, 29, 29)
                        .addGroup(jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(LabelType2)
                            .addComponent(LabelType3)
                            .addComponent(LabelType6)))
                    .addGroup(jPanel5Layout.createSequentialGroup()
                        .addComponent(LabelPrice2)
                        .addGap(18, 18, 18)
                        .addComponent(LabelPrice3)))
                .addGap(0, 74, Short.MAX_VALUE))
        );
        jPanel5Layout.setVerticalGroup(
            jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel5Layout.createSequentialGroup()
                .addComponent(txtImageLaptop2, javax.swing.GroupLayout.PREFERRED_SIZE, 98, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(37, 37, 37)
                .addGroup(jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(LabelType2)
                    .addComponent(labelName1))
                .addGap(18, 18, 18)
                .addGroup(jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(LabelSpecs1)
                    .addGroup(jPanel5Layout.createSequentialGroup()
                        .addComponent(LabelType3, javax.swing.GroupLayout.PREFERRED_SIZE, 15, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(LabelType6, javax.swing.GroupLayout.PREFERRED_SIZE, 15, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGroup(jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(LabelPrice2)
                    .addComponent(LabelPrice3))
                .addGap(33, 33, 33))
        );

        jPanel13.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(230, 230, 230), 2));
        jPanel13.setPreferredSize(new java.awt.Dimension(289, 287));

        txtImageLaptop10.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        txtImageLaptop10.setIcon(new javax.swing.ImageIcon(getClass().getResource("/com/honey/icon/items/tuf_gaming_f15_rtx_3050_4g_ddr6__15_fhd_i7_12700h_8gb_512_gb_pice3_ssd-removebg-preview.png"))); // NOI18N

        labelName9.setText("Name");

        LabelPrice18.setText("Number of Sold Items");

        LabelType18.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        LabelType18.setText("TUF GAMING F15");

        LabelSpecs9.setText("Specs");

        LabelType19.setText("i7 12700h, 512GB SSD");

        LabelPrice19.setText("Php 52,000.00");

        LabelType20.setText("8GB RAM, NVIDIA RTX 3050 ");

        LabelType21.setText("4GB DDR6");

        javax.swing.GroupLayout jPanel13Layout = new javax.swing.GroupLayout(jPanel13);
        jPanel13.setLayout(jPanel13Layout);
        jPanel13Layout.setHorizontalGroup(
            jPanel13Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(txtImageLaptop10, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addGroup(jPanel13Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel13Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel13Layout.createSequentialGroup()
                        .addComponent(LabelPrice18)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 21, Short.MAX_VALUE)
                        .addComponent(LabelPrice19)
                        .addGap(73, 73, 73))
                    .addGroup(jPanel13Layout.createSequentialGroup()
                        .addGroup(jPanel13Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(labelName9)
                            .addComponent(LabelSpecs9))
                        .addGap(35, 35, 35)
                        .addGroup(jPanel13Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(LabelType19)
                            .addComponent(LabelType20)
                            .addComponent(LabelType21)
                            .addComponent(LabelType18))
                        .addGap(0, 0, Short.MAX_VALUE))))
        );
        jPanel13Layout.setVerticalGroup(
            jPanel13Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel13Layout.createSequentialGroup()
                .addComponent(txtImageLaptop10, javax.swing.GroupLayout.PREFERRED_SIZE, 124, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel13Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(labelName9)
                    .addComponent(LabelType18))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGroup(jPanel13Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(LabelType19)
                    .addComponent(LabelSpecs9))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(LabelType20)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(LabelType21)
                .addGap(17, 17, 17)
                .addGroup(jPanel13Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(LabelPrice18)
                    .addComponent(LabelPrice19))
                .addGap(29, 29, 29))
        );

        jPanel15.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(230, 230, 230), 2));

        txtImageLaptop12.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        txtImageLaptop12.setIcon(new javax.swing.ImageIcon(getClass().getResource("/com/honey/icon/items/acer-predator-helios-300-173-gaming-laptop-144hz-i7-12700h-rtx-3060-6gb-16gb-ddr5-512gb-ssd-black--removebg-preview.png"))); // NOI18N

        labelName11.setText("Name");

        LabelPrice22.setText("Number of Sold Items");

        LabelType22.setText("PREDATOR HELIOUS");

        LabelSpecs11.setText("Specs");

        LabelType23.setText("i7 12700h, RTX 3060");

        LabelPrice23.setText("Php 52,000.00");

        LabelType30.setText("6GB DDR5 512GB SSD");

        LabelType31.setText("8GB RAM");

        javax.swing.GroupLayout jPanel15Layout = new javax.swing.GroupLayout(jPanel15);
        jPanel15.setLayout(jPanel15Layout);
        jPanel15Layout.setHorizontalGroup(
            jPanel15Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(txtImageLaptop12, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addGroup(jPanel15Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel15Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel15Layout.createSequentialGroup()
                        .addGroup(jPanel15Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(labelName11)
                            .addComponent(LabelSpecs11))
                        .addGap(18, 18, 18)
                        .addGroup(jPanel15Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(LabelType23)
                            .addComponent(LabelType30)
                            .addComponent(LabelType31)
                            .addComponent(LabelType22)))
                    .addGroup(jPanel15Layout.createSequentialGroup()
                        .addComponent(LabelPrice22)
                        .addGap(26, 26, 26)
                        .addComponent(LabelPrice23)))
                .addContainerGap(66, Short.MAX_VALUE))
        );
        jPanel15Layout.setVerticalGroup(
            jPanel15Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel15Layout.createSequentialGroup()
                .addComponent(txtImageLaptop12, javax.swing.GroupLayout.PREFERRED_SIZE, 107, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGroup(jPanel15Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel15Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(labelName11)
                        .addComponent(LabelType22))
                    .addGroup(jPanel15Layout.createSequentialGroup()
                        .addGap(42, 42, 42)
                        .addGroup(jPanel15Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(LabelSpecs11)
                            .addGroup(jPanel15Layout.createSequentialGroup()
                                .addComponent(LabelType23)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(LabelType30)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(LabelType31)))))
                .addGap(18, 18, 18)
                .addGroup(jPanel15Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(LabelPrice23)
                    .addComponent(LabelPrice22))
                .addGap(24, 24, 24))
        );

        jPanel16.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(230, 230, 230), 2));
        jPanel16.setPreferredSize(new java.awt.Dimension(289, 287));

        txtImageLaptop13.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        txtImageLaptop13.setIcon(new javax.swing.ImageIcon(getClass().getResource("/com/honey/icon/items/Lenovo_Ideapad_Gaming_3_AMD_Ryzen_7_5800H_15.6__FHD_IPS_15.6_inch_NVIDIA_GeForce_GTX_1650_4GB_GDDR6_16GB_ram_512GB_SSD-removebg-preview.png"))); // NOI18N

        labelName12.setText("Name");

        LabelPrice24.setText("Number of Sold Items");

        LabelType24.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        LabelType24.setText("LENOVO IDEALPAD 3");

        LabelSpecs12.setText("Specs");

        LabelType25.setText("AMD Ryzen 7 5800h");

        LabelPrice25.setText("Php 47,000.00");

        LabelType32.setText("NVIDIA GTX 1650, 16GB RAM");

        LabelType33.setText("4GB GDDR6, 512GB SSD");

        javax.swing.GroupLayout jPanel16Layout = new javax.swing.GroupLayout(jPanel16);
        jPanel16.setLayout(jPanel16Layout);
        jPanel16Layout.setHorizontalGroup(
            jPanel16Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel16Layout.createSequentialGroup()
                .addGroup(jPanel16Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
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
                                    .addComponent(LabelType32)
                                    .addComponent(LabelType24, javax.swing.GroupLayout.PREFERRED_SIZE, 135, javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 40, Short.MAX_VALUE))
                            .addGroup(jPanel16Layout.createSequentialGroup()
                                .addComponent(LabelPrice24)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(LabelPrice25))))
                    .addComponent(txtImageLaptop13, javax.swing.GroupLayout.PREFERRED_SIZE, 220, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(0, 33, Short.MAX_VALUE))
        );
        jPanel16Layout.setVerticalGroup(
            jPanel16Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel16Layout.createSequentialGroup()
                .addComponent(txtImageLaptop13, javax.swing.GroupLayout.PREFERRED_SIZE, 137, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel16Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(labelName12)
                    .addComponent(LabelType24))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(jPanel16Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(LabelType25)
                    .addComponent(LabelSpecs12))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(LabelType32)
                .addGap(7, 7, 7)
                .addComponent(LabelType33)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGroup(jPanel16Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(LabelPrice24)
                    .addComponent(LabelPrice25))
                .addGap(26, 26, 26))
        );

        jPanel18.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(230, 230, 230), 2));
        jPanel18.setPreferredSize(new java.awt.Dimension(289, 287));

        txtImageLaptop14.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        txtImageLaptop14.setIcon(new javax.swing.ImageIcon(getClass().getResource("/com/honey/icon/items/Acer_Nitro_5_Gaming_Laptop__9th_Gen_Intel_Core_i5-9300H__NVIDIA_GeForce_GTX_1650__15.6_Full_HD_IPS_Display__8GB_DDR4__256GB_NVMe_SSD-removebg-preview.png"))); // NOI18N

        labelName13.setText("Name");

        LabelPrice26.setText("Number of Sold Items");

        LabelType26.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        LabelType26.setText("ACER NITRO 5");

        LabelSpecs13.setText("Specs");

        LabelType27.setText("i5-9300H NVIDIA GTX 1650");

        LabelPrice27.setText("Php 45,000.00");

        LabelType34.setText("8GB DDR4, 256GB SSD");

        LabelType35.setText("8 GB RAM");

        javax.swing.GroupLayout jPanel18Layout = new javax.swing.GroupLayout(jPanel18);
        jPanel18.setLayout(jPanel18Layout);
        jPanel18Layout.setHorizontalGroup(
            jPanel18Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel18Layout.createSequentialGroup()
                .addGap(0, 67, Short.MAX_VALUE)
                .addGroup(jPanel18Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(LabelType26, javax.swing.GroupLayout.PREFERRED_SIZE, 86, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(txtImageLaptop14, javax.swing.GroupLayout.PREFERRED_SIZE, 220, javax.swing.GroupLayout.PREFERRED_SIZE)))
            .addGroup(jPanel18Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel18Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(labelName13)
                    .addGroup(jPanel18Layout.createSequentialGroup()
                        .addComponent(LabelSpecs13)
                        .addGap(18, 18, 18)
                        .addGroup(jPanel18Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(LabelType34)
                            .addComponent(LabelType27)
                            .addComponent(LabelType35)))
                    .addGroup(jPanel18Layout.createSequentialGroup()
                        .addComponent(LabelPrice26)
                        .addGap(30, 30, 30)
                        .addComponent(LabelPrice27)))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        jPanel18Layout.setVerticalGroup(
            jPanel18Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel18Layout.createSequentialGroup()
                .addComponent(txtImageLaptop14, javax.swing.GroupLayout.PREFERRED_SIZE, 130, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel18Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(labelName13)
                    .addComponent(LabelType26))
                .addGap(19, 19, 19)
                .addGroup(jPanel18Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(LabelSpecs13)
                    .addComponent(LabelType27))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(LabelType34)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(LabelType35)
                .addGap(43, 43, 43)
                .addGroup(jPanel18Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(LabelPrice26)
                    .addComponent(LabelPrice27))
                .addGap(26, 26, 26))
        );

        jPanel19.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(230, 230, 230), 2));
        jPanel19.setPreferredSize(new java.awt.Dimension(289, 287));

        txtImageLaptop15.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        txtImageLaptop15.setIcon(new javax.swing.ImageIcon(getClass().getResource("/com/honey/icon/items/Asus_ROG_Zephyrus_Duo_15_GX550LXS_Intel_Comet_Lake_i9-10980HK_NVIDIA_GeForce_RTX_2080_Super_Max-Q_8192_MB_15.60_inch-removebg-preview.png"))); // NOI18N

        labelName14.setText("Name");

        LabelPrice28.setText("Number of Sold Items");

        LabelType28.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        LabelType28.setText("ROG ZEPHYRUS DUO");

        LabelSpecs14.setText("Specs");

        LabelType29.setText("Intel Comet Lake i9-10980HK");

        LabelPrice29.setText("Php 95,000.00");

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
                        .addComponent(LabelPrice28)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(LabelPrice29))
                    .addGroup(jPanel19Layout.createSequentialGroup()
                        .addGroup(jPanel19Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(labelName14)
                            .addComponent(LabelSpecs14))
                        .addGap(26, 26, 26)
                        .addGroup(jPanel19Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(LabelType29)
                            .addComponent(LabelType36)
                            .addComponent(LabelType37)
                            .addComponent(LabelType28))))
                .addContainerGap(55, Short.MAX_VALUE))
            .addComponent(txtImageLaptop15, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        jPanel19Layout.setVerticalGroup(
            jPanel19Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel19Layout.createSequentialGroup()
                .addComponent(txtImageLaptop15, javax.swing.GroupLayout.PREFERRED_SIZE, 101, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(jPanel19Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(labelName14)
                    .addComponent(LabelType28))
                .addGap(27, 27, 27)
                .addGroup(jPanel19Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(LabelSpecs14)
                    .addGroup(jPanel19Layout.createSequentialGroup()
                        .addComponent(LabelType29)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(LabelType36)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(LabelType37)))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGroup(jPanel19Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(LabelPrice28, javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(LabelPrice29, javax.swing.GroupLayout.Alignment.TRAILING))
                .addGap(26, 26, 26))
        );

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(jPanel3, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jPanel15, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addGap(6, 6, 6)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jPanel5, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jPanel16, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(jPanel13, javax.swing.GroupLayout.DEFAULT_SIZE, 291, Short.MAX_VALUE)
                    .addComponent(jPanel18, javax.swing.GroupLayout.DEFAULT_SIZE, 291, Short.MAX_VALUE))
                .addGap(6, 6, 6)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(jPanel9, javax.swing.GroupLayout.DEFAULT_SIZE, 288, Short.MAX_VALUE)
                    .addComponent(jPanel19, javax.swing.GroupLayout.DEFAULT_SIZE, 288, Short.MAX_VALUE))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGap(0, 0, 0)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                    .addComponent(jPanel13, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jPanel9, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jPanel5, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jPanel3, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                    .addComponent(jPanel15, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jPanel18, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, 315, Short.MAX_VALUE)
                    .addComponent(jPanel19, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, 315, Short.MAX_VALUE)
                    .addComponent(jPanel16, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, 315, Short.MAX_VALUE))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        jPanel15.getAccessibleContext().setAccessibleName("JSpinner");

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
            .addGroup(javax.swing.GroupLayout.Alignment.LEADING, layout.createSequentialGroup()
                .addComponent(jPanel2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
        );
    }// </editor-fold>//GEN-END:initComponents

    

    
    
    private boolean qtyIsZero(int qty) {
        if(qty == 0) {
            JOptionPane.showMessageDialog(null, "Please increase the item quantity");
            return false;
        }
        return true;
    }
        
    
    
    private void txtImageLaptop1MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_txtImageLaptop1MouseClicked
        Quantity Q = new Quantity();
        item = LabelType2.getText();
        Pric = LabelPrice3.getText();
        Q.setVisible(true);
    }//GEN-LAST:event_txtImageLaptop1MouseClicked

    
    
    public int percentage(int base, int percent) {
        return (int) ((float) (base * percent) / 100);
    }
    
    
    public void setTime() {
        new Thread(new Runnable() {
            @Override
            public void run() {
                while(true) {
                    try {
                        Thread.sleep(1000);
                    } catch (InterruptedException ex) {
                        Logger.getLogger(Form7.class.getName()).log(Level.SEVERE, null, ex);
                    }
                    Date date = new Date();
                    SimpleDateFormat tf = new SimpleDateFormat("h:mm:ss aa");
                    SimpleDateFormat df = new SimpleDateFormat("EEEE, dd-MM-yyyy");
                    String time = tf.format(date);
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
    private com.honey.combo_suggestion.ComboSuggestionUI comboSuggestionUI1;
    private javax.swing.JPanel jPanel13;
    private javax.swing.JPanel jPanel15;
    private javax.swing.JPanel jPanel16;
    private javax.swing.JPanel jPanel18;
    private javax.swing.JPanel jPanel19;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JPanel jPanel5;
    private javax.swing.JPanel jPanel9;
    private javax.swing.JLabel labelName;
    private javax.swing.JLabel labelName1;
    private javax.swing.JLabel labelName11;
    private javax.swing.JLabel labelName12;
    private javax.swing.JLabel labelName13;
    private javax.swing.JLabel labelName14;
    private javax.swing.JLabel labelName5;
    private javax.swing.JLabel labelName9;
    private javax.swing.JLabel txtImageLaptop1;
    private javax.swing.JLabel txtImageLaptop10;
    private javax.swing.JLabel txtImageLaptop12;
    private javax.swing.JLabel txtImageLaptop13;
    private javax.swing.JLabel txtImageLaptop14;
    private javax.swing.JLabel txtImageLaptop15;
    private javax.swing.JLabel txtImageLaptop2;
    private javax.swing.JLabel txtImageLaptop6;
    // End of variables declaration//GEN-END:variables
}
