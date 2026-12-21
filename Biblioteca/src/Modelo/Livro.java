package Modelo;

public class Livro {

    private Integer idLivro;
    private String titulo;
   private String autor;
    private String assunto;
    private String edicao;
    private String statusLivro;
    private Integer ano;
    private Integer qtdExemplares;

    public Integer getIdLivro() { return idLivro; }
    public void setIdLivro(Integer idLivro) { this.idLivro = idLivro; }

    public String getTitulo() { return titulo; }
    public void setTitulo(String titulo) { this.titulo = titulo; }

    public String getAssunto() { return assunto; }
    public void setAssunto(String assunto) { this.assunto = assunto; }

    public String getEdicao() { return edicao; }
    public void setEdicao(String edicao) { this.edicao = edicao; }

    public String getStatusLivro() { return statusLivro; }
    public void setStatusLivro(String statusLivro) { this.statusLivro = statusLivro; }

    public Integer getAno() { return ano; }
    public void setAno(Integer ano) { this.ano = ano; }
    
    public String getAutor() {
    return autor;
}

public void setAutor(String autor) {
    this.autor = autor;
}

public Integer getQtdExemplares() {
    return qtdExemplares;
}

public void setQtdExemplares(Integer qtdExemplares) {
    this.qtdExemplares = qtdExemplares;
}
}