package EncapsulationAndInheritance.in.GetterSetter;

public class Book {

    private String nameOfBook; //public access needed
    private String author; //public access needed
    private String genre; //public access needed
    private int discount;
    private int pages;

    public Book(){

    }

    public Book(String nameOfBook, String author, String genre, int discount, int pages) {
        this.nameOfBook = nameOfBook;
        this.author = author;
        this.genre = genre;
        this.discount = discount;
        this.pages = pages;
    }

    public String getnameOfBook(){
        return nameOfBook;
    }

    public String getAuthor(){
        return author;
    }

    public void setNameOfBook(String nameOfBook){
        this.nameOfBook = nameOfBook;
    }

}
