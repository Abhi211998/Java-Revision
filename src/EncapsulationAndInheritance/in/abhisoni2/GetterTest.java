package EncapsulationAndInheritance.in.abhisoni2;

import EncapsulationAndInheritance.in.GetterSetter.Book;

public class GetterTest {
    public static void main(String[] args) {

        Book book = new Book("Bhajji","Harbhajan","Biopic",54,500);
        System.out.printf("%s %s",book.getnameOfBook(),book.getAuthor());
        book.setNameOfBook("ABC");

    }
}
