package program;

// BIBLIOTECAS DO JAVA
import java.util.Scanner;
import java.util.List;
//BIBLIOTECAS QUE CRIAMOS
import entities.Book;
import services.Library;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Library lib = new Library();


        // MENU DA APLICAÇÃO
        // ---------------------------------------------------------------------------------
        int op;
        do {
            System.out.println("\n--- BEM VINDO A BIBLIOTECA ---");
            System.out.println("-- QUAL SUA OPÇÃO? --");
            System.out.println("1) ADICIONAR UM NOVO LIVRO");
            System.out.println("2) PESQUISAR UM LIVRO");
            System.out.println("3) EXCLUIR UM LIVRO (POR ID)");
            System.out.println("4) ALTERAR UM LIVRO (POR ID)");
            System.out.println("5) LISTAR TODOS OS LIVROS DO CATÁLOGO");
            System.out.println("0) SAIR DO PROGRAMA");
            System.out.print("\nDIGITE SUA OPÇÃO: ");
            op = sc.nextInt();
            sc.nextLine(); // QUEBRA DE BUFFER
            // ---------------------------------------------------------------------------------


            //OPÇÕES SENDO EXECUTADAS NO PROGRAMA MAIN
            // ---------------------------------------------------------------------------------

            switch (op) {

                case 1 ->{
                    boolean add = false;
                    while(!add){
                        System.out.print("\nDIGITE O TÍTULO A SER ADICIONADO: ");
                        String title = sc.nextLine();
                        System.out.print("DIGITE O AUTOR DESSE LIVRO: ");
                        String author = sc.nextLine();

                        add = lib.addBook(title, author); // CHAMADA DA FUNÇÃO PARA ADD O LIVRO

                        if(!add) { System.out.println("\nLIVRO JÁ EXISTE! TENTE NOVAMENTE!"); } // NEGADO. DUPLICATA

                        else     { System.out.println("\nLIVRO ADICIONADO COM SUCESSO!"); }    // ADICIONADO

                    }

                }

                case 2 ->{
                    System.out.print("\nDIGITE O TÍTULO OU AUTOR QUE VOCÊ QUER PESQUISAR: ");
                    String search = sc.nextLine();
                    List<Book> results = lib.searchBook(search); //CRIA UMA LISTA COM RESULTADO DA BUSCA

                    if (results.isEmpty()) { System.out.println("NENHUM LIVRO ENCONTRADO."); } //LISTA VAZIA.
                    else {
                        for (Book b : results) {
                            System.out.println(b); // VAI LISTAR TODOS DENTRO DAQUELA BUSCA.
                        }
                    }
                }

                case 3 ->{
                    lib.listBooks();
                    System.out.print("\nDIGITE O ID DO LIVRO QUE QUER EXCLUIR: ");
                    int id = sc.nextInt();

                    if(lib.removeBook(id)) {System.out.println("\nLIVRO REMOVIDO COM SUCESSO!");} // DEU CERTO.
                    else { System.out.println("\nLIVRO NÃO ENCONTRADO!"); } // DIGITO ERRADO O ID.
                }

                case 4 ->{
                    lib.listBooks();
                    System.out.print("\nDIGITE O ID DO LIVRO A SER ATUALIZADO: ");
                    int id = sc.nextInt();
                    sc.nextLine(); //DE NOVO QUEBRA DE LINHA DO BUFFER

                    System.out.print("REDEFINIR TÍTULO: ");
                    String newTitle = sc.nextLine();
                    System.out.print("REDEFINIR AUTOR: ");
                    String newAuthor = sc.nextLine();

                    if (lib.updateBook(id, newTitle, newAuthor)) { // FUNÇÃO JÁ GARANTE NÃO TER DUPLICATA.
                        System.out.println("LIVRO FOI ATUALIZADO COM SUCESSO!");
                    }
                    else {
                        System.out.println("NÃO FOI POSSÍVEL ATUALIZAR (ID ERRADO OU DUPLICATA DETECTADA)");
                    }
                }

                case 5 ->{
                    System.out.println("\n-- LISTA COMPLETA DE LIVROS --");
                    lib.listBooks(); // SEM SEGREDO, SÓ MOSTRA A LISTA COMPLETA.
                }

                case 0 ->{
                    System.out.println("\nAPLICAÇÃO SENDO ENCERRADA... ");
                    System.out.println("OBRIGADO POR USAR A BIBLIOTECA!");
                }

                default -> System.out.println("OPÇÃO ESCOLHIDA INVALIDA! TENTE NOVAMENTE!");

            }
            // ---------------------------------------------------------------------------------

        } while (op != 0);
        sc.close();
    }

}