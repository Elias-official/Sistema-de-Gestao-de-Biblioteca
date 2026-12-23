package coiso;

public class Revista extends Emprestavel {
    private int edicao;

    public Revista(int edicao, String nome) {
        super(nome);
        this.edicao = edicao;
    }
    public int getEdicao() {
        return edicao;
    }
    public void setEdicao(int edicao) {
        this.edicao = edicao;
    }
    @Override
    public String toString() {
        return "Revista";
    }
    @Override
    public String getTipo() {
        return "Revista";
    }
}

