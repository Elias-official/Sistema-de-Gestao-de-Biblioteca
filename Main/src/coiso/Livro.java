package coiso;

public class Livro extends Emprestavel {
    private String descricao;

    public Livro(String nome, String descricao) {
        super(nome);
        this.descricao = descricao;
    }
    public String getDescricao() {
        return descricao;
    }
    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }
    @Override
    public String toString() {
        return "Livro ";
    }
    @Override
    public String getTipo() {
        return "Livro";
    }
}
