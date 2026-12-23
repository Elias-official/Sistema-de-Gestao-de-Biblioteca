package coiso;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        Biblioteca biblioteca = new Biblioteca();
        biblioteca.carregarAcervo();

        int opcao;

        do {
            System.out.println("\n ============ MENU ============ \n");

            System.out.println("1. Cadastrar Livro");
            System.out.println("2. Cadastrar revista");
            System.out.println("3. Realizar empréstimo");
            System.out.println("4. Devolver");
            System.out.println("5. Listar Acervo");
            System.out.println("6. Listar empréstimos");
            System.out.println("0. Sair");

            System.out.print("Opcao: ");
            opcao = input.nextInt();
            input.nextLine();

            switch (opcao) {
                case 1:
                    System.out.println("Cadastrar Livro");

                    System.out.println("Digite o nome do livro: ");
                    String nome = input.nextLine();

                    System.out.println("Digite a descrição do livro: ");
                    String descricao = input.nextLine();

                    Livro livro = new Livro(nome, descricao);

                    biblioteca.adcionarItem(livro);

                    System.out.println("Livro cadastrado com sucesso!");

                    break;
                case 2:
                    System.out.println("Cadastrar revista");

                    System.out.println("Digite a edição da revista: ");
                    String entrada = input.nextLine();

                    try {
                        int edicao = Integer.parseInt(entrada);

                    System.out.println("Digite o nome da revista: ");
                    String nome2 = input.nextLine();

                    Revista revista = new Revista(edicao, nome2);

                    biblioteca.adcionarItem(revista);

                    System.out.println("Revista cadastrado com sucesso!");

                 } catch (NumberFormatException e) {
                        System.out.println("Digite uma edição válida usando apenas números!");
                    }

                    break;
                case 3:
                    System.out.println("Realizar empréstimo");

                    System.out.println("Digite o nome do item: ");
                    String nomeItem = input.nextLine();

                    Emprestavel item = biblioteca.buscarItem(nomeItem);

                    if (item == null) {
                        System.out.println("Item não encontrado no acervo!");
                        break;
                    }

                    System.out.println("Digite o nome do usuário: ");
                    String nomeUser = input.nextLine();

                    System.out.println("Digite o ID do usuário: ");
                    int idUser = input.nextInt();
                    input.nextLine();

                    Usuario usuario = new Usuario(nomeUser, idUser);

                    try {
                        biblioteca.realizarEmprestimo(item, usuario);
                        System.out.println("Emprestimo realizado com sucesso!");
                    } catch (ItemIndisponivelException e) {
                        System.out.println(e.getMessage());
                    }

                    break;
                case 4:
                    System.out.println("Devolver");

                    System.out.println("Digite o nome do item: ");

                    Emprestavel itemDevolucao = biblioteca.buscarItem(input.nextLine());

                    if (itemDevolucao == null) {
                        System.out.println("Item não encontrado no acervo!");
                        break;
                    }

                    biblioteca.devolverItem(itemDevolucao);

                    break;
                case 5:
                    biblioteca.listarAcervo();
                    break;
                case 6:
                    biblioteca.listarEmprestimos();
                    break;

                case 0:
                    biblioteca.salvarAcervo();
                    System.out.println("Encerrando sistema...");
                    break;

                default:
                    System.out.println("Opção inválida");
            }
        } while (opcao != 0);

        input.close();
    }
}