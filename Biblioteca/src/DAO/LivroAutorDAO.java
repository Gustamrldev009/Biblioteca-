package DAO;
import Modelo.LivroAutor;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class LivroAutorDAO {
    private Connection conn;

    public LivroAutorDAO(Connection conn) {
        this.conn = conn;
    }

    public void inserir(LivroAutor livroAutor) throws SQLException {
        String sql = "INSERT INTO livro_autor(id_livro, id_autor) VALUES (?, ?)";
        PreparedStatement stmt = conn.prepareStatement(sql);
        stmt.setInt(1, livroAutor.getIdLivro());
        stmt.setInt(2, livroAutor.getIdAutor());
        stmt.executeUpdate();
        stmt.close();
    }

    public List<LivroAutor> listar() throws SQLException {
        List<LivroAutor> lista = new ArrayList<>();
        String sql = "SELECT * FROM livro_autor";
        PreparedStatement stmt = conn.prepareStatement(sql);
        ResultSet rs = stmt.executeQuery();
        while (rs.next()) {
            LivroAutor la = new LivroAutor();
            la.setIdLivro(rs.getInt("id_livro"));
            la.setIdAutor(rs.getInt("id_autor"));
            lista.add(la);
        }
        rs.close();
        stmt.close();
        return lista;
    }

    public void excluir(int idLivro, int idAutor) throws SQLException {
        String sql = "DELETE FROM livro_autor WHERE id_livro = ? AND id_autor = ?";
        PreparedStatement stmt = conn.prepareStatement(sql);
        stmt.setInt(1, idLivro);
        stmt.setInt(2, idAutor);
        stmt.executeUpdate();
        stmt.close();
    }
}