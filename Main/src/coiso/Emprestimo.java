package coiso;
import java.time.LocalDate;
import java.time.LocalTime;

public class Emprestimo {
    private Emprestavel item;
    private Usuario usuario;
    private LocalDate dataEmprestimo;
    private LocalTime dataDevolucao;

    public Emprestimo(Emprestavel item, Usuario usuario) {
        this.item = item;
        this.usuario = usuario;

        this.dataEmprestimo = LocalDate.now();
        this.dataDevolucao = LocalTime.now().plusHours(144); //não consegui trocar horas por dias
        // quando eu troco isso acaba quebrando o código

    }
    public Emprestavel getItem() {
        return item;
    }
    public void setItem(Emprestavel item) {
        this.item = item;
    }
    public Usuario getUsuario() {
        return usuario;
    }
    public void setUsuario(Usuario usuario) {
        this.usuario = usuario;
    }
    public LocalDate getDataEmprestimo() {
        return dataEmprestimo;
    }
    public void setDataEmprestimo(LocalDate dataEmprestimo) {
        this.dataEmprestimo = dataEmprestimo;
    }
    public LocalTime getDataDevolucao() {
        return dataDevolucao;
    }
    public void setDataDevolucao(LocalTime dataDevolucao) {
        this.dataDevolucao = dataDevolucao;
    }

}
