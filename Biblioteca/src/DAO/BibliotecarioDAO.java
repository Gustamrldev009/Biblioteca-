
package DAO;

import Factory.ConexaoFactory;
import Modelo.Bibliotecario;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class BibliotecarioDAO {

    private Connection conn;

    public BibliotecarioDAO(Connection conn) {
        this.conn = conn;
    }

    public void inserir(Bibliotecario bibliotecario) throws SQLException {

        String sql = "INSERT INTO bibliotecario(nome_funcionario, login_funcionario, senha) VALUES (?, ?, ?)";

        PreparedStatement stmt = conn.prepareStatement(sql);

        stmt.setString(1, bibliotecario.getNomeFuncionario());
        stmt.setString(2, bibliotecario.getLoginFuncionario());
        stmt.setString(3, bibliotecario.getSenha());

        stmt.executeUpdate();
        stmt.close();
    }

    public List<Bibliotecario> listar() throws SQLException {

        List<Bibliotecario> lista = new ArrayList<>();

        String sql = "SELECT * FROM bibliotecario";

        PreparedStatement stmt = conn.prepareStatement(sql);
        ResultSet rs = stmt.executeQuery();

        while (rs.next()) {

            Bibliotecario b = new Bibliotecario();

            b.setIdFuncionario(rs.getInt("id_funcionario"));
            b.setNomeFuncionario(rs.getString("nome_funcionario"));
            b.setLoginFuncionario(rs.getString("login_funcionario"));
            b.setSenha(rs.getString("senha"));

            lista.add(b);
        }

        rs.close();
        stmt.close();

        return lista;
    }

    public void excluir(int id) throws SQLException {

        String sql = "DELETE FROM bibliotecario WHERE id_funcionario = ?";

        PreparedStatement stmt = conn.prepareStatement(sql);
        stmt.setInt(1, id);

        stmt.executeUpdate();
        stmt.close();
    }
    public Bibliotecario autenticar(String login, String senha) {
    Bibliotecario bib = null;
    String sql = "SELECT id_funcionario, nome_funcionario, login_funcionario, senha "
               + "FROM bibliotecario WHERE login_funcionario = ? AND senha = ?";
    try (Connection conn = ConexaoFactory.conectar();
         PreparedStatement stmt = conn.prepareStatement(sql)) {
        stmt.setString(1, login);
        stmt.setString(2, senha);
        System.out.println("Tentando login: " + login + " | senha: " + senha);
        try (ResultSet rs = stmt.executeQuery()) {
            if (rs.next()) {
                System.out.println("Bibliotecario encontrado!");
                bib = new Bibliotecario();
                bib.setIdFuncionario(rs.getInt("id_funcionario"));
                bib.setNomeFuncionario(rs.getString("nome_funcionario"));
                bib.setLoginFuncionario(rs.getString("login_funcionario"));
                bib.setSenha(rs.getString("senha"));
            } else {
                System.out.println("Nenhum bibliotecario encontrado!");
            }
        }
    } catch (SQLException e) {
        e.printStackTrace();
    }
    return bib;
}
            }

  
