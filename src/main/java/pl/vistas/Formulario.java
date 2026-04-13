package pl.vistas;

import pl.controladores.Controlador;
import pl.modelos.Modelo;

public class Formulario extends javax.swing.JFrame {
    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(Formulario.class.getName());

   public Formulario() { 
        initComponents(); 
        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE); // No cierra toda la app
   }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        paFondo = new javax.swing.JPanel();
        lbFormulario = new javax.swing.JLabel();
        lbIdentf = new javax.swing.JLabel();
        tfIdentf = new javax.swing.JTextField();
        lbNombres = new javax.swing.JLabel();
        tfNombres = new javax.swing.JTextField();
        lbApellidos = new javax.swing.JLabel();
        tfApellidos = new javax.swing.JTextField();
        lbSexo = new javax.swing.JLabel();
        cbSexo = new javax.swing.JComboBox<>();
        lbContrasenya = new javax.swing.JLabel();
        pfContrasenya = new javax.swing.JPasswordField();
        buVerContrasenya = new javax.swing.JButton();
        buCancelar = new javax.swing.JButton();
        buLimpiar = new javax.swing.JButton();
        buGuardar = new javax.swing.JButton();
        spEstado = new javax.swing.JScrollPane();
        taEstado = new javax.swing.JTextArea();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setBackground(new java.awt.Color(0, 0, 0));

        paFondo.setBackground(new java.awt.Color(0, 0, 0));

        lbFormulario.setBackground(new java.awt.Color(0, 0, 0));
        lbFormulario.setFont(new java.awt.Font("Bahnschrift", 0, 20)); // NOI18N
        lbFormulario.setForeground(new java.awt.Color(204, 0, 204));
        lbFormulario.setText("REGISTRO DE PERSONAS");

        lbIdentf.setBackground(new java.awt.Color(0, 0, 0));
        lbIdentf.setFont(new java.awt.Font("Bahnschrift", 0, 20)); // NOI18N
        lbIdentf.setForeground(new java.awt.Color(255, 255, 255));
        lbIdentf.setText("Identificación");

        tfIdentf.setBackground(new java.awt.Color(51, 51, 51));
        tfIdentf.setFont(new java.awt.Font("Bahnschrift", 0, 20)); // NOI18N
        tfIdentf.setForeground(new java.awt.Color(255, 255, 255));

        lbNombres.setBackground(new java.awt.Color(0, 0, 0));
        lbNombres.setFont(new java.awt.Font("Bahnschrift", 0, 20)); // NOI18N
        lbNombres.setForeground(new java.awt.Color(255, 255, 255));
        lbNombres.setText("Nombres");

        tfNombres.setBackground(new java.awt.Color(51, 51, 51));
        tfNombres.setFont(new java.awt.Font("Bahnschrift", 0, 20)); // NOI18N
        tfNombres.setForeground(new java.awt.Color(255, 255, 255));

        lbApellidos.setBackground(new java.awt.Color(0, 0, 0));
        lbApellidos.setFont(new java.awt.Font("Bahnschrift", 0, 20)); // NOI18N
        lbApellidos.setForeground(new java.awt.Color(255, 255, 255));
        lbApellidos.setText("Apellidos");

        tfApellidos.setBackground(new java.awt.Color(51, 51, 51));
        tfApellidos.setFont(new java.awt.Font("Bahnschrift", 0, 20)); // NOI18N
        tfApellidos.setForeground(new java.awt.Color(255, 255, 255));

        lbSexo.setBackground(new java.awt.Color(0, 0, 0));
        lbSexo.setFont(new java.awt.Font("Bahnschrift", 0, 20)); // NOI18N
        lbSexo.setForeground(new java.awt.Color(255, 255, 255));
        lbSexo.setText("Sexo");

        cbSexo.setBackground(new java.awt.Color(51, 51, 51));
        cbSexo.setFont(new java.awt.Font("Bahnschrift", 0, 20)); // NOI18N
        cbSexo.setForeground(new java.awt.Color(255, 255, 255));
        cbSexo.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Femenino", "Masculino", "Desconocido" }));
        cbSexo.setSelectedIndex(2);

        lbContrasenya.setBackground(new java.awt.Color(0, 0, 0));
        lbContrasenya.setFont(new java.awt.Font("Bahnschrift", 0, 20)); // NOI18N
        lbContrasenya.setForeground(new java.awt.Color(255, 255, 255));
        lbContrasenya.setText("Contraseña");

        pfContrasenya.setBackground(new java.awt.Color(51, 51, 51));
        pfContrasenya.setFont(new java.awt.Font("Segoe UI", 0, 20)); // NOI18N
        pfContrasenya.setForeground(new java.awt.Color(255, 255, 255));

        buVerContrasenya.setBackground(new java.awt.Color(0, 0, 0));
        buVerContrasenya.setForeground(new java.awt.Color(0, 255, 255));
        buVerContrasenya.setText("👁‍");
        buVerContrasenya.setBorder(javax.swing.BorderFactory.createEtchedBorder());
        buVerContrasenya.addActionListener(this::buVerContrasenyaActionPerformed);

        buCancelar.setBackground(new java.awt.Color(255, 0, 0));
        buCancelar.setFont(new java.awt.Font("Bahnschrift", 0, 20)); // NOI18N
        buCancelar.setForeground(new java.awt.Color(255, 255, 255));
        buCancelar.setText("CANCELAR");
        buCancelar.addActionListener(this::buCancelarActionPerformed);

        buLimpiar.setBackground(new java.awt.Color(255, 255, 0));
        buLimpiar.setFont(new java.awt.Font("Bahnschrift", 0, 20)); // NOI18N
        buLimpiar.setForeground(new java.awt.Color(0, 0, 0));
        buLimpiar.setText("LIMPIAR");
        buLimpiar.addActionListener(this::buLimpiarActionPerformed);

        buGuardar.setBackground(new java.awt.Color(0, 255, 0));
        buGuardar.setFont(new java.awt.Font("Bahnschrift", 0, 20)); // NOI18N
        buGuardar.setForeground(new java.awt.Color(0, 0, 0));
        buGuardar.setText("GUARDAR");
        buGuardar.addActionListener(this::buGuardarActionPerformed);

        spEstado.setBackground(new java.awt.Color(0, 0, 0));
        spEstado.setForeground(new java.awt.Color(0, 0, 0));

        taEstado.setBackground(new java.awt.Color(51, 51, 51));
        taEstado.setColumns(20);
        taEstado.setFont(new java.awt.Font("Bahnschrift", 0, 20)); // NOI18N
        taEstado.setForeground(new java.awt.Color(255, 255, 255));
        taEstado.setRows(3);
        spEstado.setViewportView(taEstado);

        javax.swing.GroupLayout paFondoLayout = new javax.swing.GroupLayout(paFondo);
        paFondo.setLayout(paFondoLayout);
        paFondoLayout.setHorizontalGroup(
            paFondoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(paFondoLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(paFondoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(paFondoLayout.createSequentialGroup()
                        .addComponent(lbNombres)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(tfNombres, javax.swing.GroupLayout.PREFERRED_SIZE, 200, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(paFondoLayout.createSequentialGroup()
                        .addComponent(lbApellidos)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(tfApellidos, javax.swing.GroupLayout.PREFERRED_SIZE, 200, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(paFondoLayout.createSequentialGroup()
                        .addComponent(lbIdentf)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(tfIdentf, javax.swing.GroupLayout.PREFERRED_SIZE, 200, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, paFondoLayout.createSequentialGroup()
                        .addGroup(paFondoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(buCancelar, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addGroup(paFondoLayout.createSequentialGroup()
                                .addGroup(paFondoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(lbSexo)
                                    .addComponent(lbContrasenya))
                                .addGap(0, 0, Short.MAX_VALUE)))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(paFondoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, paFondoLayout.createSequentialGroup()
                                .addComponent(buLimpiar, javax.swing.GroupLayout.DEFAULT_SIZE, 118, Short.MAX_VALUE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(buGuardar, javax.swing.GroupLayout.DEFAULT_SIZE, 132, Short.MAX_VALUE))
                            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, paFondoLayout.createSequentialGroup()
                                .addGap(0, 0, Short.MAX_VALUE)
                                .addGroup(paFondoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addGroup(paFondoLayout.createSequentialGroup()
                                        .addComponent(pfContrasenya, javax.swing.GroupLayout.PREFERRED_SIZE, 170, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                        .addComponent(buVerContrasenya))
                                    .addComponent(cbSexo, javax.swing.GroupLayout.PREFERRED_SIZE, 200, javax.swing.GroupLayout.PREFERRED_SIZE)))))
                    .addComponent(spEstado))
                .addContainerGap())
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, paFondoLayout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(lbFormulario)
                .addGap(89, 89, 89))
        );
        paFondoLayout.setVerticalGroup(
            paFondoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(paFondoLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(lbFormulario)
                .addGap(18, 18, 18)
                .addGroup(paFondoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lbIdentf)
                    .addComponent(tfIdentf, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(paFondoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lbNombres)
                    .addComponent(tfNombres, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(paFondoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lbApellidos)
                    .addComponent(tfApellidos, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(paFondoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lbSexo)
                    .addComponent(cbSexo, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(paFondoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lbContrasenya)
                    .addComponent(pfContrasenya, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(buVerContrasenya))
                .addGap(18, 18, 18)
                .addGroup(paFondoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(buCancelar)
                    .addComponent(buGuardar)
                    .addComponent(buLimpiar))
                .addGap(18, 18, 18)
                .addComponent(spEstado, javax.swing.GroupLayout.DEFAULT_SIZE, 105, Short.MAX_VALUE)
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
            .addComponent(paFondo, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void buVerContrasenyaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_buVerContrasenyaActionPerformed
        if (pfContrasenya.getEchoChar() != (char) 0) {
            pfContrasenya.setEchoChar((char) 0);
        } else {
            pfContrasenya.setEchoChar('•'); 
        }
    }//GEN-LAST:event_buVerContrasenyaActionPerformed

    private void buGuardarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_buGuardarActionPerformed
        try {
               int idx = cbSexo.getSelectedIndex(); // Captura el 0, 1 o 2
               String txt = cbSexo.getSelectedItem().toString();

               Modelo nuevo = new Modelo(
                   tfIdentf.getText(), 
                   tfNombres.getText(), 
                   tfApellidos.getText(), 
                   idx, txt, 
                   new String(pfContrasenya.getPassword())
               );

               Controlador con = new Controlador();
               if (con.registrar(nuevo)) {
                   taEstado.append("Guardado exitoso.\n");
                   limpiarCampos();
               }
           } catch (Exception e) {
               taEstado.append("Error: " + e.getMessage() + "\n");
           }
       }

       // Este método DEBE estar dentro de la clase Formulario
       private void limpiarCampos() {
           tfIdentf.setText("");
           tfNombres.setText("");
           tfApellidos.setText("");
           cbSexo.setSelectedIndex(2);
           pfContrasenya.setText("");
    }//GEN-LAST:event_buGuardarActionPerformed

    private void buLimpiarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_buLimpiarActionPerformed
        tfIdentf.setText("");
        tfNombres.setText("");
        tfApellidos.setText("");
        cbSexo.setSelectedIndex(2);
        pfContrasenya.setText("");
        taEstado.setText("");

        tfIdentf.requestFocus(); // Coloca el cursor en el primer campo.
    }//GEN-LAST:event_buLimpiarActionPerformed

    private void buCancelarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_buCancelarActionPerformed
        this.dispose(); 
        System.out.println("Registro cancelado por el usuario."); // Para limpiar el log.
    }//GEN-LAST:event_buCancelarActionPerformed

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
        java.awt.EventQueue.invokeLater(() -> new Formulario().setVisible(true));
    }
    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton buCancelar;
    private javax.swing.JButton buGuardar;
    private javax.swing.JButton buLimpiar;
    private javax.swing.JButton buVerContrasenya;
    private javax.swing.JComboBox<String> cbSexo;
    private javax.swing.JLabel lbApellidos;
    private javax.swing.JLabel lbContrasenya;
    private javax.swing.JLabel lbFormulario;
    private javax.swing.JLabel lbIdentf;
    private javax.swing.JLabel lbNombres;
    private javax.swing.JLabel lbSexo;
    private javax.swing.JPanel paFondo;
    private javax.swing.JPasswordField pfContrasenya;
    private javax.swing.JScrollPane spEstado;
    private javax.swing.JTextArea taEstado;
    private javax.swing.JTextField tfApellidos;
    private javax.swing.JTextField tfIdentf;
    private javax.swing.JTextField tfNombres;
    // End of variables declaration//GEN-END:variables
}