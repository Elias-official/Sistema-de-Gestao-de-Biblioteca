package coiso;

public abstract class Emprestavel {
    private String nome;

    public Emprestavel(String nome) {
        this.nome = nome;
    }

    public String getNome() {
        return nome;
    }
    public void setNome(String nome) {
        this.nome = nome;
    }
    public abstract String getTipo();

}
