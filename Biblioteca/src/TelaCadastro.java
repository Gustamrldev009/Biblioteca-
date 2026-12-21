
import javax.swing.JOptionPane;
import DAO.LeitorDAO;
import Modelo.Leitor;   
import Factory.ConexaoFactory;
import java.sql.Connection;
import java.sql.SQLException;
import javax.swing.JFrame;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */

/**
 *
 * @author Java
 */
public class TelaCadastro extends javax.swing.JFrame {
    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(TelaCadastro.class.getName());
    private JFrame telaAnterior; // ✅ declaração do telaAnterior
        
    public TelaCadastro() {
        initComponents();
        configurarPlaceholder();
    }
   
    public TelaCadastro(JFrame telaAnterior) {
        initComponents();
        this.telaAnterior = telaAnterior;
        configurarPlaceholder();
    }

    private void configurarPlaceholder() {
        String placeholderCpf = "Seu CPF 123-456-789-99";
        txtcpf.setText(placeholderCpf);
        txtcpf.setForeground(java.awt.Color.GRAY);
        txtcpf.addFocusListener(new java.awt.event.FocusAdapter() {
            @Override
            public void focusGained(java.awt.event.FocusEvent evt) {
                if (txtcpf.getText().equals(placeholderCpf)) {
                    txtcpf.setText("");
                    txtcpf.setForeground(java.awt.Color.BLACK);
                }
            }
            @Override
            public void focusLost(java.awt.event.FocusEvent evt) {
                if (txtcpf.getText().isEmpty()) {
                    txtcpf.setText(placeholderCpf);
                    txtcpf.setForeground(java.awt.Color.GRAY);
                }
            }
        });
    }
   

    
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jLabel8 = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        panel = new javax.swing.JPanel();
        imgBiblioteca = new javax.swing.JLabel();
        LabelNome = new javax.swing.JLabel();
        LabelSenha = new javax.swing.JLabel();
        Labelemail = new javax.swing.JLabel();
        LabelNascimento = new javax.swing.JLabel();
        txtnome = new javax.swing.JTextField();
        txtcelular = new javax.swing.JTextField();
        txtcpf = new javax.swing.JTextField();
        Labelcpf = new javax.swing.JLabel();
        Labelcadastrodeusuario = new javax.swing.JLabel();
        btncadastrar = new javax.swing.JButton();
        btnlogout = new javax.swing.JButton();
        btnsair = new javax.swing.JButton();
        labelrua = new javax.swing.JLabel();
        labelcidade = new javax.swing.JLabel();
        txtrua = new javax.swing.JTextField();
        labelLogin = new javax.swing.JLabel();
        txtcidade = new javax.swing.JTextField();
        txtLogin = new javax.swing.JTextField();
        labeluf = new javax.swing.JLabel();
        labelemail = new javax.swing.JLabel();
        txtemail = new javax.swing.JTextField();
        boxuf = new javax.swing.JComboBox<>();
        btnlimpar = new javax.swing.JButton();
        txtcep = new javax.swing.JTextField();
        labelcep = new javax.swing.JLabel();
        LabelSobrenome = new javax.swing.JLabel();
        txtSobrenome = new javax.swing.JTextField();
        txtSenha = new javax.swing.JTextField();
        jDateNascimento = new com.toedter.calendar.JDateChooser();
        labelbairro1 = new javax.swing.JLabel();
        txtbairro = new javax.swing.JTextField();

        jLabel8.setFont(new java.awt.Font("Segoe UI Light", 1, 24)); // NOI18N
        jLabel8.setText("CPF:");

        jLabel5.setText("jLabel5");

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        panel.setBackground(new java.awt.Color(245, 245, 220));

        imgBiblioteca.setFont(new java.awt.Font("Segoe UI Light", 1, 36)); // NOI18N
        imgBiblioteca.setIcon(new javax.swing.ImageIcon(getClass().getResource("/img/Biblioteca.png"))); // NOI18N

        LabelNome.setFont(new java.awt.Font("Segoe UI Light", 1, 18)); // NOI18N
        LabelNome.setText("Nome:");

        LabelSenha.setFont(new java.awt.Font("Segoe UI Light", 1, 18)); // NOI18N
        LabelSenha.setText("Senha:");

        Labelemail.setFont(new java.awt.Font("Segoe UI Light", 1, 18)); // NOI18N
        Labelemail.setText("Celular:");

        LabelNascimento.setFont(new java.awt.Font("Segoe UI Light", 1, 18)); // NOI18N
        LabelNascimento.setText("Nascimento:");

        txtcpf.addActionListener(this::txtcpfActionPerformed);

        Labelcpf.setFont(new java.awt.Font("Segoe UI Light", 1, 18)); // NOI18N
        Labelcpf.setText("CPF:");

        Labelcadastrodeusuario.setFont(new java.awt.Font("Segoe UI Light", 1, 36)); // NOI18N
        Labelcadastrodeusuario.setText("Cadastro do Usuario");

        btncadastrar.setFont(new java.awt.Font("Segoe UI Light", 1, 18)); // NOI18N
        btncadastrar.setText("Cadastrar");
        btncadastrar.addActionListener(this::btncadastrarActionPerformed);

        btnlogout.setFont(new java.awt.Font("Segoe UI Light", 1, 14)); // NOI18N
        btnlogout.setText("LogOut");
        btnlogout.addActionListener(this::btnlogoutActionPerformed);

        btnsair.setFont(new java.awt.Font("Segoe UI Light", 1, 18)); // NOI18N
        btnsair.setText("Sair");
        btnsair.addActionListener(this::btnsairActionPerformed);

        labelrua.setFont(new java.awt.Font("Segoe UI Light", 1, 24)); // NOI18N
        labelrua.setText("Rua:");

        labelcidade.setFont(new java.awt.Font("Segoe UI Light", 1, 24)); // NOI18N
        labelcidade.setText("Cidade:");

        labelLogin.setFont(new java.awt.Font("Segoe UI Light", 1, 24)); // NOI18N
        labelLogin.setText("Login:");

        txtLogin.addActionListener(this::txtLoginActionPerformed);

        labeluf.setFont(new java.awt.Font("Segoe UI Light", 1, 24)); // NOI18N
        labeluf.setText("UF:");

        labelemail.setFont(new java.awt.Font("Segoe UI Light", 1, 24)); // NOI18N
        labelemail.setText("E-mail:");

        boxuf.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Acre (AC)  ", "Amapá (AP)  ", "Amazonas (AM)  ", "Pará (PA)  ", "Rondônia (RO)  ", "Roraima (RR)  ", "Tocantins (TO)  ", "Alagoas (AL)  ", "Bahia (BA)  ", "Ceará (CE)  ", "Maranhão (MA)  ", "Paraíba (PB)  ", "Pernambuco (PE)  ", "Piauí (PI)  ", "Rio Grande do Norte (RN)  ", "Sergipe (SE)", "Goiás (GO)", "Mato Grosso (MT)", "Mato Grosso do Sul (MS)", "Distrito Federal (DF)", "Região Sudeste", "Espírito Santo (ES)", "Minas Gerais (MG)", "Rio de Janeiro (RJ)", "São Paulo (SP)", "Paraná (PR)", "Rio Grande do Sul (RS)", "Santa Catarina (SC)" }));

        btnlimpar.setFont(new java.awt.Font("Segoe UI Light", 1, 18)); // NOI18N
        btnlimpar.setText("Limpar");
        btnlimpar.addActionListener(this::btnlimparActionPerformed);

        labelcep.setFont(new java.awt.Font("Segoe UI Light", 1, 24)); // NOI18N
        labelcep.setText("CEP:");

        LabelSobrenome.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        LabelSobrenome.setText("Sobrenome:");

        labelbairro1.setFont(new java.awt.Font("Segoe UI Light", 1, 24)); // NOI18N
        labelbairro1.setText("Bairro:");

        txtbairro.addActionListener(this::txtbairroActionPerformed);

        javax.swing.GroupLayout panelLayout = new javax.swing.GroupLayout(panel);
        panel.setLayout(panelLayout);
        panelLayout.setHorizontalGroup(
            panelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(panelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(panelLayout.createSequentialGroup()
                        .addComponent(Labelcadastrodeusuario)
                        .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, panelLayout.createSequentialGroup()
                        .addGroup(panelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(panelLayout.createSequentialGroup()
                                .addGroup(panelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addGroup(panelLayout.createSequentialGroup()
                                        .addGap(38, 38, 38)
                                        .addGroup(panelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                            .addComponent(Labelemail, javax.swing.GroupLayout.Alignment.TRAILING)
                                            .addComponent(Labelcpf, javax.swing.GroupLayout.Alignment.TRAILING)))
                                    .addComponent(LabelSobrenome, javax.swing.GroupLayout.Alignment.TRAILING)
                                    .addComponent(LabelSenha, javax.swing.GroupLayout.Alignment.TRAILING)
                                    .addComponent(LabelNascimento, javax.swing.GroupLayout.Alignment.TRAILING)
                                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, panelLayout.createSequentialGroup()
                                        .addComponent(LabelNome)
                                        .addGap(25, 25, 25)))
                                .addGroup(panelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addGroup(panelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                                        .addGroup(panelLayout.createSequentialGroup()
                                            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                            .addComponent(txtcpf, javax.swing.GroupLayout.PREFERRED_SIZE, 175, javax.swing.GroupLayout.PREFERRED_SIZE))
                                        .addGroup(javax.swing.GroupLayout.Alignment.LEADING, panelLayout.createSequentialGroup()
                                            .addGap(34, 34, 34)
                                            .addComponent(txtcelular, javax.swing.GroupLayout.PREFERRED_SIZE, 175, javax.swing.GroupLayout.PREFERRED_SIZE)))
                                    .addGroup(panelLayout.createSequentialGroup()
                                        .addGap(18, 18, 18)
                                        .addGroup(panelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                            .addComponent(jDateNascimento, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                            .addGroup(panelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                                .addComponent(txtSobrenome)
                                                .addComponent(txtnome)
                                                .addComponent(txtSenha, javax.swing.GroupLayout.PREFERRED_SIZE, 222, javax.swing.GroupLayout.PREFERRED_SIZE)))
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                        .addComponent(imgBiblioteca))))
                            .addGroup(panelLayout.createSequentialGroup()
                                .addGap(36, 36, 36)
                                .addGroup(panelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                                    .addGroup(panelLayout.createSequentialGroup()
                                        .addComponent(labelLogin)
                                        .addGap(18, 18, 18)
                                        .addComponent(txtLogin, javax.swing.GroupLayout.PREFERRED_SIZE, 175, javax.swing.GroupLayout.PREFERRED_SIZE))
                                    .addGroup(panelLayout.createSequentialGroup()
                                        .addGroup(panelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                                            .addComponent(labelemail)
                                            .addComponent(labelrua)
                                            .addComponent(labelcidade))
                                        .addGap(18, 18, 18)
                                        .addGroup(panelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                                            .addComponent(txtcidade, javax.swing.GroupLayout.Alignment.LEADING)
                                            .addComponent(txtrua, javax.swing.GroupLayout.Alignment.LEADING)
                                            .addComponent(txtemail, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.PREFERRED_SIZE, 175, javax.swing.GroupLayout.PREFERRED_SIZE))))))
                        .addGap(25, 25, 25))))
            .addGroup(panelLayout.createSequentialGroup()
                .addGap(17, 17, 17)
                .addGroup(panelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(labelcep)
                    .addComponent(labeluf)
                    .addComponent(labelbairro1)
                    .addComponent(btncadastrar))
                .addGroup(panelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(panelLayout.createSequentialGroup()
                        .addGap(18, 18, 18)
                        .addGroup(panelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                            .addComponent(boxuf, javax.swing.GroupLayout.Alignment.LEADING, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(txtcep)
                            .addComponent(txtbairro, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.PREFERRED_SIZE, 175, javax.swing.GroupLayout.PREFERRED_SIZE)))
                    .addGroup(panelLayout.createSequentialGroup()
                        .addGap(32, 32, 32)
                        .addComponent(btnlogout, javax.swing.GroupLayout.PREFERRED_SIZE, 104, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(34, 34, 34)
                        .addComponent(btnlimpar, javax.swing.GroupLayout.PREFERRED_SIZE, 93, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(27, 27, 27)
                        .addComponent(btnsair, javax.swing.GroupLayout.PREFERRED_SIZE, 87, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        panelLayout.setVerticalGroup(
            panelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(panelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(imgBiblioteca, javax.swing.GroupLayout.PREFERRED_SIZE, 210, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(panelLayout.createSequentialGroup()
                        .addComponent(Labelcadastrodeusuario)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(panelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(LabelNome)
                            .addComponent(txtnome, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(panelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(txtSobrenome, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(LabelSobrenome))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addGroup(panelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(LabelSenha)
                            .addComponent(txtSenha, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addGroup(panelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addComponent(LabelNascimento)
                            .addComponent(jDateNascimento, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addGroup(panelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(Labelemail)
                            .addComponent(txtcelular, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(panelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(Labelcpf)
                            .addComponent(txtcpf, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(panelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(labelemail)
                            .addComponent(txtemail, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addGroup(panelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(txtrua, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(labelrua))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addGroup(panelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(txtcidade, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(labelcidade))))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(panelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(txtLogin, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(labelLogin))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(panelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(txtbairro, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(labelbairro1))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGroup(panelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(txtcep, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(labelcep))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGroup(panelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(labeluf)
                    .addComponent(boxuf, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(panelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnlogout)
                    .addComponent(btncadastrar, javax.swing.GroupLayout.PREFERRED_SIZE, 27, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnlimpar, javax.swing.GroupLayout.PREFERRED_SIZE, 24, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnsair, javax.swing.GroupLayout.PREFERRED_SIZE, 22, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(82, 82, 82))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addComponent(panel, javax.swing.GroupLayout.PREFERRED_SIZE, 599, Short.MAX_VALUE)
                .addContainerGap())
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(panel, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );

        pack();
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    private void txtcpfActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtcpfActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtcpfActionPerformed

    private void btnsairActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnsairActionPerformed
        System.exit(0);
    }//GEN-LAST:event_btnsairActionPerformed

    private void btnlogoutActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnlogoutActionPerformed
    if (telaAnterior != null) {
        telaAnterior.setVisible(true);
    } else {
        new TelaLogin().setVisible(true);
    }
    this.dispose();

    
    }//GEN-LAST:event_btnlogoutActionPerformed

    private void btncadastrarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btncadastrarActionPerformed
    
    Leitor leitor = new Leitor();
leitor.setNome(txtnome.getText());
leitor.setSobrenome(txtSobrenome.getText());
leitor.setLogin(txtLogin.getText());
leitor.setCpf(txtcpf.getText());
leitor.setRua(txtrua.getText());
leitor.setBairro(txtbairro.getText());
leitor.setCidade(txtcidade.getText());
leitor.setUF(boxuf.getSelectedItem().toString());
leitor.setCep(txtcep.getText());
leitor.setCel(txtcelular.getText());
leitor.setDataNascimento(jDateNascimento.getDate().toString());
leitor.setEmail(txtemail.getText());
leitor.setSenha(txtSenha.getText());
LeitorDAO dao = new LeitorDAO();
boolean sucesso = dao.cadastrar(leitor);
if (sucesso) {
    JOptionPane.showMessageDialog(null, "Usuário Cadastrado Com Sucesso!");
    TelaLogin tl = new TelaLogin();
    tl.setVisible(true);
    this.dispose();
            
} else {
    JOptionPane.showMessageDialog(null, "Erro ao cadastrar! Verifique os dados e tente novamente.");
}
    }//GEN-LAST:event_btncadastrarActionPerformed
         
    private void btnlimparActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnlimparActionPerformed
       txtnome.setText("");
    txtSobrenome.setText("");
    txtcpf.setText("");
    txtrua.setText("");
    txtLogin.setText("");
    txtcidade.setText("");
    txtcep.setText("");
    txtcelular.setText("");
    txtemail.setText("");
    txtSenha.setText("");
    jDateNascimento.setDate(null);
    


    }//GEN-LAST:event_btnlimparActionPerformed
public static void main(String args[]) {
    java.awt.EventQueue.invokeLater(() -> new TelaCadastro().setVisible(true));
    }
    private void txtLoginActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtLoginActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtLoginActionPerformed

    private void txtbairroActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtbairroActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtbairroActionPerformed

    /**
     * @param args the command line arguments
     */
   

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLabel LabelNascimento;
    private javax.swing.JLabel LabelNome;
    private javax.swing.JLabel LabelSenha;
    private javax.swing.JLabel LabelSobrenome;
    private javax.swing.JLabel Labelcadastrodeusuario;
    private javax.swing.JLabel Labelcpf;
    private javax.swing.JLabel Labelemail;
    private javax.swing.JComboBox<String> boxuf;
    private javax.swing.JButton btncadastrar;
    private javax.swing.JButton btnlimpar;
    private javax.swing.JButton btnlogout;
    private javax.swing.JButton btnsair;
    private javax.swing.JLabel imgBiblioteca;
    private com.toedter.calendar.JDateChooser jDateNascimento;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JLabel labelLogin;
    private javax.swing.JLabel labelbairro1;
    private javax.swing.JLabel labelcep;
    private javax.swing.JLabel labelcidade;
    private javax.swing.JLabel labelemail;
    private javax.swing.JLabel labelrua;
    private javax.swing.JLabel labeluf;
    private javax.swing.JPanel panel;
    private javax.swing.JTextField txtLogin;
    private javax.swing.JTextField txtSenha;
    private javax.swing.JTextField txtSobrenome;
    private javax.swing.JTextField txtbairro;
    private javax.swing.JTextField txtcelular;
    private javax.swing.JTextField txtcep;
    private javax.swing.JTextField txtcidade;
    private javax.swing.JTextField txtcpf;
    private javax.swing.JTextField txtemail;
    private javax.swing.JTextField txtnome;
    private javax.swing.JTextField txtrua;
    // End of variables declaration//GEN-END:variables

}