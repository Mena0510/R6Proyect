
package Vista;

import Vista.Habilidad.Habilidad;
import Vista.Usuario.Operadores;
import Vista.Armas.Arma;
import java.awt.Graphics;
import java.awt.Image;
import javax.swing.ImageIcon;
import javax.swing.JPanel;

public class Eleccion extends javax.swing.JFrame {

    fondoPanel fondo = new fondoPanel();
    
    public Eleccion() {
        
        this.setContentPane(fondo);
        initComponents();
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        btnAtras = new javax.swing.JButton();
        jButton1 = new javax.swing.JButton();
        lblAgentes = new javax.swing.JLabel();
        lblArmas = new javax.swing.JLabel();
        btnOperador = new javax.swing.JButton();
        btnHabilidad = new javax.swing.JButton();
        btnArmas = new javax.swing.JButton();
        btnFicha = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);

        btnAtras.setBackground(new java.awt.Color(0, 0, 0));
        btnAtras.setFont(new java.awt.Font("Calibri", 1, 18)); // NOI18N
        btnAtras.setForeground(new java.awt.Color(255, 255, 255));
        btnAtras.setText("Atras");
        btnAtras.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnAtrasActionPerformed(evt);
            }
        });

        jButton1.setBackground(new java.awt.Color(0, 0, 0));
        jButton1.setFont(new java.awt.Font("Calibri", 1, 18)); // NOI18N
        jButton1.setForeground(new java.awt.Color(255, 255, 255));
        jButton1.setText("TABLA");
        jButton1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton1ActionPerformed(evt);
            }
        });

        lblAgentes.setFont(new java.awt.Font("Arial", 1, 48)); // NOI18N
        lblAgentes.setForeground(new java.awt.Color(255, 255, 255));
        lblAgentes.setText("OPERADORES");

        lblArmas.setFont(new java.awt.Font("Arial", 1, 48)); // NOI18N
        lblArmas.setForeground(new java.awt.Color(255, 255, 255));
        lblArmas.setText("EQUIPAMIENTO");

        btnOperador.setBackground(new java.awt.Color(0, 0, 0));
        btnOperador.setFont(new java.awt.Font("Calibri", 1, 18)); // NOI18N
        btnOperador.setForeground(new java.awt.Color(255, 255, 255));
        btnOperador.setText("Operador");
        btnOperador.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnOperadorActionPerformed(evt);
            }
        });

        btnHabilidad.setBackground(new java.awt.Color(0, 0, 0));
        btnHabilidad.setFont(new java.awt.Font("Calibri", 1, 18)); // NOI18N
        btnHabilidad.setForeground(new java.awt.Color(255, 255, 255));
        btnHabilidad.setText("Habilidad");
        btnHabilidad.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnHabilidadActionPerformed(evt);
            }
        });

        btnArmas.setBackground(new java.awt.Color(0, 0, 0));
        btnArmas.setFont(new java.awt.Font("Calibri", 1, 18)); // NOI18N
        btnArmas.setForeground(new java.awt.Color(255, 255, 255));
        btnArmas.setText("Armas");
        btnArmas.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnArmasActionPerformed(evt);
            }
        });

        btnFicha.setBackground(new java.awt.Color(0, 0, 0));
        btnFicha.setFont(new java.awt.Font("Calibri", 1, 18)); // NOI18N
        btnFicha.setForeground(new java.awt.Color(255, 255, 255));
        btnFicha.setText("FICHA");
        btnFicha.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnFichaActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(layout.createSequentialGroup()
                                .addGap(430, 430, 430)
                                .addComponent(lblAgentes))
                            .addGroup(layout.createSequentialGroup()
                                .addGap(537, 537, 537)
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                    .addComponent(btnOperador, javax.swing.GroupLayout.DEFAULT_SIZE, 119, Short.MAX_VALUE)
                                    .addComponent(btnHabilidad, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))
                            .addGroup(layout.createSequentialGroup()
                                .addGap(410, 410, 410)
                                .addComponent(lblArmas)))
                        .addGap(0, 414, Short.MAX_VALUE))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                        .addContainerGap()
                        .addComponent(btnAtras, javax.swing.GroupLayout.PREFERRED_SIZE, 150, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(btnFicha, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(jButton1, javax.swing.GroupLayout.DEFAULT_SIZE, 150, Short.MAX_VALUE))))
                .addContainerGap())
            .addGroup(layout.createSequentialGroup()
                .addGap(537, 537, 537)
                .addComponent(btnArmas, javax.swing.GroupLayout.PREFERRED_SIZE, 119, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addGap(98, 98, 98)
                .addComponent(lblAgentes)
                .addGap(33, 33, 33)
                .addComponent(btnOperador, javax.swing.GroupLayout.PREFERRED_SIZE, 50, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(28, 28, 28)
                .addComponent(btnHabilidad, javax.swing.GroupLayout.PREFERRED_SIZE, 50, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(55, 55, 55)
                .addComponent(lblArmas)
                .addGap(45, 45, 45)
                .addComponent(btnArmas, javax.swing.GroupLayout.PREFERRED_SIZE, 50, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 115, Short.MAX_VALUE)
                .addComponent(btnFicha, javax.swing.GroupLayout.PREFERRED_SIZE, 70, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(btnAtras, javax.swing.GroupLayout.DEFAULT_SIZE, 70, Short.MAX_VALUE)
                    .addComponent(jButton1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addContainerGap())
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnAtrasActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAtrasActionPerformed
        this.setVisible(false);
    }//GEN-LAST:event_btnAtrasActionPerformed

    private void btnOperadorActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnOperadorActionPerformed
        Operadores ventOperadores = new Operadores();
        ventOperadores.setVisible(true);
    }//GEN-LAST:event_btnOperadorActionPerformed

    private void btnHabilidadActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnHabilidadActionPerformed
        Habilidad ventHabilidad = new Habilidad();
        ventHabilidad.setVisible(true);
    }//GEN-LAST:event_btnHabilidadActionPerformed

    private void btnArmasActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnArmasActionPerformed
        Arma ventArma = new Arma();
        ventArma.setVisible(true);
    }//GEN-LAST:event_btnArmasActionPerformed

    private void jButton1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton1ActionPerformed
        Mostrar ventMostrar = new Mostrar();
        ventMostrar.setVisible(true);
    }//GEN-LAST:event_jButton1ActionPerformed

    private void btnFichaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnFichaActionPerformed
        Ficha ventFicha = new Ficha();
        ventFicha.setVisible(true);
    }//GEN-LAST:event_btnFichaActionPerformed

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnArmas;
    private javax.swing.JButton btnAtras;
    private javax.swing.JButton btnFicha;
    private javax.swing.JButton btnHabilidad;
    private javax.swing.JButton btnOperador;
    private javax.swing.JButton jButton1;
    private javax.swing.JLabel lblAgentes;
    private javax.swing.JLabel lblArmas;
    // End of variables declaration//GEN-END:variables
    
    class fondoPanel extends JPanel {

        private Image imagen;

        public fondoPanel() {

            imagen = new ImageIcon(getClass().getResource("/Icono/Portada2.jpg")).getImage();
            setOpaque(false); 
        }

        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g); 
            g.drawImage(imagen, 0, 0, getWidth(), getHeight(), this);
        }
    }
    
}
