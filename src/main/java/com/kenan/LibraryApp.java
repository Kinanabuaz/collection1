package com.kenan;

import java.util.*;

public class LibraryApp {
    List<Book> inserted = new ArrayList<>();
    public void insertedBook (){
        inserted.add(new Book(101 ,"Effective Java",2018,"Joshua Bloch"));
        inserted.add(new Book(103 ,"Head First Java ",2005,"Bert Bates"));
        inserted.add(new Book(109 ,"Java: The Complete Reference",2019,"Herbert Schildt"));
        inserted.add(new Book(105 ,"Head First Design Patterns",2020,"Kathy Sierra"));
        inserted.add(new Book(101 ,"Effective Java",2018,"Joshua Bloch"));
        inserted.add(new Book(109 ,"Java: The Complete Reference",2019,"Herbert Schildt"));
        System.out.println("All books (in insertion order, with duplicates):");
        printBooks(inserted);
    }

    public  void uniqueBook(){
        List<Book> unique = new ArrayList<>(new LinkedHashSet<>(inserted));
        System.out.println("\nUnique books (duplicates removed, insertion order kept):");
        printBooks(unique);
    }
    public  List<Book> getUniqueBook(){
        return new ArrayList<>(new LinkedHashSet<>(inserted));
    }
    public void printBooks(Collection<Book>books){
        for (Book b : books) {
            System.out.println(" " + b);
        }
    }
    public Map<Integer,Book> mapBooksById(List<Book>books){
        Map<Integer,Book> ById = new LinkedHashMap<>();
        for (Book b : books) {ById.put(b.getId(),b);}
        return ById;

    }
    public void bookBorrow(){
        Deque <String> waitDeque = new LinkedList<>();
        waitDeque.addLast("kenan");
        waitDeque.addLast("Hamza");
        waitDeque.addLast("Anas");
        System.out.println("\nWait Deque (FIFO): " + waitDeque);
        String presonBook = waitDeque.removeFirst();
        System.out.println("presonBook : "+presonBook+" -> waitDeque now "+waitDeque);
    }

    public void doubleEndedDeque(){
        Deque<String> line = new LinkedList<>();
        line.addLast("omar");
        line.addFirst("mazen");
        line.addLast("marwan");
        line.addFirst("Abdulrahman");
        System.out.println("\ndoubleEndedDeque : "+line);
        String firstOut = line.removeFirst();
        System.out.println("firstOut :"+firstOut +" -> doubleEndedDeque now"+line);

    }
    public void sortedByTitle (){
        List<Book> byTitle = new ArrayList<>(getUniqueBook());
        byTitle.sort(Comparator.comparing(Book::getTitle,String.CASE_INSENSITIVE_ORDER));
        System.out.println("\nSorted By Title (A→Z) : ");
        printBooks(byTitle);
    }

    public void sortedByYear(){
        List<Book> byYear = new ArrayList<>(getUniqueBook());
        byYear.sort(Comparator.comparingInt(Book::getYear).reversed());
        System.out.println("\nSorted By Year (Newest→Oldest): ");
        printBooks(byYear);
    }
    public void sortedByID(){
        List<Book> byId = new ArrayList<>(getUniqueBook());
        byId.sort(Comparator.comparingInt(Book::getId));
        System.out.println(" Sorted By ID (ascending) : ");
        printBooks(byId);
    }


}
