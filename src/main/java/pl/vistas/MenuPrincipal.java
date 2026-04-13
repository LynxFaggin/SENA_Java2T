package pl.vistas;

import java.util.List;
import javax.swing.table.DefaultTableModel;
import pl.controladores.Controlador;
import pl.modelos.Modelo;

public class MenuPrincipal extends javax.swing.JFrame {
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(MenuPrincipal.class.getName());
    public MenuPrincipal() { initComponents(); }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        paFondo = new javax.swing.JPanel();
        lbPanel = new javax.swing.JLabel();
        buAgregarUsuario = new javax.swing.JButton();
        buMostrarUsuarios = new javax.swing.JButton();
        spTabla = new javax.swing.JScrollPane();
        jtTabla = new javax.swing.JTable();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        paFondo.setBackground(new java.awt.Color(0, 0, 0));
        paFondo.setForeground(new java.awt.Color(0, 0, 0));

        lbPanel.setBackground(new java.awt.Color(0, 0, 0));
        lbPanel.setFont(new java.awt.Font("Bahnschrift", 0, 20)); // NOI18N
        lbPanel.setForeground(new java.awt.Color(255, 255, 255));
        lbPanel.setText("PANEL DE GESTIÓN DE USUARIOS");

        buAgregarUsuario.setBackground(new java.awt.Color(0, 255, 255));
        buAgregarUsuario.setFont(new java.awt.Font("Bahnschrift", 0, 20)); // NOI18N
        buAgregarUsuario.setForeground(new java.awt.Color(0, 0, 0));
        buAgregarUsuario.setText("AGREGAR USUARIO");
        buAgregarUsuario.addActionListener(this::buAgregarUsuarioActionPerformed);

        buMostrarUsuarios.setBackground(new java.awt.Color(0, 255, 0));
        buMostrarUsuarios.setFont(new java.awt.Font("Bahnschrift", 0, 20)); // NOI18N
        buMostrarUsuarios.setForeground(new java.awt.Color(0, 0, 0));
        buMostrarUsuarios.setText("MOSTRAR USUARIOS");
        buMostrarUsuarios.addActionListener(this::buMostrarUsuariosActionPerformed);

        jtTabla.setBackground(new java.awt.Color(51, 51, 51));
        jtTabla.setFont(new java.awt.Font("Bahnschrift", 0, 10)); // NOI18N
        jtTabla.setForeground(new java.awt.Color(255, 255, 255));
        jtTabla.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null}
            },
            new String [] {
                "Identificación", "Nombres", "Apellidos", "Sexo", "Contraseña"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        jtTabla.setGridColor(new java.awt.Color(51, 51, 51));
        jtTabla.setMaximumSize(new java.awt.Dimension(2147483647, 400));
        jtTabla.setMinimumSize(new java.awt.Dimension(375, 200));
        jtTabla.setSelectionBackground(new java.awt.Color(100, 100, 100));
        jtTabla.setSelectionForeground(new java.awt.Color(0, 255, 255));
        spTabla.setViewportView(jtTabla);

        javax.swing.GroupLayout paFondoLayout = new javax.swing.GroupLayout(paFondo);
        paFondo.setLayout(paFondoLayout);
        paFondoLayout.setHorizontalGroup(
            paFondoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(paFondoLayout.createSequentialGroup()
                .addGroup(paFondoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addGroup(javax.swing.GroupLayout.Alignment.LEADING, paFondoLayout.createSequentialGroup()
                        .addContainerGap()
                        .addComponent(buAgregarUsuario, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addGap(18, 18, 18)
                        .addComponent(buMostrarUsuarios, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                    .addGroup(javax.swing.GroupLayout.Alignment.LEADING, paFondoLayout.createSequentialGroup()
                        .addGap(81, 81, 81)
                        .addComponent(lbPanel, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addGap(72, 72, 72)))
                .addGap(8, 8, 8))
            .addGroup(paFondoLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(spTabla, javax.swing.GroupLayout.PREFERRED_SIZE, 0, Short.MAX_VALUE)
                .addContainerGap())
        );
        paFondoLayout.setVerticalGroup(
            paFondoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(paFondoLayout.createSequentialGroup()
                .addGap(20, 20, 20)
                .addComponent(lbPanel, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGap(18, 18, 18)
                .addGroup(paFondoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(buMostrarUsuarios, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(buAgregarUsuario, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(spTabla, javax.swing.GroupLayout.PREFERRED_SIZE, 200, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap())
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(paFondo, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(paFondo, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void buAgregarUsuarioActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_buAgregarUsuarioActionPerformed
        Formulario elFormulario = new Formulario();
        elFormulario.setLocationRelativeTo(null);
        elFormulario.setVisible(true);
    }//GEN-LAST:event_buAgregarUsuarioActionPerformed

    private void buMostrarUsuariosActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_buMostrarUsuariosActionPerformed
        Controlador con = new Controlador();
                List<Modelo> lista = con.obtenerUsuarios();

                String[] columnas = {"Identificación", "Nombres", "Apellidos", "Sexo", "Hash (SHA-256)"};
                DefaultTableModel dt = new DefaultTableModel(columnas, 0);

                for (Modelo u : lista) {
                    String hashCompleto = u.getContrasenya();
                    String hashRecortado = "";

                    if (hashCompleto != null && hashCompleto.length() > 10) {
                        hashRecortado = hashCompleto.substring(0, 10) + "...";
                    } else {
                        hashRecortado = hashCompleto;
                    }

                    Object[] fila = {
                        u.getIdentificacion(), 
                        u.getNombres(), 
                        u.getApellidos(), 
                        u.getTextoSexo(), // Correcto!
                        hashRecortado
                    };
                    dt.addRow(fila);
                }
                jtTabla.setModel(dt);
    }//GEN-LAST:event_buMostrarUsuariosActionPerformed

    public static void main(String args[]) {
        //<editor-fold defaultstate="collapsed" desc=" Look and feel setting code (optional) ">
        /* If Nimbus (introduced in Java SE 6) is not available, stay with the default look and feel.
         * For details see http://download.oracle.com/javase/tutorial/uiswing/lookandfeel/plaf.html 
         */
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ReflectiveOperationException | javax.swing.UnsupportedLookAndFeelException ex) {
            logger.log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>
        java.awt.EventQueue.invokeLater(() -> new MenuPrincipal().setVisible(true));
    }
    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton buAgregarUsuario;
    private javax.swing.JButton buMostrarUsuarios;
    private javax.swing.JTable jtTabla;
    private javax.swing.JLabel lbPanel;
    private javax.swing.JPanel paFondo;
    private javax.swing.JScrollPane spTabla;
    // End of variables declaration//GEN-END:variables
}
