import DAO.LivroDAO;
import Modelo.Livro;
import java.util.List;

public class TesteLivroDAO {
    public static void main(String[] args) {
        LivroDAO dao = new LivroDAO();

        List<Livro> resultado = dao.buscarPorTitulo("Algoritmos");

        for (Livro l : resultado) {
            System.out.println(l.getIdLivro() + " - " + l.getTitulo() + " - " + l.getStatusLivro());
        }

        System.out.println("Total encontrado: " + resultado.size());
    }
}