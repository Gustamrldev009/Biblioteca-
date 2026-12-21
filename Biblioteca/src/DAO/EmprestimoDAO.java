package DAO;
import Modelo.Emprestimo;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import Factory.ConexaoFactory;

public class EmprestimoDAO {
    private Connection conexao;

    public EmprestimoDAO(Connection conexao) {
        this.conexao = conexao;
    }

    public void inserir(Emprestimo e) throws SQLException {
        String sql = "INSERT INTO emprestimo (status_emprestimo, id_livro, id_leitor, data_emprestimo, data_devolucao) "
                   + "VALUES (?, ?, ?, ?, ?)";
        PreparedStatement stmt = conexao.prepareStatement(sql);
        stmt.setString(1, e.getStatusEmprestimo());
        stmt.setInt(2, e.getIdLivro());
        stmt.setInt(3, e.getIdLeitor());
        stmt.setDate(4, e.getDataEmprestimo());
        stmt.setDate(5, e.getDataDevolucao());
        stmt.executeUpdate();
        stmt.close();
    }

    public Emprestimo buscarPorId(int id) {
        String sql = "SELECT * FROM emprestimo WHERE id_emprestimo = ?";
        Emprestimo e = null;
        try (Connection conn = ConexaoFactory.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, id);
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    e = new Emprestimo();
                    e.setIdEmprestimo(rs.getInt("id_emprestimo"));
                    e.setStatusEmprestimo(rs.getString("status_emprestimo"));
                    e.setIdLivro(rs.getInt("id_livro"));
                    e.setIdLeitor(rs.getInt("id_leitor"));
                    e.setDataEmprestimo(rs.getDate("data_emprestimo"));
                    e.setDataDevolucao(rs.getDate("data_devolucao"));
                }
            }
        } catch (SQLException ex) {
            ex.printStackTrace();
        }
        return e;
    }

    public List<Emprestimo> listar() throws SQLException {
        List<Emprestimo> lista = new ArrayList<>();
        String sql = "SELECT * FROM emprestimo";
        PreparedStatement stmt = conexao.prepareStatement(sql);
        ResultSet rs = stmt.executeQuery();
        while (rs.next()) {
            Emprestimo e = new Emprestimo();
            e.setIdEmprestimo(rs.getInt("id_emprestimo"));
            e.setStatusEmprestimo(rs.getString("status_emprestimo"));
            e.setIdLivro(rs.getInt("id_livro"));
            e.setIdLeitor(rs.getInt("id_leitor"));
            e.setDataEmprestimo(rs.getDate("data_emprestimo"));
            e.setDataDevolucao(rs.getDate("data_devolucao"));
            lista.add(e);
        }
        rs.close();
        stmt.close();
        return lista;
    }

    public void atualizar(Emprestimo e) throws SQLException {
        String sql = "UPDATE emprestimo SET status_emprestimo = ?, id_livro = ?, id_leitor = ?, "
                   + "data_emprestimo = ?, data_devolucao = ? WHERE id_emprestimo = ?";
        PreparedStatement stmt = conexao.prepareStatement(sql);
        stmt.setString(1, e.getStatusEmprestimo());
        stmt.setInt(2, e.getIdLivro());
        stmt.setInt(3, e.getIdLeitor());
        stmt.setDate(4, e.getDataEmprestimo());
        stmt.setDate(5, e.getDataDevolucao());
        stmt.setInt(6, e.getIdEmprestimo());
        stmt.executeUpdate();
        stmt.close();
    }

    public void excluir(int id) throws SQLException {
        String sql = "DELETE FROM emprestimo WHERE id_emprestimo = ?";
        PreparedStatement stmt = conexao.prepareStatement(sql);
        stmt.setInt(1, id);
        stmt.executeUpdate();
        stmt.close();
    }

    public void registrar(int idLeitor, int idLivro, java.util.Date dataEmp, java.util.Date dataDev, String status) {
        String sql = "INSERT INTO emprestimo (status_emprestimo, id_livro, id_leitor, data_emprestimo, data_devolucao) "
                   + "VALUES (?, ?, ?, ?, ?)";
        try (Connection conn = ConexaoFactory.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, status);
            stmt.setInt(2, idLivro);
            stmt.setInt(3, idLeitor);
            stmt.setDate(4, new java.sql.Date(dataEmp.getTime()));
            stmt.setDate(5, new java.sql.Date(dataDev.getTime()));
            stmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
            javax.swing.JOptionPane.showMessageDialog(null, "Erro ao registrar empréstimo: " + e.getMessage());
        }
    }

    public List<Emprestimo> buscarPorIdLeitor(int idLeitor) {
        List<Emprestimo> lista = new ArrayList<>();
        String sql = "SELECT * FROM emprestimo WHERE id_leitor = ?";
        try (Connection conn = ConexaoFactory.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, idLeitor);
            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    Emprestimo e = new Emprestimo();
                    e.setIdEmprestimo(rs.getInt("id_emprestimo"));
                    e.setStatusEmprestimo(rs.getString("status_emprestimo"));
                    e.setIdLivro(rs.getInt("id_livro"));
                    e.setIdLeitor(rs.getInt("id_leitor"));
                    e.setDataEmprestimo(rs.getDate("data_emprestimo"));
                    e.setDataDevolucao(rs.getDate("data_devolucao"));
                    lista.add(e);
                }
            }
        } catch (SQLException ex) {
            ex.printStackTrace();
        }
        return lista;
    }
}