/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package dsquestion2;

import static dsquestion2.createList.mergeSortedLists;

/**
 *
 * @author aesar
 */
public class DSQuestion2 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // 210315082 Ayşenur Sarıot - 210315079 Şevval Ok
     createList List1= new createList();
     createList List2= new createList();
     
     List1.addNode(12);  
     List1.addNode(9);
     List1.addNode(1);
     
     List2.addNode(10);
     List2.addNode(5);
     List2.addNode(6);
     System.out.println("LIST1");
        List1.display();
     System.out.println("LIST2");
        List2.display();
     System.out.println("SORTED LIST OF LIST1");
     List1.sortList();
     List2.sortList();
     List1.display();
      System.out.println("SORTED LIST OF LIST2");
     List2.display();
     
     createList List3=new createList();  
        System.out.println("NEW SORTED LIST: ");
     List3.head=mergeSortedLists(List1.head,List2.head);
     List3.display();
       
    
 }

    
    
}
