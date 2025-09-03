
package Vista;

import Controlador.Registro;
import Modelo.Arma;
import Modelo.Usuario;
import Modelo.Habilidad;
import java.awt.Graphics;
import java.awt.Image;
import javax.swing.ImageIcon;
import javax.swing.JOptionPane;
import javax.swing.JPanel;

public class Ficha extends javax.swing.JFrame {

    fondoPanel fondo = new fondoPanel();
    
    public Ficha() {
        
        this.setContentPane(fondo);
        initComponents();
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        pnlFicha = new javax.swing.JPanel();
        btnCargar = new javax.swing.JButton();
        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        jLabel6 = new javax.swing.JLabel();
        jLabel7 = new javax.swing.JLabel();
        txtApodo = new javax.swing.JTextField();
        txtNombre = new javax.swing.JTextField();
        txtEdad = new javax.swing.JTextField();
        txtEscuadron = new javax.swing.JTextField();
        txtOrganizacion = new javax.swing.JTextField();
        txtNacionalidad = new javax.swing.JTextField();
        txtRol = new javax.swing.JTextField();
        txtBuscarAgente = new javax.swing.JTextField();
        jLabel8 = new javax.swing.JLabel();
        jLabel9 = new javax.swing.JLabel();
        txtBuscarArma = new javax.swing.JTextField();
        jLabel10 = new javax.swing.JLabel();
        txtBuscarHabilidad = new javax.swing.JTextField();
        jLabel11 = new javax.swing.JLabel();
        txtNombreHabilidad = new javax.swing.JTextField();
        jLabel12 = new javax.swing.JLabel();
        txtCantidadUsos = new javax.swing.JTextField();
        jLabel14 = new javax.swing.JLabel();
        jLabel13 = new javax.swing.JLabel();
        slpDescripcion = new javax.swing.JScrollPane();
        txaDescripcion = new javax.swing.JTextArea();
        txtNombreArma = new javax.swing.JTextField();
        txtTipo = new javax.swing.JTextField();
        txtDestruccion = new javax.swing.JTextField();
        txtControl = new javax.swing.JTextField();
        txtVelocidad = new javax.swing.JTextField();
        txtTiempo = new javax.swing.JTextField();
        txtDanno = new javax.swing.JTextField();
        txtCadencia = new javax.swing.JTextField();
        txtMunicion = new javax.swing.JTextField();
        txtCapacidad = new javax.swing.JTextField();
        jLabel15 = new javax.swing.JLabel();
        jLabel16 = new javax.swing.JLabel();
        jLabel17 = new javax.swing.JLabel();
        jLabel18 = new javax.swing.JLabel();
        jLabel19 = new javax.swing.JLabel();
        jLabel20 = new javax.swing.JLabel();
        jLabel21 = new javax.swing.JLabel();
        jLabel22 = new javax.swing.JLabel();
        jLabel23 = new javax.swing.JLabel();
        jLabel24 = new javax.swing.JLabel();
        btnAtras = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);

        pnlFicha.setBackground(new java.awt.Color(0, 0, 0));

        btnCargar.setBackground(new java.awt.Color(0, 0, 0));
        btnCargar.setForeground(new java.awt.Color(255, 255, 255));
        btnCargar.setText("Cargar");
        btnCargar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnCargarActionPerformed(evt);
            }
        });

        jLabel1.setForeground(new java.awt.Color(255, 255, 255));
        jLabel1.setText("Nombre:");

        jLabel2.setForeground(new java.awt.Color(255, 255, 255));
        jLabel2.setText("Apodo:");
        jLabel2.setToolTipText("");

        jLabel3.setForeground(new java.awt.Color(255, 255, 255));
        jLabel3.setText("Edad:");

        jLabel4.setForeground(new java.awt.Color(255, 255, 255));
        jLabel4.setText("Escuadron:");

        jLabel5.setForeground(new java.awt.Color(255, 255, 255));
        jLabel5.setText("Organizacion:");

        jLabel6.setForeground(new java.awt.Color(255, 255, 255));
        jLabel6.setText("Nacionalidad:");

        jLabel7.setForeground(new java.awt.Color(255, 255, 255));
        jLabel7.setText("Rol:");

        txtApodo.setDisabledTextColor(new java.awt.Color(0, 0, 0));

        txtNombre.setDisabledTextColor(new java.awt.Color(0, 0, 0));
        txtNombre.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtNombreActionPerformed(evt);
            }
        });

        txtEdad.setDisabledTextColor(new java.awt.Color(0, 0, 0));

        txtEscuadron.setDisabledTextColor(new java.awt.Color(0, 0, 0));

        txtOrganizacion.setDisabledTextColor(new java.awt.Color(0, 0, 0));

        txtNacionalidad.setDisabledTextColor(new java.awt.Color(0, 0, 0));

        txtRol.setDisabledTextColor(new java.awt.Color(0, 0, 0));

        txtBuscarAgente.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtBuscarAgenteActionPerformed(evt);
            }
        });

        jLabel8.setForeground(new java.awt.Color(255, 255, 255));
        jLabel8.setText("Buscar Agente:");

        jLabel9.setForeground(new java.awt.Color(255, 255, 255));
        jLabel9.setText("Buscar Arma:");

        jLabel10.setForeground(new java.awt.Color(255, 255, 255));
        jLabel10.setText("Buscar Habilidad:");

        jLabel11.setForeground(new java.awt.Color(255, 255, 255));
        jLabel11.setText("Nombre Habilidad:");

        txtNombreHabilidad.setDisabledTextColor(new java.awt.Color(0, 0, 0));

        jLabel12.setForeground(new java.awt.Color(255, 255, 255));
        jLabel12.setText("Cantidad de usos:");

        txtCantidadUsos.setDisabledTextColor(new java.awt.Color(0, 0, 0));

        jLabel14.setFont(new java.awt.Font("Calibri", 1, 24)); // NOI18N
        jLabel14.setForeground(new java.awt.Color(255, 255, 255));
        jLabel14.setText("FICHA");

        jLabel13.setForeground(new java.awt.Color(255, 255, 255));
        jLabel13.setText("Descripcion:");

        txaDescripcion.setColumns(20);
        txaDescripcion.setRows(5);
        txaDescripcion.setDisabledTextColor(new java.awt.Color(0, 0, 0));
        slpDescripcion.setViewportView(txaDescripcion);

        txtNombreArma.setDisabledTextColor(new java.awt.Color(0, 0, 0));
        txtNombreArma.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtNombreArmaActionPerformed(evt);
            }
        });

        txtTipo.setDisabledTextColor(new java.awt.Color(0, 0, 0));

        txtDestruccion.setDisabledTextColor(new java.awt.Color(0, 0, 0));

        txtControl.setDisabledTextColor(new java.awt.Color(0, 0, 0));
        txtControl.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtControlActionPerformed(evt);
            }
        });

        txtVelocidad.setDisabledTextColor(new java.awt.Color(0, 0, 0));

        txtTiempo.setDisabledTextColor(new java.awt.Color(0, 0, 0));

        txtDanno.setDisabledTextColor(new java.awt.Color(0, 0, 0));

        txtCadencia.setDisabledTextColor(new java.awt.Color(0, 0, 0));
        txtCadencia.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtCadenciaActionPerformed(evt);
            }
        });

        txtMunicion.setDisabledTextColor(new java.awt.Color(0, 0, 0));

        txtCapacidad.setDisabledTextColor(new java.awt.Color(0, 0, 0));

        jLabel15.setForeground(new java.awt.Color(255, 255, 255));
        jLabel15.setText("Nombre Arma:");

        jLabel16.setForeground(new java.awt.Color(255, 255, 255));
        jLabel16.setText("Tipo:");

        jLabel17.setForeground(new java.awt.Color(255, 255, 255));
        jLabel17.setText("Destruccion:");

        jLabel18.setForeground(new java.awt.Color(255, 255, 255));
        jLabel18.setText("Control:");

        jLabel19.setForeground(new java.awt.Color(255, 255, 255));
        jLabel19.setText("Velocidad de recarga:");

        jLabel20.setForeground(new java.awt.Color(255, 255, 255));
        jLabel20.setText("Tiempo de apuntado:");

        jLabel21.setForeground(new java.awt.Color(255, 255, 255));
        jLabel21.setText("Daño:");

        jLabel22.setForeground(new java.awt.Color(255, 255, 255));
        jLabel22.setText("Municion:");

        jLabel23.setForeground(new java.awt.Color(255, 255, 255));
        jLabel23.setText("Capacidad Maxima:");

        jLabel24.setForeground(new java.awt.Color(255, 255, 255));
        jLabel24.setText("Cadencia:");

        javax.swing.GroupLayout pnlFichaLayout = new javax.swing.GroupLayout(pnlFicha);
        pnlFicha.setLayout(pnlFichaLayout);
        pnlFichaLayout.setHorizontalGroup(
            pnlFichaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlFichaLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(pnlFichaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(pnlFichaLayout.createSequentialGroup()
                        .addGroup(pnlFichaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(pnlFichaLayout.createSequentialGroup()
                                .addComponent(jLabel10)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(txtBuscarHabilidad, javax.swing.GroupLayout.PREFERRED_SIZE, 119, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(pnlFichaLayout.createSequentialGroup()
                                .addComponent(jLabel11)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(txtNombreHabilidad, javax.swing.GroupLayout.PREFERRED_SIZE, 160, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(41, 41, 41)
                                .addComponent(jLabel12)
                                .addGap(18, 18, 18)
                                .addComponent(txtCantidadUsos, javax.swing.GroupLayout.PREFERRED_SIZE, 80, javax.swing.GroupLayout.PREFERRED_SIZE)))
                        .addGap(0, 0, Short.MAX_VALUE))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, pnlFichaLayout.createSequentialGroup()
                        .addGroup(pnlFichaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addGroup(pnlFichaLayout.createSequentialGroup()
                                .addComponent(jLabel13)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(slpDescripcion))
                            .addGroup(pnlFichaLayout.createSequentialGroup()
                                .addGroup(pnlFichaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addGroup(pnlFichaLayout.createSequentialGroup()
                                        .addGroup(pnlFichaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                            .addGroup(pnlFichaLayout.createSequentialGroup()
                                                .addComponent(jLabel8)
                                                .addGap(18, 18, 18)
                                                .addComponent(txtBuscarAgente, javax.swing.GroupLayout.PREFERRED_SIZE, 120, javax.swing.GroupLayout.PREFERRED_SIZE))
                                            .addGroup(pnlFichaLayout.createSequentialGroup()
                                                .addGroup(pnlFichaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                                    .addComponent(jLabel5)
                                                    .addComponent(jLabel4)
                                                    .addComponent(jLabel3)
                                                    .addComponent(jLabel1)
                                                    .addComponent(jLabel2))
                                                .addGap(18, 18, 18)
                                                .addGroup(pnlFichaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                                    .addComponent(txtApodo, javax.swing.GroupLayout.PREFERRED_SIZE, 100, javax.swing.GroupLayout.PREFERRED_SIZE)
                                                    .addComponent(txtNombre, javax.swing.GroupLayout.PREFERRED_SIZE, 100, javax.swing.GroupLayout.PREFERRED_SIZE)
                                                    .addComponent(txtEdad, javax.swing.GroupLayout.PREFERRED_SIZE, 100, javax.swing.GroupLayout.PREFERRED_SIZE)
                                                    .addComponent(txtEscuadron, javax.swing.GroupLayout.PREFERRED_SIZE, 100, javax.swing.GroupLayout.PREFERRED_SIZE)
                                                    .addComponent(txtOrganizacion, javax.swing.GroupLayout.PREFERRED_SIZE, 100, javax.swing.GroupLayout.PREFERRED_SIZE)))
                                            .addGroup(pnlFichaLayout.createSequentialGroup()
                                                .addGroup(pnlFichaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                                    .addComponent(jLabel6)
                                                    .addComponent(jLabel7))
                                                .addGap(18, 18, 18)
                                                .addGroup(pnlFichaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                                    .addComponent(txtRol, javax.swing.GroupLayout.PREFERRED_SIZE, 100, javax.swing.GroupLayout.PREFERRED_SIZE)
                                                    .addComponent(txtNacionalidad, javax.swing.GroupLayout.PREFERRED_SIZE, 100, javax.swing.GroupLayout.PREFERRED_SIZE))))
                                        .addGroup(pnlFichaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                            .addGroup(pnlFichaLayout.createSequentialGroup()
                                                .addGap(9, 9, 9)
                                                .addGroup(pnlFichaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                                    .addComponent(jLabel15)
                                                    .addComponent(jLabel16)
                                                    .addComponent(jLabel17)
                                                    .addComponent(jLabel18)
                                                    .addGroup(pnlFichaLayout.createSequentialGroup()
                                                        .addComponent(jLabel20)
                                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                                        .addComponent(txtTiempo))
                                                    .addGroup(pnlFichaLayout.createSequentialGroup()
                                                        .addComponent(jLabel19)
                                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                                        .addComponent(txtVelocidad, javax.swing.GroupLayout.PREFERRED_SIZE, 89, javax.swing.GroupLayout.PREFERRED_SIZE))))
                                            .addGroup(pnlFichaLayout.createSequentialGroup()
                                                .addGap(99, 99, 99)
                                                .addGroup(pnlFichaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                                    .addComponent(txtBuscarArma, javax.swing.GroupLayout.DEFAULT_SIZE, 90, Short.MAX_VALUE)
                                                    .addComponent(txtDestruccion, javax.swing.GroupLayout.DEFAULT_SIZE, 75, Short.MAX_VALUE)
                                                    .addComponent(txtControl)
                                                    .addComponent(txtTipo)
                                                    .addComponent(txtNombreArma)))))
                                    .addGroup(pnlFichaLayout.createSequentialGroup()
                                        .addGap(243, 243, 243)
                                        .addComponent(jLabel9)))
                                .addGroup(pnlFichaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addGroup(pnlFichaLayout.createSequentialGroup()
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                        .addComponent(btnCargar, javax.swing.GroupLayout.PREFERRED_SIZE, 90, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addGap(31, 31, 31))
                                    .addGroup(pnlFichaLayout.createSequentialGroup()
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                        .addGroup(pnlFichaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                            .addGroup(pnlFichaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                                                .addGroup(javax.swing.GroupLayout.Alignment.LEADING, pnlFichaLayout.createSequentialGroup()
                                                    .addComponent(jLabel22)
                                                    .addGap(4, 4, 4)
                                                    .addComponent(txtMunicion, javax.swing.GroupLayout.DEFAULT_SIZE, 80, Short.MAX_VALUE))
                                                .addGroup(javax.swing.GroupLayout.Alignment.LEADING, pnlFichaLayout.createSequentialGroup()
                                                    .addGroup(pnlFichaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                                        .addComponent(jLabel24)
                                                        .addComponent(jLabel21))
                                                    .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                                    .addGroup(pnlFichaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                                        .addComponent(txtDanno, javax.swing.GroupLayout.DEFAULT_SIZE, 80, Short.MAX_VALUE)
                                                        .addComponent(txtCadencia))))
                                            .addGroup(pnlFichaLayout.createSequentialGroup()
                                                .addComponent(jLabel23)
                                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                                .addComponent(txtCapacidad, javax.swing.GroupLayout.PREFERRED_SIZE, 75, javax.swing.GroupLayout.PREFERRED_SIZE)))))))
                        .addGap(25, 25, 25))))
            .addGroup(pnlFichaLayout.createSequentialGroup()
                .addGap(296, 296, 296)
                .addComponent(jLabel14)
                .addGap(0, 0, Short.MAX_VALUE))
        );
        pnlFichaLayout.setVerticalGroup(
            pnlFichaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlFichaLayout.createSequentialGroup()
                .addGap(22, 22, 22)
                .addComponent(jLabel14)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(pnlFichaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel8)
                    .addComponent(txtBuscarAgente, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel9)
                    .addComponent(txtBuscarArma, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnCargar, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(pnlFichaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel10)
                    .addComponent(txtBuscarHabilidad, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(36, 36, 36)
                .addGroup(pnlFichaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel2)
                    .addComponent(txtApodo, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(txtNombreArma, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel15)
                    .addComponent(txtDanno, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel21))
                .addGap(18, 18, 18)
                .addGroup(pnlFichaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel1)
                    .addComponent(txtNombre, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(txtTipo, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel16)
                    .addComponent(txtCadencia, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel24))
                .addGap(18, 18, 18)
                .addGroup(pnlFichaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel3)
                    .addComponent(txtEdad, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(txtDestruccion, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel17)
                    .addComponent(txtMunicion, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel22))
                .addGap(18, 18, 18)
                .addGroup(pnlFichaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel4)
                    .addComponent(txtEscuadron, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(txtControl, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel18)
                    .addComponent(txtCapacidad, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel23))
                .addGap(18, 18, 18)
                .addGroup(pnlFichaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel5)
                    .addComponent(txtOrganizacion, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(txtVelocidad, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel19))
                .addGap(18, 18, 18)
                .addGroup(pnlFichaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel6)
                    .addComponent(txtNacionalidad, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(txtTiempo, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel20))
                .addGap(18, 18, 18)
                .addGroup(pnlFichaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel7)
                    .addComponent(txtRol, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(38, 38, 38)
                .addGroup(pnlFichaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel11)
                    .addComponent(txtNombreHabilidad, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel12)
                    .addComponent(txtCantidadUsos, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(26, 26, 26)
                .addGroup(pnlFichaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel13)
                    .addComponent(slpDescripcion, javax.swing.GroupLayout.PREFERRED_SIZE, 62, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(54, Short.MAX_VALUE))
        );

        btnAtras.setBackground(new java.awt.Color(0, 0, 0));
        btnAtras.setFont(new java.awt.Font("Calibri", 1, 18)); // NOI18N
        btnAtras.setForeground(new java.awt.Color(255, 255, 255));
        btnAtras.setText("Atras");
        btnAtras.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnAtrasActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(btnAtras, javax.swing.GroupLayout.PREFERRED_SIZE, 150, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(1044, Short.MAX_VALUE))
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(pnlFicha, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(285, 285, 285))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap(61, Short.MAX_VALUE)
                .addComponent(pnlFicha, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(32, 32, 32)
                .addComponent(btnAtras, javax.swing.GroupLayout.PREFERRED_SIZE, 70, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap())
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void txtBuscarAgenteActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtBuscarAgenteActionPerformed
        
    }//GEN-LAST:event_txtBuscarAgenteActionPerformed

    private void txtNombreActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtNombreActionPerformed
        
    }//GEN-LAST:event_txtNombreActionPerformed

    private void btnCargarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnCargarActionPerformed

        String apodo, nombreH, nombreA;
        Usuario usuario = new Usuario();
        Habilidad habilidad = new Habilidad();
        Arma arma = new Arma();
        Registro rg = new Registro();
        try {
            apodo = this.txtBuscarAgente.getText().trim();
            if (apodo.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Por favor, ingresa el apodo del agente.", "Validación", JOptionPane.WARNING_MESSAGE);
                this.txtBuscarAgente.requestFocus(); 
                return;
            }
            nombreH = this.txtBuscarHabilidad.getText().trim();
            if (nombreH.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Por favor, ingresa el nombre de la Habilidad.", "Validación", JOptionPane.WARNING_MESSAGE);
                this.txtBuscarHabilidad.requestFocus();
                return;
            }
            nombreA = this.txtBuscarArma.getText().trim();
            if (nombreA.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Por favor, ingresa el nombre del arma.", "Validación", JOptionPane.WARNING_MESSAGE);
                this.txtBuscarArma.requestFocus();
                return;
            }
            usuario = rg.buscarUsuario(apodo);
            if (usuario != null && usuario.getApodo() != null) {
                this.txtBuscarAgente.setEnabled(true);
                this.btnCargar.setEnabled(true);
                this.txtApodo.setText(usuario.getApodo());
                this.txtNombre.setText(usuario.getNombreCompleto());
                this.txtEdad.setText(String.valueOf((int) usuario.getEdad()));
                this.txtEscuadron.setText(usuario.getEscuadron());
                this.txtOrganizacion.setText(usuario.getOrganizacion());
                this.txtNacionalidad.setText(usuario.getNacionalidad());
                this.txtRol.setText(usuario.getCategoria());
                this.txtApodo.setEnabled(false);
                this.txtNombre.setEnabled(false);
                this.txtEdad.setEnabled(false);
                this.txtEscuadron.setEnabled(false);
                this.txtOrganizacion.setEnabled(false);
                this.txtNacionalidad.setEnabled(false);
                this.txtRol.setEnabled(false);
            } else {
                JOptionPane.showMessageDialog(this, "El Agente no existe", "Validación", JOptionPane.WARNING_MESSAGE);
                this.txtBuscarAgente.requestFocus();
                return;
            }
            habilidad = rg.buscarHabilidad(nombreH);
            if (habilidad != null && habilidad.getNombreHabilidad() != null) {
                this.txtBuscarHabilidad.setEnabled(true);
                this.txtNombreHabilidad.setText(habilidad.getNombreHabilidad());
                this.txaDescripcion.setText(habilidad.getDescripcion());
                this.txtCantidadUsos.setText(String.valueOf((int) habilidad.getCantidadUsable()));
                this.txtNombreHabilidad.setEnabled(false);
                this.txaDescripcion.setEnabled(false);
                this.txtCantidadUsos.setEnabled(false);
            } else {
                JOptionPane.showMessageDialog(this, "La habilidad no existe", "Validación", JOptionPane.WARNING_MESSAGE);
                this.txtBuscarHabilidad.requestFocus();
                return;
            }
            arma = rg.buscarArma(nombreA);
            if (arma != null && arma.getNombre() != null) {
                this.txtBuscarArma.setEnabled(true);
                this.txtNombreArma.setText(arma.getNombre());
                this.txtTipo.setText(arma.getTipo());
                this.txtDestruccion.setText(arma.getDestruccion());
                this.txtControl.setText(arma.getControl());
                this.txtDanno.setText(String.valueOf(arma.getDanno()));
                this.txtCadencia.setText(String.valueOf(arma.getCadencia()));
                this.txtMunicion.setText(String.valueOf(arma.getMunicion()));
                this.txtCapacidad.setText(String.valueOf(arma.getCapacidadMax()));
                this.txtVelocidad.setText(String.valueOf(arma.getVelocidadRecarga()));
                this.txtTiempo.setText(String.valueOf(arma.getTiempoApuntado()));
                
                this.txtNombreArma.setEnabled(false);
                this.txtTipo.setEnabled(false);
                this.txtDestruccion.setEnabled(false);
                this.txtControl.setEnabled(false);
                this.txtDanno.setEnabled(false);
                this.txtCadencia.setEnabled(false);
                this.txtMunicion.setEnabled(false);
                this.txtCapacidad.setEnabled(false);
                this.txtVelocidad.setEnabled(false);
                this.txtTiempo.setEnabled(false);
            } else {
                JOptionPane.showMessageDialog(this, "La Arma no existe", "Validación", JOptionPane.WARNING_MESSAGE);
                this.txtBuscarArma.requestFocus();
                return;
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Hubo un error al buscar los datos", "Validación", JOptionPane.WARNING_MESSAGE);
            e.printStackTrace();
            this.btnCargar.requestFocus();
        }

    }//GEN-LAST:event_btnCargarActionPerformed

    private void btnAtrasActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAtrasActionPerformed
        this.setVisible(false);
    }//GEN-LAST:event_btnAtrasActionPerformed

    private void txtControlActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtControlActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtControlActionPerformed

    private void txtNombreArmaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtNombreArmaActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtNombreArmaActionPerformed

    private void txtCadenciaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtCadenciaActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtCadenciaActionPerformed

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnAtras;
    private javax.swing.JButton btnCargar;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel10;
    private javax.swing.JLabel jLabel11;
    private javax.swing.JLabel jLabel12;
    private javax.swing.JLabel jLabel13;
    private javax.swing.JLabel jLabel14;
    private javax.swing.JLabel jLabel15;
    private javax.swing.JLabel jLabel16;
    private javax.swing.JLabel jLabel17;
    private javax.swing.JLabel jLabel18;
    private javax.swing.JLabel jLabel19;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel20;
    private javax.swing.JLabel jLabel21;
    private javax.swing.JLabel jLabel22;
    private javax.swing.JLabel jLabel23;
    private javax.swing.JLabel jLabel24;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JPanel pnlFicha;
    private javax.swing.JScrollPane slpDescripcion;
    private javax.swing.JTextArea txaDescripcion;
    private javax.swing.JTextField txtApodo;
    private javax.swing.JTextField txtBuscarAgente;
    private javax.swing.JTextField txtBuscarArma;
    private javax.swing.JTextField txtBuscarHabilidad;
    private javax.swing.JTextField txtCadencia;
    private javax.swing.JTextField txtCantidadUsos;
    private javax.swing.JTextField txtCapacidad;
    private javax.swing.JTextField txtControl;
    private javax.swing.JTextField txtDanno;
    private javax.swing.JTextField txtDestruccion;
    private javax.swing.JTextField txtEdad;
    private javax.swing.JTextField txtEscuadron;
    private javax.swing.JTextField txtMunicion;
    private javax.swing.JTextField txtNacionalidad;
    private javax.swing.JTextField txtNombre;
    private javax.swing.JTextField txtNombreArma;
    private javax.swing.JTextField txtNombreHabilidad;
    private javax.swing.JTextField txtOrganizacion;
    private javax.swing.JTextField txtRol;
    private javax.swing.JTextField txtTiempo;
    private javax.swing.JTextField txtTipo;
    private javax.swing.JTextField txtVelocidad;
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
