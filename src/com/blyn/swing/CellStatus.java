package com.blyn.swing;

import com.blyn.model.StatusType;

public class CellStatus extends javax.swing.JPanel {


    public CellStatus(StatusType type) {
        initComponents();
        status.setType(type);
    }


    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        tableStatus1 = new com.blyn.swing.TableStatus();
        tableStatus2 = new com.blyn.swing.TableStatus();
        tableStatus3 = new com.blyn.swing.TableStatus();
        status = new com.blyn.swing.TableStatus();

        setBackground(new java.awt.Color(255, 255, 255));

        status.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        status.setText("tableStatus4");

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(status, javax.swing.GroupLayout.PREFERRED_SIZE, 90, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(5, 5, 5)
                .addComponent(status, javax.swing.GroupLayout.DEFAULT_SIZE, 30, Short.MAX_VALUE)
                .addGap(5, 5, 5))
        );
    }// </editor-fold>//GEN-END:initComponents


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private com.blyn.swing.TableStatus status;
    private com.blyn.swing.TableStatus tableStatus1;
    private com.blyn.swing.TableStatus tableStatus2;
    private com.blyn.swing.TableStatus tableStatus3;
    // End of variables declaration//GEN-END:variables
}
