
import java.util.Calendar;
import java.util.Date;
import DAO.EmprestimoDAO;
import Modelo.Emprestimo;
import java.util.List;


public class TelaEmprestimo extends javax.swing.JFrame {
private javax.swing.JFrame telaAnterior;
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(TelaEmprestimo.class.getName());

    public TelaEmprestimo() {
        initComponents();
        
    }
    public TelaEmprestimo(javax.swing.JFrame
            telaAnterior) {
        initComponents();
        btnPesquisarU.addActionListener(this::btnPesquisarUActionPerformed);
        btnPesquisarE.addActionListener(this::btnPesquisarEActionPerformed);
        this.telaAnterior = telaAnterior;
        jDateChooser1.setEnabled(false);  // Data do Empréstimo
    jDateChooser2.setEnabled(false);  // Data da Devolução
    ftxtStatus.setEnabled(false); // Status
                }

    
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jTextField1 = new javax.swing.JTextField();
        jPanel1 = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        txtautor = new javax.swing.JTextField();
        txtautor2 = new javax.swing.JTextField();
        btnPesquisarE = new javax.swing.JButton();
        btnPesquisarU = new javax.swing.JButton();
        btnLogout = new javax.swing.JButton();
        btnSair = new javax.swing.JButton();
        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        ftxtStatus = new javax.swing.JFormattedTextField();
        jDateChooser1 = new com.toedter.calendar.JDateChooser();
        jDateChooser2 = new com.toedter.calendar.JDateChooser();

        jTextField1.setText("jTextField1");

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jPanel1.setBackground(new java.awt.Color(245, 245, 220));

        jLabel1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/img/Biblioteca.png"))); // NOI18N

        txtautor.setFont(new java.awt.Font("Segoe UI Light", 1, 14)); // NOI18N
        txtautor.setText("Digite o Id do Empréstimo");
        txtautor.addActionListener(this::txtautorActionPerformed);

        txtautor2.setFont(new java.awt.Font("Segoe UI Light", 1, 14)); // NOI18N
        txtautor2.setText("Digite o Id do Usuário");
        txtautor2.addActionListener(this::txtautor2ActionPerformed);

        btnPesquisarE.setFont(new java.awt.Font("Segoe UI Light", 1, 14)); // NOI18N
        btnPesquisarE.setText("Pesquisar");
        btnPesquisarE.addActionListener(this::btnPesquisarEActionPerformed);

        btnPesquisarU.setFont(new java.awt.Font("Segoe UI Light", 1, 14)); // NOI18N
        btnPesquisarU.setText("Pesquisar");
        btnPesquisarU.addActionListener(this::btnPesquisarUActionPerformed);

        btnLogout.setFont(new java.awt.Font("Segoe UI Light", 1, 18)); // NOI18N
        btnLogout.setText("LogOut");
        btnLogout.addActionListener(this::btnLogoutActionPerformed);

        btnSair.setFont(new java.awt.Font("Segoe UI Light", 1, 18)); // NOI18N
        btnSair.setText("Sair");
        btnSair.addActionListener(this::btnSairActionPerformed);

        jLabel2.setFont(new java.awt.Font("Segoe UI Light", 1, 18)); // NOI18N
        jLabel2.setText("Data do Empréstimo");

        jLabel3.setFont(new java.awt.Font("Segoe UI Light", 1, 18)); // NOI18N
        jLabel3.setText("Data da Devolução");

        jLabel4.setFont(new java.awt.Font("Segoe UI Light", 1, 18)); // NOI18N
        jLabel4.setText("Status do Empréstimo");

        ftxtStatus.setFormatterFactory(new javax.swing.text.DefaultFormatterFactory(new javax.swing.text.DateFormatter(new java.text.SimpleDateFormat("21/08/2001"))));
        ftxtStatus.addActionListener(this::ftxtStatusActionPerformed);

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addContainerGap()
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addComponent(txtautor, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(btnPesquisarE, javax.swing.GroupLayout.PREFERRED_SIZE, 96, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 211, Short.MAX_VALUE))
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                                    .addComponent(txtautor2, javax.swing.GroupLayout.PREFERRED_SIZE, 180, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(btnLogout, javax.swing.GroupLayout.PREFERRED_SIZE, 109, javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(btnPesquisarU, javax.swing.GroupLayout.PREFERRED_SIZE, 96, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(0, 0, Short.MAX_VALUE))))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(15, 15, 15)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addComponent(jLabel2)
                            .addComponent(jDateChooser1, javax.swing.GroupLayout.PREFERRED_SIZE, 175, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(jLabel3)
                                .addGap(66, 66, 66))
                            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(jDateChooser2, javax.swing.GroupLayout.PREFERRED_SIZE, 178, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))))
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel1)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                        .addComponent(btnSair, javax.swing.GroupLayout.PREFERRED_SIZE, 98, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(129, 129, 129))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addComponent(jLabel4)
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addComponent(ftxtStatus, javax.swing.GroupLayout.PREFERRED_SIZE, 142, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(14, 14, 14)))
                        .addGap(62, 62, 62))))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addContainerGap()
                        .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 182, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(27, 27, 27)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(txtautor, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(btnPesquisarE))
                        .addGap(33, 33, 33)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(txtautor2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(btnPesquisarU))))
                .addGap(32, 32, 32)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addComponent(jLabel3)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jDateChooser2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addComponent(jLabel4)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(ftxtStatus, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addComponent(jLabel2)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(jDateChooser1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 70, Short.MAX_VALUE)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(btnSair)
                            .addComponent(btnLogout))
                        .addGap(49, 49, 49))))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void txtautorActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtautorActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtautorActionPerformed

    private void txtautor2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtautor2ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtautor2ActionPerformed

    private void btnSairActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnSairActionPerformed
       System.exit(0);
    }//GEN-LAST:event_btnSairActionPerformed

    private void btnLogoutActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnLogoutActionPerformed
       if(telaAnterior != null){
           telaAnterior.setVisible(true);
       }
       this.dispose();
    }//GEN-LAST:event_btnLogoutActionPerformed

    private void ftxtStatusActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_ftxtStatusActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_ftxtStatusActionPerformed

    private void btnPesquisarEActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnPesquisarEActionPerformed
        
     String idTexto = txtautor.getText().trim();

    if (idTexto.isEmpty() || idTexto.equals("Digite o Id do Empréstimo")) {
        javax.swing.JOptionPane.showMessageDialog(this, "Digite o ID do empréstimo!");
        return;
    }

    try {
        int id = Integer.parseInt(idTexto);

       EmprestimoDAO dao = new EmprestimoDAO(null);
        Emprestimo emprestimo = dao.buscarPorId(id);

        if (emprestimo != null) {
            jDateChooser1.setDate(emprestimo.getDataEmprestimo());
            jDateChooser2.setDate(emprestimo.getDataDevolucao());

            // Preencher status
            Date hoje = new Date();

            if (emprestimo.getStatusEmprestimo() != null &&
                emprestimo.getStatusEmprestimo().equalsIgnoreCase("Devolvido")) {

                ftxtStatus.setText("Devolvido");

            } else if (emprestimo.getDataDevolucao() != null && hoje.after(emprestimo.getDataDevolucao())) {
                ftxtStatus.setText("Atrasado");
            } else {
                ftxtStatus.setText("Ativo");
            }

        } else {
            javax.swing.JOptionPane.showMessageDialog(this, "Empréstimo não encontrado!");
            limparCamposEmprestimo();
        }

    } catch (NumberFormatException ex) {
        javax.swing.JOptionPane.showMessageDialog(this, "Digite apenas números no ID do empréstimo!");
    } catch (Exception ex) {
        javax.swing.JOptionPane.showMessageDialog(this, "Erro ao pesquisar empréstimo: " + ex.getMessage());
        ex.printStackTrace();
    }


    }//GEN-LAST:event_btnPesquisarEActionPerformed

    private void btnPesquisarUActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnPesquisarUActionPerformed
         String idTexto = txtautor2.getText().trim();

    if (idTexto.isEmpty() || idTexto.equals("Digite o Id do Usuário")) {
        javax.swing.JOptionPane.showMessageDialog(this, "Digite o ID do usuário!");
        return;
    }

    try {
        int idUsuario = Integer.parseInt(idTexto);

      EmprestimoDAO dao = new EmprestimoDAO(null);
        List<Emprestimo> lista = dao.buscarPorIdLeitor(idUsuario);

        if (lista != null && !lista.isEmpty()) {
            Emprestimo emprestimo = lista.get(0); // pega o primeiro empréstimo do usuário

            jDateChooser1.setDate(emprestimo.getDataEmprestimo());
            jDateChooser2.setDate(emprestimo.getDataDevolucao());

            Date hoje = new Date();

            if (emprestimo.getStatusEmprestimo() != null &&
                emprestimo.getStatusEmprestimo().equalsIgnoreCase("Devolvido")) {

                ftxtStatus.setText("Devolvido");

            } else if (emprestimo.getDataDevolucao() != null && hoje.after(emprestimo.getDataDevolucao())) {
                ftxtStatus.setText("Atrasado");
            } else {
                ftxtStatus.setText("Ativo");
            }

        } else {
            javax.swing.JOptionPane.showMessageDialog(this, "Nenhum empréstimo encontrado para esse usuário!");
            limparCamposEmprestimo();
        }

    } catch (NumberFormatException ex) {
        javax.swing.JOptionPane.showMessageDialog(this, "Digite apenas números no ID do usuário!");
    } catch (Exception ex) {
        javax.swing.JOptionPane.showMessageDialog(this, "Erro ao pesquisar usuário: " + ex.getMessage());
        ex.printStackTrace();
    }
    }//GEN-LAST:event_btnPesquisarUActionPerformed
private void limparCamposEmprestimo() {
    jDateChooser1.setDate(null);
    jDateChooser2.setDate(null);
    ftxtStatus.setText("");
}
    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) {
        /* Set the Nimbus look and feel */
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

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(() -> new TelaEmprestimo().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnLogout;
    private javax.swing.JButton btnPesquisarE;
    private javax.swing.JButton btnPesquisarU;
    private javax.swing.JButton btnSair;
    private javax.swing.JFormattedTextField ftxtStatus;
    private com.toedter.calendar.JDateChooser jDateChooser1;
    private com.toedter.calendar.JDateChooser jDateChooser2;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JTextField jTextField1;
    private javax.swing.JTextField txtautor;
    private javax.swing.JTextField txtautor2;
    // End of variables declaration//GEN-END:variables
}
