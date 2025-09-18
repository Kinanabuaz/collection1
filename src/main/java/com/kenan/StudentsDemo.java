package com.kenan;
import java.util.*;


public class StudentsDemo {
    List <String> arraylistStudent = new ArrayList<>();
    Deque<String> linkedlistStudent = new LinkedList<>();
    public void getArraylistStudent() {
        arraylistStudent.add("kenan");
        arraylistStudent.add("omar");
        arraylistStudent.add("anas");
        arraylistStudent.add("mazen");
        arraylistStudent.add("marwan"); // o(1)
        System.out.println("arraylistStudent = "+arraylistStudent);
        String scondStudent = arraylistStudent.get(2); // o(1)
        System.out.println("scondStudent = " + scondStudent);
        arraylistStudent.remove(1); //o(0)
        System.out.println("new arraylistStudent = " + arraylistStudent);

    }
    public void getlinkedlistStudent(){
        linkedlistStudent.addLast("kenan ");
        linkedlistStudent.addLast("omar ");
        linkedlistStudent.addLast("anas ");
        linkedlistStudent.addLast("mazen ");
        linkedlistStudent.addLast("marwan "); // o(1)
        System.out.println("linkedlistStudent = " + linkedlistStudent);
        linkedlistStudent.removeFirst(); // o(1)
        linkedlistStudent.addFirst("abdulrahman");
        System.out.println("new linkedlistStudent = " + linkedlistStudent);
    }

}
