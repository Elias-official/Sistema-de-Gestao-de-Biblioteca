package coiso;

import java.io.*;
import java.util.ArrayList;
import java.util.Iterator;

public class Biblioteca {
   private ArrayList<Emprestavel> acervo = new ArrayList<>();
   private ArrayList<Emprestimo> emprestimos = new ArrayList<>();


    public void adcionarItem(Emprestavel item){
            acervo.add(item);
    }
    public void listarAcervo(){
        for (Emprestavel item : acervo){
            System.out.println(item.getNome());
        }
    }
    public Emprestavel buscarItem(String nome){
        for (Emprestavel item : acervo){
            if (item.getNome().equalsIgnoreCase(nome)){
                return item;
            }
        }
        return null;
    }
    public void realizarEmprestimo(Emprestavel item, Usuario usuario) throws ItemIndisponivelException {
        boolean encontrado = false;

        for (Emprestavel itemAcervo: acervo) {
            if (itemAcervo == item){
                encontrado = true;
            }
        }

        for (Emprestimo emprestimo : emprestimos){


            if (emprestimo.getItem() == item){
                throw new ItemIndisponivelException ("Este item ja está emprestado!");
            }
        }
        Emprestimo novoEmprestimo = new Emprestimo(item, usuario);

        emprestimos.add(novoEmprestimo);


    }
    public void devolverItem(Emprestavel item){
        Iterator<Emprestimo> iterator = emprestimos.iterator();

        while (iterator.hasNext()){
            Emprestimo emprestimo = iterator.next();

            if (emprestimo.getItem() == item){
                iterator.remove();
                System.out.println("Item devolvido com sucesso!");
                return;
            }
        }

        System.out.println("Esse item não possui empréstimo ativo.");
    }
    public void listarEmprestimos(){
        if (emprestimos.isEmpty()){
            System.out.println("Não existem empréstimos ativos.");
            return;
        }

        for (Emprestimo emprestimo : emprestimos){
            System.out.println("Item: " + emprestimo.getItem().getNome());
            System.out.println("Usuário: " + emprestimo.getUsuario().getNome());

            System.out.println("Data de empréstimo: " + emprestimo.getDataEmprestimo());

            System.out.println("Data prevista para devolução: " + emprestimo.getDataDevolucao());

            System.out.println("-----------------------------");

        }
    }
    public void salvarAcervo() {
        try(BufferedWriter writer = new BufferedWriter(
                new FileWriter("acervo.txt"))) {
            for (Emprestavel item : acervo){
                if (item instanceof Livro){
                    Livro livro = (Livro) item;

                    writer.write("LIVRO|" + livro.getNome()
                            + "|" + livro.getDescricao());
                    writer.newLine();
                } else if (item instanceof Revista) {
                    Revista revista = (Revista) item;

                    writer.write("REVISTA|" + revista.getEdicao()
                            + "|" + revista.getNome());

                    writer.newLine();
                }
            }

            System.out.println("Salvo com sucesso!");
        } catch (IOException e) {
            System.out.println("Erro ao salvar!");
        }
    }
    public void carregarAcervo(){
        try(BufferedReader reader = new BufferedReader(
                new FileReader("acervo.txt"))) {

            String linha;

            while ((linha = reader.readLine()) != null) {

                String[] dados = linha.split("\\|", 3);

                if (dados[0].equalsIgnoreCase("LIVRO")){
                    Livro livro = new Livro(dados[1], dados[2]);
                    acervo.add(livro);
                } else if (dados[0].equalsIgnoreCase("REVISTA")){
                    int edicao = Integer.parseInt(dados[1]);

                    Revista revista = new Revista(edicao, dados[2]);
                    acervo.add(revista);
                }
            }

            System.out.println("Carregado com sucesso!");
        } catch (IOException e) {
            System.out.println("Arquivo não encontrado ou erro ao carregar!");
        }
    }
}


