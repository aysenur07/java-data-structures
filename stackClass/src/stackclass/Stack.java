/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package stack;

/**
 *
 * @author aesar
 */
public class Stack {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
          Node<String> start = new Node("Başlangıç");
        StackClass s = new StackClass(start);
        s.push(new Node<String>("ikinci"));
        s.push(new Node<Integer>(3));   
        s.push(new Node<Integer>(4));
        s.pop();
        s.writeAllElements();
        s.push(new Node<Integer>(5));
        s.writeAllElements();
        s.push(new Node<Integer>(6));
        s.pop();
        s.pop();
        s.pop();
        s.push(new Node<Integer>(7));
        s.writeAllElements();
    }
    }
    
}
