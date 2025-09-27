package com.honey.form;

import com.honey.dialog.Message;
import com.honey.main.MainAdmin;
import com.honey.model.ModelCard;
import com.honey.model.ModelStudent;
import com.honey.swing.icon.GoogleMaterialDesignIcons;
import com.honey.swing.icon.IconFontSwing;
import com.honey.swing.noticeboard.ModelNoticeBoard;
import com.honey.swing.table.EventAction;
import java.awt.Color;
import javax.swing.Icon;
import javax.swing.ImageIcon;

public class Form_Home extends javax.swing.JPanel {

    public Form_Home() {
        initComponents();
        setOpaque(false);
        initData();
    }

    private void initData() {
        
    }


    private boolean showMessage(String message) {
        Message obj = new Message(MainAdmin.getFrames()[0], true);
        obj.showMessage(message);
        return obj.isOk();
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jLabel1 = new javax.swing.JLabel();
        card1 = new com.blyn.component.Card();

        setForeground(new java.awt.Color(0, 0, 255));

        jLabel1.setFont(new java.awt.Font("sansserif", 1, 12)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(16, 153, 214));
        jLabel1.setText("Dashboard / Home");

        card1.setColor1(new java.awt.Color(25, 182, 247));
        card1.setColor2(new java.awt.Color(15, 48, 113));

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel1)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
            .addComponent(card1, javax.swing.GroupLayout.DEFAULT_SIZE, 1118, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel1)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(card1, javax.swing.GroupLayout.DEFAULT_SIZE, 731, Short.MAX_VALUE))
        );
    }// </editor-fold>//GEN-END:initComponents

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private com.blyn.component.Card card1;
    private javax.swing.JLabel jLabel1;
    // End of variables declaration//GEN-END:variables
}
