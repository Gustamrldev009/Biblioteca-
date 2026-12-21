import DAO.LivroDAO;
import Modelo.Livro;
import java.util.ArrayList;
import java.util.List;
import javax.swing.JOptionPane;

import javax.swing.JFrame;
public class TelaLivros extends javax.swing.JFrame {
    
    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(TelaLivros.class.getName());
private JFrame telaAnterior;
    

public TelaLivros() {
    initComponents();
   }
public TelaLivros(JFrame telaAnterior) {
    initComponents(); 
this.telaAnterior = telaAnterior;
}
   
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        btnpesquisarlivro = new javax.swing.JButton();
        txtlivro = new javax.swing.JTextField();
        jLabel1 = new javax.swing.JLabel();
        boxgeneros = new javax.swing.JComboBox<>();
        labelgenero = new javax.swing.JLabel();
        txtidlivro = new javax.swing.JTextField();
        btnpesquisarid = new javax.swing.JButton();
        btnSair = new javax.swing.JButton();
        btnLogout = new javax.swing.JButton();
        btnpesquisargenero = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jPanel1.setBackground(new java.awt.Color(245, 245, 220));

        btnpesquisarlivro.setFont(new java.awt.Font("Segoe UI Light", 1, 14)); // NOI18N
        btnpesquisarlivro.setText("Pesquisar");
        btnpesquisarlivro.addActionListener(this::btnpesquisarlivroActionPerformed);

        txtlivro.setFont(new java.awt.Font("Segoe UI Light", 1, 14)); // NOI18N
        txtlivro.setText("Digite o Nome do Livro");

        jLabel1.setForeground(new java.awt.Color(0, 79, 93));
        jLabel1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/img/Biblioteca.png"))); // NOI18N

        boxgeneros.setFont(new java.awt.Font("Segoe UI Light", 1, 18)); // NOI18N
        boxgeneros.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Ação", "Administração", "Auto Ajuda", "Aventura", "Biografia", "Ciências", "Comédia", "Contos", "Drama", "Economia", "Fábula", "Fantasia", "Filosofia", "Ficção", "História", "HQs", "Matemática", "Mistério", "Novela", "Policial", "Psicologia", "Romance", "Sátira", "Suspense", "Tecnologia", "Terror", "Thriller" }));
        boxgeneros.addActionListener(this::boxgenerosActionPerformed);

        labelgenero.setFont(new java.awt.Font("Segoe UI Light", 1, 24)); // NOI18N
        labelgenero.setText("Gêneros");

        txtidlivro.setFont(new java.awt.Font("Segoe UI Light", 1, 14)); // NOI18N
        txtidlivro.setText("ID do Livro");

        btnpesquisarid.setFont(new java.awt.Font("Segoe UI Light", 1, 14)); // NOI18N
        btnpesquisarid.setText("Pesquisar");
        btnpesquisarid.addActionListener(this::btnpesquisaridActionPerformed);

        btnSair.setFont(new java.awt.Font("Segoe UI Light", 1, 18)); // NOI18N
        btnSair.setText("Sair");
        btnSair.addActionListener(this::btnSairActionPerformed);

        btnLogout.setFont(new java.awt.Font("Segoe UI Light", 1, 18)); // NOI18N
        btnLogout.setText("LogOut");
        btnLogout.addActionListener(this::btnLogoutActionPerformed);

        btnpesquisargenero.setFont(new java.awt.Font("Segoe UI Light", 1, 14)); // NOI18N
        btnpesquisargenero.setText("Pesquisar");
        btnpesquisargenero.addActionListener(this::btnpesquisargeneroActionPerformed);

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(16, 16, 16)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addComponent(txtlivro, javax.swing.GroupLayout.PREFERRED_SIZE, 192, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(btnpesquisarlivro)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 49, Short.MAX_VALUE)
                        .addComponent(txtidlivro, javax.swing.GroupLayout.PREFERRED_SIZE, 121, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(labelgenero)
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addComponent(boxgeneros, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(btnpesquisargenero)))
                        .addGap(0, 0, Short.MAX_VALUE)))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(btnpesquisarid)
                .addGap(31, 31, 31)
                .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 202, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(22, 22, 22))
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(111, 111, 111)
                .addComponent(btnLogout, javax.swing.GroupLayout.PREFERRED_SIZE, 110, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(btnSair, javax.swing.GroupLayout.PREFERRED_SIZE, 117, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(168, 168, 168))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(14, 14, 14)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(txtlivro, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(btnpesquisarid)
                            .addComponent(txtidlivro, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(btnpesquisarlivro))
                        .addGap(32, 32, 32)
                        .addComponent(labelgenero)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(boxgeneros, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(btnpesquisargenero)))
                    .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 182, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 152, Short.MAX_VALUE)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnLogout)
                    .addComponent(btnSair))
                .addGap(54, 54, 54))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );

        pack();
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    private void btnLogoutActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnLogoutActionPerformed
     telaAnterior.setVisible(true);
     this.dispose();
    }//GEN-LAST:event_btnLogoutActionPerformed

    private void btnSairActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnSairActionPerformed
      System.exit(0);
    }//GEN-LAST:event_btnSairActionPerformed

    private void boxgenerosActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_boxgenerosActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_boxgenerosActionPerformed

    private void btnpesquisarlivroActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnpesquisarlivroActionPerformed
                                                   
    String titulo = txtlivro.getText().trim();

    if (titulo.isEmpty() || titulo.equals("Digite o Nome do Livro")) {
        JOptionPane.showMessageDialog(this, "Digite o nome do livro para pesquisar");
        return;
    }

    LivroDAO dao = new LivroDAO();
    List<Livro> resultado = dao.buscarPorTitulo(titulo);

    if (resultado.isEmpty()) {
        JOptionPane.showMessageDialog(this, "Nenhum livro encontrado com esse título");
        return;
    }

    TelaResultadoLivros tela = new TelaResultadoLivros(resultado, this);
    tela.setVisible(true);
    this.setVisible(false);

    }//GEN-LAST:event_btnpesquisarlivroActionPerformed

    private void btnpesquisaridActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnpesquisaridActionPerformed
        
    String idTexto = txtidlivro.getText().trim();
    if (idTexto.isEmpty() || idTexto.equals("Digite o ID do Livro")) {
        JOptionPane.showMessageDialog(this, "Digite o ID do livro para pesquisar");
        return;
    }
    try {
        int id = Integer.parseInt(idTexto);
        LivroDAO dao = new LivroDAO();
        Livro livro = dao.buscarPorId(id);
        if (livro == null) {
            JOptionPane.showMessageDialog(this, "Nenhum livro encontrado com esse ID");
            return;
        }
        List<Livro> resultado = new ArrayList<>();
        resultado.add(livro);
        TelaResultadoLivros tela = new TelaResultadoLivros(resultado, this);
        tela.setVisible(true);
        this.setVisible(false);
    } catch (NumberFormatException e) {
        JOptionPane.showMessageDialog(this, "Digite apenas números no campo ID!");
    }

    }//GEN-LAST:event_btnpesquisaridActionPerformed

    private void btnpesquisargeneroActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnpesquisargeneroActionPerformed
       
    
    String genero = boxgeneros.getSelectedItem().toString().trim();
    LivroDAO dao = new LivroDAO();
    List<Livro> resultado = dao.buscarPorGenero(genero);
    if (resultado.isEmpty()) {
        JOptionPane.showMessageDialog(this, "Nenhum livro encontrado com esse gênero");
        return;
    }
    TelaResultadoLivros tela = new TelaResultadoLivros(resultado, this);
    tela.setVisible(true);
    this.setVisible(false);


    }//GEN-LAST:event_btnpesquisargeneroActionPerformed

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
        java.awt.EventQueue.invokeLater(() -> new TelaLivros().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JComboBox<String> boxgeneros;
    private javax.swing.JButton btnLogout;
    private javax.swing.JButton btnSair;
    private javax.swing.JButton btnpesquisargenero;
    private javax.swing.JButton btnpesquisarid;
    private javax.swing.JButton btnpesquisarlivro;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JLabel labelgenero;
    private javax.swing.JTextField txtidlivro;
    private javax.swing.JTextField txtlivro;
    // End of variables declaration//GEN-END:variables
}
