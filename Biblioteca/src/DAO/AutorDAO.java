package DAO;

import Modelo.Autor;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class AutorDAO {
    private Connection conn;

    public AutorDAO(Connection conn) {
        this.conn = conn;
    }

    // INSERT
    public void inserir(Autor obj) throws SQLException {
        String sql = "INSERT INTO autor (nome_autor, nacionalidade) VALUES (?, ?)";
        PreparedStatement stmt = conn.prepareStatement(sql);
        stmt.setString(1, obj.getNomeAutor());
        stmt.setString(2, obj.getNacionalidade());
        stmt.executeUpdate();
        stmt.close();
    }

    // SELECT POR ID
    public Autor buscarPorId(int id) throws SQLException {
        String sql = "SELECT * FROM autor WHERE id_autor = ?";
        PreparedStatement stmt = conn.prepareStatement(sql);
        stmt.setInt(1, id);
        ResultSet rs = stmt.executeQuery();
        Autor obj = null;
        if (rs.next()) {
            obj = new Autor();
            obj.setIdAutor(rs.getInt("id_autor"));
            obj.setNomeAutor(rs.getString("nome_autor"));
            obj.setNacionalidade(rs.getString("nacionalidade"));
        }
        rs.close();
        stmt.close();
        return obj;
    }

    // LISTAR TODOS
    public List<Autor> listar() throws SQLException {
        List<Autor> lista = new ArrayList<>();
        String sql = "SELECT * FROM autor";
        PreparedStatement stmt = conn.prepareStatement(sql);
        ResultSet rs = stmt.executeQuery();
        while (rs.next()) {
            Autor obj = new Autor();
            obj.setIdAutor(rs.getInt("id_autor"));
            obj.setNomeAutor(rs.getString("nome_autor"));
            obj.setNacionalidade(rs.getString("nacionalidade"));
            lista.add(obj);
        }
        rs.close();
        stmt.close();
        return lista;
    }

    // UPDATE
    public void atualizar(Autor obj) throws SQLException {
        String sql = "UPDATE autor SET nome_autor = ?, nacionalidade = ? WHERE id_autor = ?";
        PreparedStatement stmt = conn.prepareStatement(sql);
        stmt.setString(1, obj.getNomeAutor());
        stmt.setString(2, obj.getNacionalidade());
        stmt.setInt(3, obj.getIdAutor());
        stmt.executeUpdate();
        stmt.close();
    }

    // DELETE
    public void excluir(int id) throws SQLException {
        String sql = "DELETE FROM autor WHERE id_autor = ?";
        PreparedStatement stmt = conn.prepareStatement(sql);
        stmt.setInt(1, id);
        stmt.executeUpdate();
        stmt.close();
    }
}