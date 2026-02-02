package services;

import java.util.ArrayList;
import java.util.List;
import entities.Book;

public class Library {

    private List<Book> books = new ArrayList<>();
    private int autoId = 1;

    // ADICIONAR LIVROS
    // ---------------------------------------------------------------------------------
    public boolean addBook(String title, String author) {

        for (Book b : books) {
            if (b.getTitle().equalsIgnoreCase(title) &&
                    b.getAuthor().equalsIgnoreCase(author)) {
                return false; // LIVRO DUPLICADO. ADIÇÃO NEGADA.
            }
        }


        Book newBook = new Book(title, author); //CRIA E ADICIONA UM NOVO LIVRO A LISTA.
        newBook.setId(autoId++);
        books.add(newBook);
        return true;
    }
    // ---------------------------------------------------------------------------------


    //PESQUISAR POR AUTOR OU POR TITULO
    // ---------------------------------------------------------------------------------
    public List<Book> searchBook(String search) {
        List<Book> result = new ArrayList<>();

        for (Book b : books) {
            if (b.getTitle().equalsIgnoreCase(search) ||
                b.getAuthor().equalsIgnoreCase(search)) {     result.add(b);    }
        }
        return result;
    }
    // ---------------------------------------------------------------------------------


    //EXCLUIR UM LIVRO DA LISTA
    // ---------------------------------------------------------------------------------
    public boolean removeBook(int id) {
        return books.removeIf(book -> book.getId() == id);// FUNÇÃO PRONTINHA E SIMPLES
    }
    // ---------------------------------------------------------------------------------


    //ALTERAR UM LIVRO NA LISTA
    // ---------------------------------------------------------------------------------
    public boolean updateBook(int id, String newTitle, String newAuthor) {

        Book bookToUpdate = null; // PROCURAR PELO LIVRO SOLICITADO.
        for (Book b : books) {
            if (b.getId() == id) {
                bookToUpdate = b;
                break;           // PARA A PESQUISA ASSIM QUE ENCONTRA O LIVRO COM O ID.
            }
        }

        if (bookToUpdate == null) return false; // ID NÃO ENCONTRADO


        for (Book b : books) { // VERIFICA SE HÁ DUPLICATAS COM O QUE ESTÁ SENDO DIGITADO.
            if (b.getId() != id &&
                b.getTitle().equalsIgnoreCase(newTitle) &&
                b.getAuthor().equalsIgnoreCase(newAuthor)) {
                return false; // OUTRO LIVRO COM TÍTULO + AUTOR IGUAIS (LIVRO REPETIDO). ATUALIZAÇÃO NEGADA.
            }
        }
        bookToUpdate.setTitle(newTitle);
        bookToUpdate.setAuthor(newAuthor);
        return true;            // ATUALIZADO COM SUCESSO.
    }
    // ---------------------------------------------------------------------------------


    //LISTAR TODOS OS LIVROS
    // ---------------------------------------------------------------------------------
    public void listBooks(){

        if (books.isEmpty()){ System.out.println("\nSEM LIVROS CADASTRADOS NO MOMENTO!"); }

        else{
            for(Book b : books){
                System.out.println(b);
            }
        }
    }
    // ---------------------------------------------------------------------------------
}