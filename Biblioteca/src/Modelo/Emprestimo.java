package Modelo;

import java.sql.Date;

public class Emprestimo {

    private Integer idEmprestimo;
    private String statusEmprestimo;
    private Integer idLivro;
    private Integer idLeitor;
    private Date dataEmprestimo;
    private Date dataDevolucao;

    // Getters e Setters
    public Integer getIdEmprestimo() { return idEmprestimo; }
    public void setIdEmprestimo(Integer idEmprestimo) { this.idEmprestimo = idEmprestimo; }

    public String getStatusEmprestimo() { return statusEmprestimo; }
    public void setStatusEmprestimo(String statusEmprestimo) { this.statusEmprestimo = statusEmprestimo; }

    public Integer getIdLivro() { return idLivro; }
    public void setIdLivro(Integer idLivro) { this.idLivro = idLivro; }

    public Integer getIdLeitor() { return idLeitor; }
    public void setIdLeitor(Integer idLeitor) { this.idLeitor = idLeitor; }

    public Date getDataEmprestimo() { return dataEmprestimo; }
    public void setDataEmprestimo(Date dataEmprestimo) { this.dataEmprestimo = dataEmprestimo; }

    public Date getDataDevolucao() { return dataDevolucao; }
    public void setDataDevolucao(Date dataDevolucao) { this.dataDevolucao = dataDevolucao; }
}