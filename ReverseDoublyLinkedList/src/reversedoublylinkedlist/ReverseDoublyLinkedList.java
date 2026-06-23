/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package reversedoublylinkedlist;

/**
 *
 * @author aesar
 */
public class ReverseDoublyLinkedList {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
    public class UserDefDLL {

  public Node head;
  public Node tail;

  static class Node {

    //data
    int data;
    // pointer to nxtNode
    Node next;
    // pointer to prevNode
    Node prev;

  }
  //Node Class Ends

  // Create a Doubly Linked List
  public UserDefDLL() {
    this.head = null;
    this.tail = null;
  }

  // Method for reversing doubly linked list
  public Node reverseDLL() {

    //this will store our Previous Node which we will used to make prev Node
    //to make it as Next node of Current Node
    Node previousNode = null;

    Node current = head;

    while (current != null) {
      previousNode = current.prev;
      current.prev = current.next;
      current.next = previousNode;
      current = current.prev;
    }
    return previousNode;
  }
}

public static void main(String[] args) {

  //userDefined Class for Doubly Linked List
  UserDefDLL dll = new UserDefDLL();

  //insertDLL will insert into DLL
  dll.insertDLL(4);
  dll.insertDLL(3);
  dll.insertDLL(2);
  dll.insertDLL(1);
  // Now DLL we have is 4->3->2->1

  dll = dll.reverseList();

  //Now we have reversed DLL
}
}
    
    
    }}