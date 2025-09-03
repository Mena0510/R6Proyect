
package Vista;

import Controlador.Registro;
import Modelo.Arma;
import java.util.ArrayList;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;
import Modelo.Usuario;
import java.awt.Graphics;
import java.awt.Image;
import javax.swing.ImageIcon;
import javax.swing.JPanel;

public class Mostrar extends javax.swing.JFrame {

    fondoPanel fondo = new fondoPanel();
    Registro rg = new Registro();
    
    public Mostrar() {
        
        this.setContentPane(fondo);
        initComponents();
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        pnlLista = new javax.swing.JPanel();
        jScrollPane1 = new javax.swing.JScrollPane();
        tblListar = new javax.swing.JTable();
        btnCargar = new javax.swing.JButton();
        txtBuscadorAgente = new javax.swing.JTextField();
        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        cbxCategoria = new javax.swing.JComboBox<>();
        jScrollPane2 = new javax.swing.JScrollPane();
        tblListarArma = new javax.swing.JTable();
        btnCargarArma = new javax.swing.JButton();
        jLabel4 = new javax.swing.JLabel();
        txtBuscadorArma = new javax.swing.JTextField();
        jLabel5 = new javax.swing.JLabel();
        cbxTipoArma = new javax.swing.JComboBox<>();
        btnAtras = new javax.swing.JButton();
        lblTitulo = new javax.swing.JLabel();
        lblSubTitulo = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);

        pnlLista.setBackground(new java.awt.Color(0, 0, 0));

        tblListar.setFont(new java.awt.Font("Calibri", 0, 14)); // NOI18N
        tblListar.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Apodo", "Nombre", "Edad", "Nacionalidad", "Escuadron", "Organizacion"
            }
        ));
        tblListar.setCellSelectionEnabled(true);
        jScrollPane1.setViewportView(tblListar);
        tblListar.getColumnModel().getSelectionModel().setSelectionMode(javax.swing.ListSelectionModel.SINGLE_INTERVAL_SELECTION);

        btnCargar.setBackground(new java.awt.Color(0, 0, 0));
        btnCargar.setFont(new java.awt.Font("Calibri", 1, 18)); // NOI18N
        btnCargar.setForeground(new java.awt.Color(255, 255, 255));
        btnCargar.setText("Cargar");
        btnCargar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnCargarActionPerformed(evt);
            }
        });

        jLabel1.setFont(new java.awt.Font("Calibri", 1, 18)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(255, 255, 255));
        jLabel1.setText("BUSCADOR:");

        jLabel2.setForeground(new java.awt.Color(255, 255, 255));
        jLabel2.setText("Buscar Agente por Apodo");

        jLabel3.setForeground(new java.awt.Color(255, 255, 255));
        jLabel3.setText("Buscar Agente por su categoria");

        cbxCategoria.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Todos", "Atacante", "Defensor" }));

        tblListarArma.setFont(new java.awt.Font("Calibri", 0, 14)); // NOI18N
        tblListarArma.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Nombre", "Tipo", "Destruccion", "Control", "Daño", "Cadencia", "Municion", "Capacidad Maxima", "Velocidad de recarga", "Tiempo de apuntado"
            }
        ));
        tblListarArma.setCellSelectionEnabled(true);
        jScrollPane2.setViewportView(tblListarArma);
        tblListarArma.getColumnModel().getSelectionModel().setSelectionMode(javax.swing.ListSelectionModel.SINGLE_INTERVAL_SELECTION);

        btnCargarArma.setBackground(new java.awt.Color(0, 0, 0));
        btnCargarArma.setFont(new java.awt.Font("Calibri", 1, 18)); // NOI18N
        btnCargarArma.setForeground(new java.awt.Color(255, 255, 255));
        btnCargarArma.setText("Cargar");
        btnCargarArma.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnCargarArmaActionPerformed(evt);
            }
        });

        jLabel4.setFont(new java.awt.Font("Calibri", 1, 18)); // NOI18N
        jLabel4.setForeground(new java.awt.Color(255, 255, 255));
        jLabel4.setText("BUSCADOR:");

        jLabel5.setForeground(new java.awt.Color(255, 255, 255));
        jLabel5.setText("Buscar arma por Tipo");

        cbxTipoArma.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Todos", "Fusil de asalto", "Subfusil", "Escopeta", "Pistola", "Francotirador" }));

        javax.swing.GroupLayout pnlListaLayout = new javax.swing.GroupLayout(pnlLista);
        pnlLista.setLayout(pnlListaLayout);
        pnlListaLayout.setHorizontalGroup(
            pnlListaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlListaLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(pnlListaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(pnlListaLayout.createSequentialGroup()
                        .addGroup(pnlListaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel2)
                            .addGroup(pnlListaLayout.createSequentialGroup()
                                .addComponent(jLabel1)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(txtBuscadorAgente, javax.swing.GroupLayout.PREFERRED_SIZE, 215, javax.swing.GroupLayout.PREFERRED_SIZE)))
                        .addGap(24, 24, 24)
                        .addGroup(pnlListaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(pnlListaLayout.createSequentialGroup()
                                .addComponent(jLabel3)
                                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                            .addGroup(pnlListaLayout.createSequentialGroup()
                                .addComponent(cbxCategoria, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 404, Short.MAX_VALUE)
                                .addComponent(btnCargar, javax.swing.GroupLayout.PREFERRED_SIZE, 120, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(31, 31, 31))))
                    .addGroup(pnlListaLayout.createSequentialGroup()
                        .addGroup(pnlListaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jScrollPane1)
                            .addComponent(jScrollPane2))
                        .addContainerGap())
                    .addGroup(pnlListaLayout.createSequentialGroup()
                        .addComponent(jLabel4)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(txtBuscadorArma, javax.swing.GroupLayout.PREFERRED_SIZE, 215, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addGroup(pnlListaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(pnlListaLayout.createSequentialGroup()
                                .addComponent(jLabel5)
                                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                            .addGroup(pnlListaLayout.createSequentialGroup()
                                .addComponent(cbxTipoArma, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(btnCargarArma, javax.swing.GroupLayout.PREFERRED_SIZE, 120, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(31, 31, 31))))))
        );
        pnlListaLayout.setVerticalGroup(
            pnlListaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlListaLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(pnlListaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel2)
                    .addComponent(jLabel3))
                .addGap(17, 17, 17)
                .addGroup(pnlListaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel1)
                    .addComponent(cbxCategoria, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnCargar, javax.swing.GroupLayout.PREFERRED_SIZE, 49, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(txtBuscadorAgente, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 140, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jLabel5)
                .addGap(5, 5, 5)
                .addGroup(pnlListaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnCargarArma, javax.swing.GroupLayout.PREFERRED_SIZE, 50, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel4)
                    .addComponent(txtBuscadorArma, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(cbxTipoArma, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 150, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(29, Short.MAX_VALUE))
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

        lblTitulo.setFont(new java.awt.Font("Calibri", 1, 48)); // NOI18N
        lblTitulo.setForeground(new java.awt.Color(255, 255, 255));
        lblTitulo.setText("REGISTRO");

        lblSubTitulo.setFont(new java.awt.Font("Calibri", 1, 24)); // NOI18N
        lblSubTitulo.setForeground(new java.awt.Color(255, 255, 255));
        lblSubTitulo.setText("AGENTES Y ARMAS");

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(btnAtras, javax.swing.GroupLayout.PREFERRED_SIZE, 150, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
            .addGroup(layout.createSequentialGroup()
                .addGap(498, 498, 498)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lblTitulo)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(6, 6, 6)
                        .addComponent(lblSubTitulo)))
                .addGap(0, 0, Short.MAX_VALUE))
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addContainerGap(114, Short.MAX_VALUE)
                .addComponent(pnlLista, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(109, 109, 109))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addGap(22, 22, 22)
                .addComponent(lblTitulo)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(lblSubTitulo)
                .addGap(18, 18, 18)
                .addComponent(pnlLista, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 69, Short.MAX_VALUE)
                .addComponent(btnAtras, javax.swing.GroupLayout.PREFERRED_SIZE, 70, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap())
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnAtrasActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAtrasActionPerformed
        this.setVisible(false);
    }//GEN-LAST:event_btnAtrasActionPerformed

    private void btnCargarArmaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnCargarArmaActionPerformed
        String nombre, tipo, destruccion, control;
        int danno, cadencia, municion, capacidadMax;
        double velocidadRecarga, tiempoApuntado;
        DefaultTableModel modelo = (DefaultTableModel) this.tblListarArma.getModel();
        modelo.setRowCount(0);
        nombre = this.txtBuscadorArma.getText();
        tipo = (String) cbxTipoArma.getSelectedItem();
        if (tipo == null) {
            JOptionPane.showMessageDialog(this, "Por favor, seleccione un tipo.", "Validación", JOptionPane.WARNING_MESSAGE);
            return;
        }
        if (nombre.isEmpty()) {
            ArrayList<Arma> listaArmas = rg.buscarListaArmas();
            if (listaArmas.isEmpty()) {
                JOptionPane.showMessageDialog(this, "No se encontraron armas", "Aviso", JOptionPane.WARNING_MESSAGE);
                return;
            }
            boolean encontrarArmas = false;
            for (Arma arma : listaArmas) {
                if ("Todos".equalsIgnoreCase(tipo) || (arma.getTipo() != null && arma.getTipo().equalsIgnoreCase(tipo))) {
                    nombre = arma.getNombre();
                    tipo = arma.getTipo();
                    destruccion = arma.getDestruccion();
                    control = arma.getControl();
                    danno = arma.getDanno();
                    cadencia = arma.getCadencia();
                    municion = arma.getMunicion();
                    capacidadMax = arma.getCapacidadMax();
                    velocidadRecarga = arma.getVelocidadRecarga();
                    tiempoApuntado = arma.getTiempoApuntado();
                    modelo.addRow(new Object[]{nombre, tipo, destruccion, control, danno, cadencia, municion, capacidadMax, velocidadRecarga, tiempoApuntado});
                    encontrarArmas = true;
                }
            }
            if (!encontrarArmas) {
                JOptionPane.showMessageDialog(this, "No se encontraron armas con el tipo seleccionado.", "Validación", JOptionPane.WARNING_MESSAGE);
            }
        } else {
            Arma arma = rg.buscarArma(nombre);
            if (arma != null) {
                if ("Todos".equalsIgnoreCase(tipo) || (arma.getTipo() != null && arma.getTipo().equalsIgnoreCase(tipo))) {
                    nombre = arma.getNombre();
                    tipo = arma.getTipo();
                    destruccion = arma.getDestruccion();
                    control = arma.getControl();
                    danno = arma.getDanno();
                    cadencia = arma.getCadencia();
                    municion = arma.getMunicion();
                    capacidadMax = arma.getCapacidadMax();
                    velocidadRecarga = arma.getVelocidadRecarga();
                    tiempoApuntado = arma.getTiempoApuntado();
                    modelo.addRow(new Object[]{nombre, tipo, destruccion, control, danno, cadencia, municion, capacidadMax, velocidadRecarga, tiempoApuntado});
                } else {
                    JOptionPane.showMessageDialog(this, "El arma no pertenece al tipo seleccionado.", "Validación", JOptionPane.WARNING_MESSAGE);
                }
            } else {
                JOptionPane.showMessageDialog(this, "No se encontró el arma con el nombre especificado.", "Aviso", JOptionPane.WARNING_MESSAGE);
                this.btnCargarArma.requestFocus();
                return;
            }
        }
    }//GEN-LAST:event_btnCargarArmaActionPerformed

    private void btnCargarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnCargarActionPerformed
        String nombreCompleto, apodo, organizacion, escuadron, nacionalidad, categoria;
        DefaultTableModel modelo = (DefaultTableModel) this.tblListar.getModel();
        modelo.setRowCount(0);
        apodo = this.txtBuscadorAgente.getText();
        categoria = (String) cbxCategoria.getSelectedItem();
        
        if (categoria == null) {
            JOptionPane.showMessageDialog(this, "Por favor, seleccione una categoría.", "Validación", JOptionPane.WARNING_MESSAGE);
            return;
        }
        if (apodo.isEmpty()) {
            ArrayList<Usuario> listaUsuarios = rg.buscarListaUsuarios();
            if (listaUsuarios.isEmpty()) {
                JOptionPane.showMessageDialog(this, "No se encontraron agentes", "Validación", JOptionPane.WARNING_MESSAGE);
                return;
            }
            boolean EncontrarAgentes = false;
            for (Usuario usuario : listaUsuarios) {
                if ("Todos".equals(categoria) || (usuario.getCategoria() != null && usuario.getCategoria().equalsIgnoreCase(categoria))) {
                    nombreCompleto = usuario.getNombreCompleto();
                    apodo = usuario.getApodo();
                    escuadron = usuario.getEscuadron();
                    organizacion = usuario.getOrganizacion();
                    nacionalidad = usuario.getNacionalidad();
                    modelo.addRow(new Object[]{apodo, nombreCompleto, usuario.getEdad(), nacionalidad, escuadron, organizacion});
                    EncontrarAgentes = true;
                }
            }
            if (!EncontrarAgentes) {
                JOptionPane.showMessageDialog(this, "No se encontraron agentes con la categoría seleccionada.", "Validación", JOptionPane.WARNING_MESSAGE);
            }
        } else {
            Usuario usuario = rg.buscarUsuario(apodo);
            if (usuario != null) {
                if ("Todos".equals(categoria) ||
                    (usuario.getCategoria() != null && usuario.getCategoria().equalsIgnoreCase(categoria))) {
                    nombreCompleto = usuario.getNombreCompleto();
                    escuadron = usuario.getEscuadron();
                    organizacion = usuario.getOrganizacion();
                    nacionalidad = usuario.getNacionalidad();
                    modelo.addRow(new Object[]{usuario.getApodo(), nombreCompleto, usuario.getEdad(), nacionalidad, escuadron, organizacion, categoria});
                } else {
                    JOptionPane.showMessageDialog(this, "El agente no pertenece a la categoría seleccionada.", "Validación", JOptionPane.WARNING_MESSAGE);
                }
            } else {
                JOptionPane.showMessageDialog(this, "El Agente con el apodo ingresado no existe", "Validación", JOptionPane.WARNING_MESSAGE);
                this.btnCargar.requestFocus();
                return;
            }
        }
    }//GEN-LAST:event_btnCargarActionPerformed

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnAtras;
    private javax.swing.JButton btnCargar;
    private javax.swing.JButton btnCargarArma;
    private javax.swing.JComboBox<String> cbxCategoria;
    private javax.swing.JComboBox<String> cbxTipoArma;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JLabel lblSubTitulo;
    private javax.swing.JLabel lblTitulo;
    private javax.swing.JPanel pnlLista;
    private javax.swing.JTable tblListar;
    private javax.swing.JTable tblListarArma;
    private javax.swing.JTextField txtBuscadorAgente;
    private javax.swing.JTextField txtBuscadorArma;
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
