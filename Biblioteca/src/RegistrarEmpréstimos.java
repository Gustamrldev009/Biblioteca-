
import DAO.EmprestimoDAO;
import DAO.LeitorDAO;
import DAO.LivroDAO;
import java.util.Calendar;
import java.util.Date;
import javax.swing.JOptionPane;
import Modelo.Leitor;
import Modelo.Livro;

public class RegistrarEmpréstimos extends javax.swing.JFrame {
    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(RegistrarEmpréstimos.class.getName());

   
   
 public RegistrarEmpréstimos() {
    initComponents();
    jDatedevolucao.setEnabled(false);
    jDateEmprestimo.addPropertyChangeListener(evt -> automatizacao(evt));
}


    
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        btnsair = new javax.swing.JButton();
        btnregistrar = new javax.swing.JButton();
        btnverificarusuario = new javax.swing.JButton();
        btnverificarlivro = new javax.swing.JButton();
        jLabel4 = new javax.swing.JLabel();
        txtlivro = new javax.swing.JTextField();
        txtusuario = new javax.swing.JTextField();
        jLabelidlivro = new javax.swing.JLabel();
        labelidleitor = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        txtstatus = new javax.swing.JTextField();
        jLabel6 = new javax.swing.JLabel();
        btnlogout = new javax.swing.JButton();
        btnlimpar = new javax.swing.JButton();
        jLabel7 = new javax.swing.JLabel();
        jDateEmprestimo = new com.toedter.calendar.JDateChooser();
        jDatedevolucao = new com.toedter.calendar.JDateChooser();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jPanel1.setBackground(new java.awt.Color(245, 245, 220));

        btnsair.setFont(new java.awt.Font("Segoe UI Light", 1, 14)); // NOI18N
        btnsair.setText("Sair");
        btnsair.addActionListener(this::btnsairActionPerformed);

        btnregistrar.setFont(new java.awt.Font("Segoe UI Light", 1, 14)); // NOI18N
        btnregistrar.setText("Registrar");
        btnregistrar.addActionListener(this::btnregistrarActionPerformed);

        btnverificarusuario.setText("Verificar");
        btnverificarusuario.addActionListener(this::btnverificarusuarioActionPerformed);

        btnverificarlivro.setText("Verificar");
        btnverificarlivro.addActionListener(this::btnverificarlivroActionPerformed);

        jLabel4.setFont(new java.awt.Font("Segoe UI Light", 1, 18)); // NOI18N
        jLabel4.setText("Data de devolução");

        txtlivro.addActionListener(this::txtlivroActionPerformed);

        jLabelidlivro.setFont(new java.awt.Font("Segoe UI Light", 1, 18)); // NOI18N
        jLabelidlivro.setText("IdLivro");

        labelidleitor.setFont(new java.awt.Font("Segoe UI Light", 1, 18)); // NOI18N
        labelidleitor.setText("Idleitor");

        jLabel2.setFont(new java.awt.Font("Segoe UI Light", 1, 20)); // NOI18N
        jLabel2.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel2.setText("Registrar Empréstimos");

        jLabel5.setFont(new java.awt.Font("Segoe UI Light", 1, 18)); // NOI18N
        jLabel5.setText("Data de empréstimo");

        jLabel6.setFont(new java.awt.Font("Segoe UI Light", 1, 18)); // NOI18N
        jLabel6.setText("Status do empréstimo");

        btnlogout.setFont(new java.awt.Font("Segoe UI Light", 1, 14)); // NOI18N
        btnlogout.setText("LogOut");
        btnlogout.addActionListener(this::btnlogoutActionPerformed);

        btnlimpar.setFont(new java.awt.Font("Segoe UI Light", 1, 14)); // NOI18N
        btnlimpar.setText("Limpar");
        btnlimpar.addActionListener(this::btnlimparActionPerformed);

        jLabel7.setIcon(new javax.swing.ImageIcon(getClass().getResource("/img/Biblioteca.png"))); // NOI18N
        jLabel7.setText("jLabel7");

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addComponent(btnregistrar)
                                .addGap(37, 37, 37)
                                .addComponent(btnlimpar)
                                .addGap(40, 40, 40)
                                .addComponent(btnlogout)
                                .addGap(49, 49, 49)
                                .addComponent(btnsair))
                            .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                                .addGroup(jPanel1Layout.createSequentialGroup()
                                    .addComponent(jLabel5)
                                    .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                    .addComponent(jDateEmprestimo, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                                .addGroup(jPanel1Layout.createSequentialGroup()
                                    .addComponent(jLabel6)
                                    .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                    .addComponent(txtstatus, javax.swing.GroupLayout.PREFERRED_SIZE, 152, javax.swing.GroupLayout.PREFERRED_SIZE))))
                        .addGap(0, 0, Short.MAX_VALUE))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                .addGroup(jPanel1Layout.createSequentialGroup()
                                    .addGap(83, 83, 83)
                                    .addComponent(jLabel2, javax.swing.GroupLayout.PREFERRED_SIZE, 212, javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addGroup(jPanel1Layout.createSequentialGroup()
                                    .addContainerGap()
                                    .addComponent(jLabelidlivro)
                                    .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                    .addComponent(txtlivro, javax.swing.GroupLayout.PREFERRED_SIZE, 200, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                    .addComponent(btnverificarlivro))
                                .addGroup(jPanel1Layout.createSequentialGroup()
                                    .addContainerGap()
                                    .addComponent(labelidleitor)
                                    .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                    .addComponent(txtusuario, javax.swing.GroupLayout.PREFERRED_SIZE, 200, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addGap(12, 12, 12)
                                    .addComponent(btnverificarusuario)))
                            .addGroup(javax.swing.GroupLayout.Alignment.LEADING, jPanel1Layout.createSequentialGroup()
                                .addContainerGap()
                                .addComponent(jLabel4)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(jDatedevolucao, javax.swing.GroupLayout.PREFERRED_SIZE, 171, javax.swing.GroupLayout.PREFERRED_SIZE)))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 80, Short.MAX_VALUE)
                        .addComponent(jLabel7, javax.swing.GroupLayout.PREFERRED_SIZE, 199, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap())
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addComponent(jLabel2)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                    .addComponent(txtusuario, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(labelidleitor)
                                    .addComponent(btnverificarusuario))
                                .addGap(18, 18, 18)
                                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                    .addComponent(jLabelidlivro)
                                    .addComponent(txtlivro, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(btnverificarlivro)))
                            .addComponent(jLabel7, javax.swing.GroupLayout.PREFERRED_SIZE, 158, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(27, 27, 27)
                        .addComponent(jLabel5))
                    .addComponent(jDateEmprestimo, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(27, 27, 27)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(jLabel4)
                    .addComponent(jDatedevolucao, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 29, Short.MAX_VALUE)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel6)
                    .addComponent(txtstatus, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(50, 50, 50)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnregistrar)
                    .addComponent(btnlimpar)
                    .addComponent(btnlogout)
                    .addComponent(btnsair))
                .addGap(63, 63, 63))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnsairActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnsairActionPerformed
        System.exit(0);
    }//GEN-LAST:event_btnsairActionPerformed

    private void txtlivroActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtlivroActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtlivroActionPerformed

    private void btnlogoutActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnlogoutActionPerformed
TelaInicialBibliotecario tel = new TelaInicialBibliotecario();
    tel.setVisible(true);
    setVisible(false);


    }//GEN-LAST:event_btnlogoutActionPerformed

    private void btnlimparActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnlimparActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_btnlimparActionPerformed

    private void btnregistrarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnregistrarActionPerformed
        try {
        int idLeitor = Integer.parseInt(txtusuario.getText().trim());
        int idLivro = Integer.parseInt(txtlivro.getText().trim());
        java.util.Date dataEmp = jDateEmprestimo.getDate();
        java.util.Date dataDev = jDatedevolucao.getDate();
        String status = txtstatus.getText().trim();

        if (dataEmp == null || status.isEmpty()) {
            JOptionPane.showMessageDialog(null, "Preencha todos os campos!");
            return;
        }

        EmprestimoDAO dao = new EmprestimoDAO(null);
dao.registrar(idLeitor, idLivro, dataEmp, dataDev, status);
        JOptionPane.showMessageDialog(null, "Empréstimo Registrado com Sucesso!");

    } catch (NumberFormatException e) {
        JOptionPane.showMessageDialog(null, "ID do leitor e livro devem ser números!");
    }

    }//GEN-LAST:event_btnregistrarActionPerformed

    private void automatizacao(java.beans.PropertyChangeEvent evt) {//GEN-FIRST:event_automatizacao
         if ("date".equals(evt.getPropertyName())) {
        Date dataEmprestimo = jDateEmprestimo.getDate();
        if (dataEmprestimo != null) {
            jDatedevolucao.setEnabled(true); // <- habilita aqui
            Calendar cal = Calendar.getInstance();
            cal.setTime(dataEmprestimo);
            cal.add(Calendar.DAY_OF_MONTH, 15);
            jDatedevolucao.setDate(cal.getTime());
        }
    }

    }//GEN-LAST:event_automatizacao

    private void btnverificarusuarioActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnverificarusuarioActionPerformed
       String id = txtusuario.getText().trim();
    if (id.isEmpty()) {
        JOptionPane.showMessageDialog(null, "Digite o ID do leitor!");
        return;
    }
    LeitorDAO dao = new LeitorDAO();
    Leitor l = dao.buscarPorId(Integer.parseInt(id));
    if (l != null) {
        JOptionPane.showMessageDialog(null, "Leitor encontrado: " + l.getNome());
    } else {
        JOptionPane.showMessageDialog(null, "Leitor não encontrado!");
    }

    }//GEN-LAST:event_btnverificarusuarioActionPerformed

    private void btnverificarlivroActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnverificarlivroActionPerformed
        String id = txtlivro.getText().trim();
    if (id.isEmpty()) {
        JOptionPane.showMessageDialog(null, "Digite o ID do livro!");
        return;
    }
    LivroDAO dao = new LivroDAO();
    Livro l = dao.buscarPorId(Integer.parseInt(id));
    if (l != null) {
        JOptionPane.showMessageDialog(null, "Livro encontrado: " + l.getTitulo());
    } else {
        JOptionPane.showMessageDialog(null, "Livro não encontrado!");
    }


    }//GEN-LAST:event_btnverificarlivroActionPerformed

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
        java.awt.EventQueue.invokeLater(() -> new RegistrarEmpréstimos().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnlimpar;
    private javax.swing.JButton btnlogout;
    private javax.swing.JButton btnregistrar;
    private javax.swing.JButton btnsair;
    private javax.swing.JButton btnverificarlivro;
    private javax.swing.JButton btnverificarusuario;
    private com.toedter.calendar.JDateChooser jDateEmprestimo;
    private com.toedter.calendar.JDateChooser jDatedevolucao;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabelidlivro;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JLabel labelidleitor;
    private javax.swing.JTextField txtlivro;
    private javax.swing.JTextField txtstatus;
    private javax.swing.JTextField txtusuario;
    // End of variables declaration//GEN-END:variables
}
