package trabalho2106;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        ArvoreLivro arvore = new ArvoreLivro();

        arvore.inserir( new Livro("Dom Casmurro","Machado de Assis",1899));
        arvore.inserir(new Livro("O Hobbit","J.R.R. Tolkien",1937));
        arvore.inserir(new Livro("Clean Code","Robert Martin",2008));
        arvore.inserir(new Livro("Algoritmos","Thomas Cormen",2009));
        arvore.inserir(new Livro("Java Básico","Herbert Schildt",2018));
        arvore.inserir(new Livro("Harry Potter","J.K. Rowling",1997));
        arvore.inserir(new Livro("Senhor dos Anéis","J.R.R. Tolkien",1954));
        arvore.inserir(new Livro("Banco de Dados","Elmasri",2011));
        int opcao;

        do {
            System.out.println("===== CATÁLOGO DE LIVROS =====");
            System.out.println("1 - Inserir Livro");
            System.out.println("2 - Buscar Livro");
            System.out.println("3 - Remover Livro");
            System.out.println("4 - Exibir Em Ordem");
            System.out.println("5 - Exibir Pré Ordem");
            System.out.println("6 - Exibir Pós Ordem");
            System.out.println("0 - Sair");
            System.out.print("Escolha: ");

            opcao = scanner.nextInt();
            scanner.nextLine();
            switch (opcao) {

                case 1:
                    System.out.print("Título: ");
                    String titulo = scanner.nextLine();
                    System.out.print("Autor: ");
                    String autor = scanner.nextLine();
                    System.out.print("Ano: ");
                    int ano = scanner.nextInt();
                    scanner.nextLine();

                    arvore.inserir(new Livro(titulo,autor,ano));

                    System.out.println("Livro inserido!");
                    break;

                case 2:
                    System.out.print("Digite o título: ");
                    titulo = scanner.nextLine();
                    Livro encontrado =arvore.buscar(titulo);
                    if (encontrado != null) {
                        System.out.println(encontrado);
                    } else {
                        System.out.println(
                                "Livro não encontrado.");
                    }
                    break;
                    
                case 3:
                    System.out.print("Título para remover: ");
                    titulo = scanner.nextLine();
                    arvore.remover(titulo);
                    System.out.println("Remoção concluída.");
                    break;

                case 4:
                    System.out.println("--- Em Ordem ---");
                    arvore.emOrdem();
                    break;

                case 5:
                    System.out.println("--- Pré Ordem ---");
                    arvore.preOrdem();
                    break;

                case 6:
                    System.out.println("--- Pós Ordem ---");
                    arvore.posOrdem();
                    break;
                    
                case 0:
                    System.out.println("Programa encerrado.");
                    break;
                default:
                    System.out.println("Opção inválida.");
            }
        } while (opcao != 0);
        scanner.close();
    }
}