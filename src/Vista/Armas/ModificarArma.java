
package Vista.Armas;

import Controlador.Registro;
import Modelo.Arma;
import java.awt.Graphics;
import java.awt.Image;
import java.util.ArrayList;
import javax.swing.ImageIcon;
import javax.swing.JOptionPane;
import javax.swing.JPanel;


public class ModificarArma extends javax.swing.JFrame {
    
    fondoPanel fondo = new fondoPanel();
    Registro rg = new Registro();

    public ModificarArma() {
        
        this.setContentPane(fondo);
        initComponents();
    }
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        btnAtras = new javax.swing.JButton();
        btnGuardar = new javax.swing.JButton();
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
        jLabel1 = new javax.swing.JLabel();
        txtBuscar = new javax.swing.JTextField();
        btnCargar = new javax.swing.JButton();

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

        btnGuardar.setBackground(new java.awt.Color(0, 0, 0));
        btnGuardar.setFont(new java.awt.Font("Calibri", 1, 18)); // NOI18N
        btnGuardar.setForeground(new java.awt.Color(255, 255, 255));
        btnGuardar.setText("Guardar");
        btnGuardar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnGuardarActionPerformed(evt);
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

        jLabel1.setFont(new java.awt.Font("Calibri", 1, 14)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(255, 255, 255));
        jLabel1.setText("Buscar:");

        btnCargar.setBackground(new java.awt.Color(0, 0, 0));
        btnCargar.setFont(new java.awt.Font("Calibri", 1, 12)); // NOI18N
        btnCargar.setForeground(new java.awt.Color(255, 255, 255));
        btnCargar.setText("Cargar");
        btnCargar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnCargarActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addGap(169, 169, 169)
                                .addComponent(lblNuevaArma))
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addContainerGap()
                                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(lblDestruccion)
                                    .addComponent(lblControl))
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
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
                                    .addGroup(jPanel1Layout.createSequentialGroup()
                                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                                            .addComponent(txtTipo, javax.swing.GroupLayout.Alignment.LEADING)
                                            .addComponent(txtNombre, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, 200, Short.MAX_VALUE)
                                            .addComponent(txtBuscar, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.PREFERRED_SIZE, 140, javax.swing.GroupLayout.PREFERRED_SIZE))
                                        .addGap(0, 0, Short.MAX_VALUE)))))
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addGap(28, 28, 28)
                                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(txtCapacidadMax)
                                    .addComponent(txtMunicion)))
                            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 40, Short.MAX_VALUE)
                                .addComponent(btnCargar)
                                .addGap(23, 23, 23))))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addContainerGap()
                        .addComponent(lblDaño)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(txtCadencia, javax.swing.GroupLayout.PREFERRED_SIZE, 110, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addGap(56, 56, 56))
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(203, 203, 203)
                        .addComponent(btnLimpiar))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addContainerGap()
                        .addComponent(lblTiempoApuntado)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(txtTiempoApuntado, javax.swing.GroupLayout.PREFERRED_SIZE, 89, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addContainerGap()
                        .addComponent(lblVelocidaRecarga)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(txtVelocidadRecarga, javax.swing.GroupLayout.PREFERRED_SIZE, 90, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addContainerGap()
                        .addComponent(lblTipo))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addContainerGap()
                        .addComponent(lblNombre))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addContainerGap()
                        .addComponent(jLabel1)))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(20, 20, 20)
                .addComponent(lblNuevaArma)
                .addGap(19, 19, 19)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel1)
                    .addComponent(txtBuscar, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnCargar))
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
                    .addComponent(txtCapacidadMax, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lblCapacidadMax))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 23, Short.MAX_VALUE)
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
                .addGap(13, 13, 13)
                .addComponent(btnLimpiar)
                .addGap(24, 24, 24))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(btnAtras, javax.swing.GroupLayout.PREFERRED_SIZE, 150, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 688, Short.MAX_VALUE)
                .addComponent(btnGuardar, javax.swing.GroupLayout.PREFERRED_SIZE, 150, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap())
            .addGroup(layout.createSequentialGroup()
                .addGap(253, 253, 253)
                .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(53, 53, 53)
                .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 32, Short.MAX_VALUE)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(btnGuardar, javax.swing.GroupLayout.DEFAULT_SIZE, 70, Short.MAX_VALUE)
                    .addComponent(btnAtras, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addContainerGap())
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnAtrasActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAtrasActionPerformed
        this.setVisible(false);
    }//GEN-LAST:event_btnAtrasActionPerformed

    private void btnGuardarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnGuardarActionPerformed
        String nombre, tipo, destruccion, control;
        int danno, cadencia, municion, capacidadMax;
        double velocidadRecarga, tiempoApuntado;
        nombre = this.txtNombre.getText();
        tipo = this.txtTipo.getText();
        destruccion = this.txtDestruccion.getText();
        control = this.txtControl.getText();
        try{
            danno = Integer.parseInt(this.txtDaño.getText());
        }catch (Exception e) {
            JOptionPane.showMessageDialog(this, "El daño debe ser un Número!!", "Validación", JOptionPane.WARNING_MESSAGE);
            this.txtDaño.requestFocus();
            return;
        }
        try{
            cadencia = Integer.parseInt(this.txtCadencia.getText());
        }catch (Exception e) {
            JOptionPane.showMessageDialog(this, "La cadencia debe ser un Número!!", "Validación", JOptionPane.WARNING_MESSAGE);
            this.txtCadencia.requestFocus();
            return;
        }
        try{
            municion = Integer.parseInt(this.txtMunicion.getText());
        }catch (Exception e) {
            JOptionPane.showMessageDialog(this, "La municion debe ser un Número!!", "Validación", JOptionPane.WARNING_MESSAGE);
            this.txtMunicion.requestFocus();
            return;
        }
        try{
            capacidadMax = Integer.parseInt(this.txtCapacidadMax.getText());
        }catch (Exception e) {
            JOptionPane.showMessageDialog(this, "La capacidad debe ser un Número!!", "Validación", JOptionPane.WARNING_MESSAGE);
            this.txtCapacidadMax.requestFocus();
            return;
        }
        try{
            velocidadRecarga = Double.parseDouble(this.txtVelocidadRecarga.getText());
        }catch (Exception e) {
            JOptionPane.showMessageDialog(this, "La velocidad de recarga debe ser un Número!!", "Validación", JOptionPane.WARNING_MESSAGE);
            this.txtVelocidadRecarga.requestFocus();
            return;
        }
        try{
            tiempoApuntado = Double.parseDouble(this.txtTiempoApuntado.getText());
        }catch (Exception e) {
            JOptionPane.showMessageDialog(this, "El tiempo de apuntado debe ser un Número!!", "Validación", JOptionPane.WARNING_MESSAGE);
            this.txtTiempoApuntado.requestFocus();
            return;
        }
        Arma arma = new Arma(nombre, tipo, destruccion, control, danno, cadencia, municion, capacidadMax, velocidadRecarga, tiempoApuntado);
        if(rg.actualizarArma(arma)){
            JOptionPane.showMessageDialog(this, "El arma se agrego con exito", "Informacion", JOptionPane.INFORMATION_MESSAGE);   
        }else{
            JOptionPane.showMessageDialog(this, "El arma NO se agregó!!", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }//GEN-LAST:event_btnGuardarActionPerformed

    private void btnLimpiarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnLimpiarActionPerformed
        txtBuscar.setText("");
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

    private void btnCargarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnCargarActionPerformed
        String nombre;
        Arma arma = new Arma();
        try{
            nombre = this.txtBuscar.getText();
            arma = rg.buscarArma(nombre);
            
            if(arma != null && arma.getNombre() != null){
                this.txtBuscar.setEnabled(true);
                this.btnGuardar.setEnabled(true);
                this.txtNombre.setText(arma.getNombre());
                this.txtTipo.setText(arma.getTipo());
                this.txtDestruccion.setText(arma.getDestruccion());
                this.txtControl.setText(arma.getControl());
                this.txtDaño.setText(String.valueOf(arma.getDanno()));
                this.txtMunicion.setText(String.valueOf(arma.getMunicion()));
                this.txtCadencia.setText(String.valueOf(arma.getCadencia()));
                this.txtCapacidadMax.setText(String.valueOf(arma.getCapacidadMax()));
                this.txtVelocidadRecarga.setText(String.valueOf(arma.getVelocidadRecarga()));
                this.txtTiempoApuntado.setText(String.valueOf(arma.getTiempoApuntado()));
            }else {
                JOptionPane.showMessageDialog(this, "El arma no existe", "Validación", JOptionPane.WARNING_MESSAGE);
                this.txtBuscar.requestFocus();
                return;
            }
        }catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Hubo un error al buscar el arma", "Validación", JOptionPane.WARNING_MESSAGE);
            this.txtBuscar.requestFocus();
            return;
        }
    }//GEN-LAST:event_btnCargarActionPerformed

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnAtras;
    private javax.swing.JButton btnCargar;
    private javax.swing.JButton btnGuardar;
    private javax.swing.JButton btnLimpiar;
    private javax.swing.JLabel jLabel1;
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
    private javax.swing.JTextField txtBuscar;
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
