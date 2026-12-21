package DAO;
import Factory.ConexaoFactory;
import Modelo.Livro;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class LivroDAO {

   public List<Livro> buscarPorTitulo(String titulo) {
    List<Livro> resultado = new ArrayList<>();
    String sql = "SELECT id_livro, titulo, assunto, edicao, status_livro, qtd_exemplares, ano "
               + "FROM livro WHERE titulo LIKE ?";
    try (Connection conn = ConexaoFactory.conectar();
         PreparedStatement stmt = conn.prepareStatement(sql)) {
        stmt.setString(1, "%" + titulo + "%");
        try (ResultSet rs = stmt.executeQuery()) {
            while (rs.next()) {
                Livro livro = new Livro();
                livro.setIdLivro(rs.getInt("id_livro"));
                livro.setTitulo(rs.getString("titulo"));
                livro.setAssunto(rs.getString("assunto"));
                livro.setEdicao(rs.getString("edicao"));
                livro.setStatusLivro(rs.getString("status_livro"));
                livro.setQtdExemplares(rs.getInt("qtd_exemplares"));
                livro.setAno(rs.getInt("ano"));
                resultado.add(livro);
            }
        }
    } catch (SQLException e) {
        e.printStackTrace();
        javax.swing.JOptionPane.showMessageDialog(null, "Erro ao buscar: " + e.getMessage());
    }
    return resultado;

    }

   public Livro buscarPorId(int id) {
    Livro livro = null;
    String sql = "SELECT id_livro, titulo, assunto, edicao, status_livro, qtd_exemplares, ano "
               + "FROM livro WHERE id_livro = ?";
    try (Connection conn = ConexaoFactory.conectar();
         PreparedStatement stmt = conn.prepareStatement(sql)) {
        stmt.setInt(1, id);
        try (ResultSet rs = stmt.executeQuery()) {
            if (rs.next()) {
                livro = new Livro();
                livro.setIdLivro(rs.getInt("id_livro"));
                livro.setTitulo(rs.getString("titulo"));
                livro.setAssunto(rs.getString("assunto"));
                livro.setEdicao(rs.getString("edicao"));
                livro.setStatusLivro(rs.getString("status_livro"));
                livro.setQtdExemplares(rs.getInt("qtd_exemplares"));
                livro.setAno(rs.getInt("ano"));
            }
        }
    } catch (SQLException e) {
        e.printStackTrace();
        javax.swing.JOptionPane.showMessageDialog(null, "Erro ao buscar: " + e.getMessage());
    }
    return livro;
}
   public List<Livro> buscarPorGenero(String genero) {
    List<Livro> resultado = new ArrayList<>();
    String sql = "SELECT id_livro, titulo, assunto, edicao, status_livro, qtd_exemplares, ano "
               + "FROM livro WHERE assunto = ?";
    try (Connection conn = ConexaoFactory.conectar();
         PreparedStatement stmt = conn.prepareStatement(sql)) {
        stmt.setString(1, genero);
        try (ResultSet rs = stmt.executeQuery()) {
            while (rs.next()) {
                Livro livro = new Livro();
                livro.setIdLivro(rs.getInt("id_livro"));
                livro.setTitulo(rs.getString("titulo"));
                livro.setAssunto(rs.getString("assunto"));
                livro.setEdicao(rs.getString("edicao"));
                livro.setStatusLivro(rs.getString("status_livro"));
                livro.setQtdExemplares(rs.getInt("qtd_exemplares"));
                livro.setAno(rs.getInt("ano"));
                resultado.add(livro);
            }
        }
    } catch (SQLException e) {
        e.printStackTrace();
        javax.swing.JOptionPane.showMessageDialog(null, "Erro ao buscar: " + e.getMessage());
    }
    return resultado;
}
   public void cadastrar(Livro livro) {
        String sql = "INSERT INTO livro (titulo, autor, assunto, edicao, status_livro, qtd_exemplares, ano) "
                   + "VALUES (?, ?, ?, ?, ?, ?, ?)";

        try (Connection conn = ConexaoFactory.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, livro.getTitulo());
            stmt.setString(2, livro.getAutor());
            stmt.setString(3, livro.getAssunto());
            stmt.setString(4, livro.getEdicao());
            stmt.setString(5, livro.getStatusLivro());
            stmt.setInt(6, livro.getQtdExemplares());
            stmt.setInt(7, livro.getAno());

            stmt.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
            javax.swing.JOptionPane.showMessageDialog(null, "Erro ao cadastrar livro: " + e.getMessage());
        }
    }
public void atualizar(Livro livro) {
    String sql = "UPDATE livro SET titulo = ?, assunto = ?, edicao = ?, status_livro = ?, qtd_exemplares = ?, ano = ? "
               + "WHERE id_livro = ?";

    try (Connection conn = ConexaoFactory.conectar();
         PreparedStatement stmt = conn.prepareStatement(sql)) {

        stmt.setString(1, livro.getTitulo());
        stmt.setString(2, livro.getAssunto());
        stmt.setString(3, livro.getEdicao());
        stmt.setString(4, livro.getStatusLivro());
        stmt.setInt(5, livro.getQtdExemplares());
        stmt.setInt(6, livro.getAno());
        stmt.setInt(7, livro.getIdLivro());

        stmt.executeUpdate();

    } catch (SQLException e) {
        e.printStackTrace();
        javax.swing.JOptionPane.showMessageDialog(null, "Erro ao atualizar: " + e.getMessage());
    }
}

public void excluir(int id) {
    String sql = "DELETE FROM livro WHERE id_livro = ?";
    try (Connection conn = ConexaoFactory.conectar();
         PreparedStatement stmt = conn.prepareStatement(sql)) {
        stmt.setInt(1, id);
        stmt.executeUpdate();
    } catch (SQLException e) {
        e.printStackTrace();
        javax.swing.JOptionPane.showMessageDialog(null, "Erro ao excluir: " + e.getMessage());
    }
}
}