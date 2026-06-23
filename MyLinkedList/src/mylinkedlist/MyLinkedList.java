/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package mylinkedlist;

/**
 *
 * @author aesar
 */
public class MyLinkedList {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        Node node1=new Node(839757,"node one");
        Node node4=new Node(2434435,"node four");
        Node node2=new Node(333545,"node two");
        Node node3=new Node(29458095,"node three");
        LinkedList myList=new LinkedList();
        myList.addNode(node1);
        
        myList.printList();
        myList.deleteNode(node1);
        myList.printList();
        myList.addNode(node2);
         myList.printList();
        myList.addNode(node3);
         myList.printList();
        myList.addNode(node4);
         myList.printList();
         myList.addNode(node1);
          myList.printList();
        
        
        
        
    }
    
}
