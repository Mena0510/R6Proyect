
package Vista.Armas;

import Controlador.Registro;
import Modelo.Arma;
import java.awt.Graphics;
import java.awt.Image;
import javax.swing.ImageIcon;
import javax.swing.JOptionPane;
import javax.swing.JPanel;

public class AgregarArma extends javax.swing.JFrame {

    fondoPanel fondo = new fondoPanel();
    public AgregarArma() {
        
        this.setContentPane(fondo);
        initComponents();
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        btnAtras = new javax.swing.JButton();
        jButton1 = new javax.swing.JButton();
        jPanel1 = new javax.swing.JPanel();
        lblNuevaArma = new javax.swing.JLabel();
        lblNombre = new javax.swing.JLabel();
        txtNombre = new javax.swing.JTextField();
        lblTipo = new javax.swing.JLabel();
        txtTipo = new javax.swing.JTextField();
        txtControl = new javax.swing.JTextField();
        lblDestruccion = new javax.swing.JLabel();
        lblControl = new javax.swing.JLabel();
        txtDestruccion = new javax.swing.JTextField();
        lblDaño = new javax.swing.JLabel();
        txtDaño = new javax.swing.JTextField();
        lblCadencia = new javax.swing.JLabel();
        txtCadencia = new javax.swing.JTextField();
        lblMunicion = new javax.swing.JLabel();
        txtMunicion = new javax.swing.JTextField();
        lblCapacidadMax = new javax.swing.JLabel();
        txtCapacidadMax = new javax.swing.JTextField();
        lblVelocidaRecarga = new javax.swing.JLabel();
        txtVelocidadRecarga = new javax.swing.JTextField();
        lblTiempoApuntado = new javax.swing.JLabel();
        txtTiempoApuntado = new javax.swing.JTextField();
        btnLimpiar = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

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
        jButton1.setText("Guardar");
        jButton1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton1ActionPerformed(evt);
            }
        });

        jPanel1.setBackground(new java.awt.Color(0, 0, 0));

        lblNuevaArma.setFont(new java.awt.Font("Calibri", 1, 18)); // NOI18N
        lblNuevaArma.setForeground(new java.awt.Color(255, 255, 255));
        lblNuevaArma.setText("NUEVA ARMA");

        lblNombre.setFont(new java.awt.Font("Calibri", 1, 14)); // NOI18N
        lblNombre.setForeground(new java.awt.Color(255, 255, 255));
        lblNombre.setText("Nombre:");

        lblTipo.setFont(new java.awt.Font("Calibri", 1, 14)); // NOI18N
        lblTipo.setForeground(new java.awt.Color(255, 255, 255));
        lblTipo.setText("Tipo:");

        lblDestruccion.setFont(new java.awt.Font("Calibri", 1, 14)); // NOI18N
        lblDestruccion.setForeground(new java.awt.Color(255, 255, 255));
        lblDestruccion.setText("Destruccion:");

        lblControl.setFont(new java.awt.Font("Calibri", 1, 14)); // NOI18N
        lblControl.setForeground(new java.awt.Color(255, 255, 255));
        lblControl.setText("Control:");

        lblDaño.setFont(new java.awt.Font("Calibri", 1, 14)); // NOI18N
        lblDaño.setForeground(new java.awt.Color(255, 255, 255));
        lblDaño.setText("Daño:");

        lblCadencia.setFont(new java.awt.Font("Calibri", 1, 14)); // NOI18N
        lblCadencia.setForeground(new java.awt.Color(255, 255, 255));
        lblCadencia.setText("Cadencia:");

        lblMunicion.setFont(new java.awt.Font("Calibri", 1, 14)); // NOI18N
        lblMunicion.setForeground(new java.awt.Color(255, 255, 255));
        lblMunicion.setText("Municion:");

        lblCapacidadMax.setFont(new java.awt.Font("Calibri", 1, 14)); // NOI18N
        lblCapacidadMax.setForeground(new java.awt.Color(255, 255, 255));
        lblCapacidadMax.setText("C.Maxima:");

        lblVelocidaRecarga.setFont(new java.awt.Font("Calibri", 1, 14)); // NOI18N
        lblVelocidaRecarga.setForeground(new java.awt.Color(255, 255, 255));
        lblVelocidaRecarga.setText("Velocidad de recarga:");

        lblTiempoApuntado.setFont(new java.awt.Font("Calibri", 1, 14)); // NOI18N
        lblTiempoApuntado.setForeground(new java.awt.Color(255, 255, 255));
        lblTiempoApuntado.setText("Tiempo de apuntado:");

        btnLimpiar.setBackground(new java.awt.Color(0, 0, 0));
        btnLimpiar.setFont(new java.awt.Font("Calibri", 1, 12)); // NOI18N
        btnLimpiar.setForeground(new java.awt.Color(255, 255, 255));
        btnLimpiar.setText("Limpiar");
        btnLimpiar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnLimpiarActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(169, 169, 169)
                        .addComponent(lblNuevaArma))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addContainerGap()
                        .addComponent(lblControl))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addContainerGap()
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(lblNombre)
                            .addComponent(lblTipo)
                            .addComponent(lblDestruccion)
                            .addComponent(lblDaño))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addComponent(txtNombre, javax.swing.GroupLayout.PREFERRED_SIZE, 200, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(0, 0, Short.MAX_VALUE))
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                                    .addComponent(txtDaño, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, 110, Short.MAX_VALUE)
                                    .addComponent(txtControl, javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(txtDestruccion, javax.swing.GroupLayout.Alignment.LEADING))
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(lblMunicion)
                                    .addComponent(lblCapacidadMax)
                                    .addComponent(lblCadencia)))
                            .addComponent(txtTipo))))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(txtMunicion, javax.swing.GroupLayout.DEFAULT_SIZE, 110, Short.MAX_VALUE)
                            .addComponent(txtCapacidadMax))
                        .addGap(78, 78, 78))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addComponent(txtCadencia, javax.swing.GroupLayout.PREFERRED_SIZE, 110, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))))
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addContainerGap()
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addComponent(lblVelocidaRecarga)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(txtVelocidadRecarga, javax.swing.GroupLayout.PREFERRED_SIZE, 90, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addComponent(lblTiempoApuntado)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(txtTiempoApuntado))))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(197, 197, 197)
                        .addComponent(btnLimpiar)))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(20, 20, 20)
                .addComponent(lblNuevaArma)
                .addGap(18, 18, 18)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblNombre)
                    .addComponent(txtNombre, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblTipo)
                    .addComponent(txtTipo, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblDestruccion)
                    .addComponent(txtDestruccion, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lblMunicion)
                    .addComponent(txtMunicion, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblControl)
                    .addComponent(txtControl, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lblCapacidadMax)
                    .addComponent(txtCapacidadMax, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblDaño)
                    .addComponent(txtDaño, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lblCadencia)
                    .addComponent(txtCadencia, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblVelocidaRecarga)
                    .addComponent(txtVelocidadRecarga, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblTiempoApuntado)
                    .addComponent(txtTiempoApuntado, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(btnLimpiar)
                .addContainerGap(17, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(btnAtras, javax.swing.GroupLayout.PREFERRED_SIZE, 150, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 688, Short.MAX_VALUE)
                .addComponent(jButton1, javax.swing.GroupLayout.PREFERRED_SIZE, 150, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap())
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(254, 254, 254))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addContainerGap(88, Short.MAX_VALUE)
                .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(55, 55, 55)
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

    private void jButton1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton1ActionPerformed
        String nombre, tipo, destruccion, control;
        int danno, cadencia, municion, capacidadMax;
        double velocidadRecarga, tiempoApuntado;
        nombre = this.txtNombre.getText();
        if(nombre.isBlank()){
            JOptionPane.showMessageDialog(this, "Ingrese nombre", "Validacion", JOptionPane.WARNING_MESSAGE);
            this.txtNombre.requestFocus();
            return;
        }
        tipo = this.txtTipo.getText();
        if(tipo.isBlank()){
            JOptionPane.showMessageDialog(this, "Ingrese tipo", "Validacion", JOptionPane.WARNING_MESSAGE);
            this.txtTipo.requestFocus();
            return;
        }
        destruccion = this.txtDestruccion.getText();
        if(destruccion.isBlank()){
            JOptionPane.showMessageDialog(this, "Ingrese tipo de destruccion", "Validacion", JOptionPane.WARNING_MESSAGE);
            this.txtDestruccion.requestFocus();
            return;
        }
        control = this.txtControl.getText();
        if(control.isBlank()){
            JOptionPane.showMessageDialog(this, "Ingrese tipo de control", "Validacion", JOptionPane.WARNING_MESSAGE);
            this.txtControl.requestFocus();
            return;
        }
        try {
            danno = Integer.parseInt(this.txtDaño.getText());
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "El daño debe ser un Número!!", "Validación", JOptionPane.WARNING_MESSAGE);
            this.txtDaño.requestFocus();
            return;
        }
        try{
            cadencia = Integer.parseInt(this.txtCadencia.getText());
        } catch(Exception e){
            JOptionPane.showMessageDialog(this, "La cadencia debe ser un Número!!", "Validación", JOptionPane.WARNING_MESSAGE);
            this.txtCadencia.requestFocus();
            return;
        }
        try{
            municion = Integer.parseInt(this.txtMunicion.getText());
        } catch(Exception e){
            JOptionPane.showMessageDialog(this, "La Municion debe ser un Número!!", "Validación", JOptionPane.WARNING_MESSAGE);
            this.txtMunicion.requestFocus();
            return;
        }
        try{
            capacidadMax = Integer.parseInt(this.txtCapacidadMax.getText());
        } catch(Exception e){
            JOptionPane.showMessageDialog(this, "La Capaciadad Maxima debe ser un Número!!", "Validación", JOptionPane.WARNING_MESSAGE);
            this.txtCapacidadMax.requestFocus();
            return;
        }
        try{
            cadencia = Integer.parseInt(this.txtCadencia.getText());
        } catch(Exception e){
            JOptionPane.showMessageDialog(this, "La cadencia debe ser un Número!!", "Validación", JOptionPane.WARNING_MESSAGE);
            this.txtCadencia.requestFocus();
            return;
        }
        try{
            velocidadRecarga = Double.parseDouble(this.txtVelocidadRecarga.getText());
        } catch(Exception e){
            JOptionPane.showMessageDialog(this, "La velocidad de recarga debe ser un decimal!!", "Validación", JOptionPane.WARNING_MESSAGE);
            this.txtVelocidadRecarga.requestFocus();
            return;
        }
        try{
            tiempoApuntado = Double.parseDouble(this.txtTiempoApuntado.getText());
        } catch(Exception e){
            JOptionPane.showMessageDialog(this, "El tiempo apuntado debe ser un decimal!!", "Validación", JOptionPane.WARNING_MESSAGE);
            this.txtTiempoApuntado.requestFocus();
            return;
        }
        Arma arma = new Arma(nombre, tipo, destruccion, control, danno, cadencia, municion, capacidadMax, velocidadRecarga, tiempoApuntado);
        Registro rg = new Registro();
        if (rg.agregarArma(arma)) {
           JOptionPane.showMessageDialog(this, "Arma guardado con EXITO!!", "Información", JOptionPane.INFORMATION_MESSAGE); 
        }else{
            JOptionPane.showMessageDialog(this, "Arma NO se agregó!!", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }//GEN-LAST:event_jButton1ActionPerformed

    private void btnLimpiarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnLimpiarActionPerformed
        txtNombre.setText("");
        txtTipo.setText("");
        txtDestruccion.setText("");
        txtControl.setText("");
        txtDaño.setText("");
        txtMunicion.setText("");
        txtCadencia.setText("");
        txtCapacidadMax.setText("");
        txtVelocidadRecarga.setText("");
        txtTiempoApuntado.setText("");
    }//GEN-LAST:event_btnLimpiarActionPerformed

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnAtras;
    private javax.swing.JButton btnLimpiar;
    private javax.swing.JButton jButton1;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JLabel lblCadencia;
    private javax.swing.JLabel lblCapacidadMax;
    private javax.swing.JLabel lblControl;
    private javax.swing.JLabel lblDaño;
    private javax.swing.JLabel lblDestruccion;
    private javax.swing.JLabel lblMunicion;
    private javax.swing.JLabel lblNombre;
    private javax.swing.JLabel lblNuevaArma;
    private javax.swing.JLabel lblTiempoApuntado;
    private javax.swing.JLabel lblTipo;
    private javax.swing.JLabel lblVelocidaRecarga;
    private javax.swing.JTextField txtCadencia;
    private javax.swing.JTextField txtCapacidadMax;
    private javax.swing.JTextField txtControl;
    private javax.swing.JTextField txtDaño;
    private javax.swing.JTextField txtDestruccion;
    private javax.swing.JTextField txtMunicion;
    private javax.swing.JTextField txtNombre;
    private javax.swing.JTextField txtTiempoApuntado;
    private javax.swing.JTextField txtTipo;
    private javax.swing.JTextField txtVelocidadRecarga;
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
