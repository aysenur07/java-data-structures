/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package mylinkedlistd;

/**
 *
 * @author aesar
 */
public class MyLinkedListD {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
       DLL myList= new DLL();
       /* Node n1= new Node(12,"  Node 1");
        Node n2= new Node(56,"Node 2");
        Node n3 = new Node(2,"Node 3");
        Node n4=new Node(0,"Node4");*/
       /* myList.addNode(56,"node 1");
        myList.addNode(45,"node 2");
        myList.addNode(0,"node 3");
         myList.addNode(7,"node 4");
        myList.printNode();*/
      myList.addOrder(35,"node 1");
       myList.addOrder(23,"node 2");
        myList.addOrder(3,"node 3");
         myList.addOrder(100,"node 4");
           myList.addOrder(28,"node 5");
           
        myList.printNode();
        
        
        
             
    }
    
}
