package DAO;

import Factory.ConexaoFactory;
import Modelo.Leitor;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class LeitorDAO {

    // Verifica se existe um leitor com esse login e senha no banco
    // Retorna o objeto Leitor preenchido se encontrar, ou null se não encontrar
    public Leitor autenticar(String login, String senha) {
        Leitor leitor = null;

        String sql = "SELECT id_leitor, nome, sobrenome, login, senha "
                   + "FROM leitor WHERE login = ? AND senha = ?";

        try (Connection conn = ConexaoFactory.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, login);
            stmt.setString(2, senha);

            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    leitor = new Leitor();
                    leitor.setIdLeitor(rs.getInt("id_leitor"));
                    leitor.setNome(rs.getString("nome"));
                    leitor.setSobrenome(rs.getString("sobrenome"));
                    leitor.setLogin(rs.getString("login"));
                    leitor.setSenha(rs.getString("senha"));
                }
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return leitor;
    }


public boolean cadastrar(Leitor leitor) {
    String sql = "INSERT INTO leitor (nome, sobrenome, cpf, rua, bairro, cidade, UF, cep, cel, nascimento, email, login, senha) "
               + "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";
    try (Connection conn = ConexaoFactory.conectar();
         PreparedStatement stmt = conn.prepareStatement(sql)) {
        stmt.setString(1, leitor.getNome());
        stmt.setString(2, leitor.getSobrenome());
        stmt.setString(3, leitor.getCpf());
        stmt.setString(4, leitor.getRua());
        stmt.setString(5, leitor.getBairro());
        stmt.setString(6, leitor.getCidade());
        stmt.setString(7, leitor.getUF());
        stmt.setString(8, leitor.getCep());
        stmt.setString(9, leitor.getCel());
        stmt.setString(10, leitor.getDataNascimento());
        stmt.setString(11, leitor.getEmail());
        stmt.setString(12, leitor.getLogin());
        stmt.setString(13, leitor.getSenha());
        stmt.execute();
        return true;
    } catch (SQLException e) {
        e.printStackTrace();
        javax.swing.JOptionPane.showMessageDialog(null, "Erro: " + e.getMessage());
        return false;
    }
}
public Leitor buscarPorId(int id) {
    Leitor leitor = null;
    String sql = "SELECT id_leitor, nome, sobrenome, login, senha "
               + "FROM leitor WHERE id_leitor = ?";
    try (Connection conn = ConexaoFactory.conectar();
         PreparedStatement stmt = conn.prepareStatement(sql)) {
        stmt.setInt(1, id);
        try (ResultSet rs = stmt.executeQuery()) {
            if (rs.next()) {
                leitor = new Leitor();
                leitor.setIdLeitor(rs.getInt("id_leitor"));
                leitor.setNome(rs.getString("nome"));
                leitor.setSobrenome(rs.getString("sobrenome"));
                leitor.setLogin(rs.getString("login"));
                leitor.setSenha(rs.getString("senha"));
            }
        }
    } catch (SQLException e) {
        e.printStackTrace();
    }
    return leitor;
}
}
