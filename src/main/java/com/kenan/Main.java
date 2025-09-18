package com.kenan;
import java.util.List;
import java.util.Map;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
    LibraryApp app = new LibraryApp();
    app.insertedBook();
    app.uniqueBook();
    List<Book> unique = app.getUniqueBook();
    Map<Integer,Book> byId  =  app.mapBooksById(unique); //Creat Map
    int searchId = 107;
    Book found = byId.get(searchId);
    System.out.println("\nsearch by Id = "+searchId + " : "+(found !=null? found :" not found ")); //Search
    int updateId = 103;
    Book toUpdateID = byId.get(updateId);
    toUpdateID.setTitle("Head First C++");
    toUpdateID.setYear(2024);
    System.out.println("\nAfter Update by ID = "+updateId+" : "+toUpdateID);//Update
    System.out.println("After Update Books\n");
    app.printBooks(unique);
    int removeId = 109;
    Book removeBook = byId.remove(removeId);
    System.out.println("\nremoveBook = " + removeBook); //remove
    app.bookBorrow(); //FIFO
    app.doubleEndedDeque();
    app.sortedByTitle(); // Comparator (A _ Z)
    app.sortedByYear(); // Comparator (Newest→Oldest)
        System.out.println("\nInsertion order : ");
    app.printBooks(unique);   // Insertion order
    app.sortedByID();  // Comparator (ascending)

    }
}
