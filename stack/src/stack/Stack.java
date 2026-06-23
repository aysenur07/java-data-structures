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
    node<String> start = new node("Başlangıç");
        stackClass s = new stackClass(start);
        s.push(new node<String>("ikinci"));
        s.push(new node<Integer>(3));   
        s.push(new node<Integer>(4));
        s.pop();
        s.writeAllElements();
        s.push(new node<Integer>(5));
        s.writeAllElements();
        s.push(new node<Integer>(6));
        s.pop();
        s.pop();
        s.pop();
        s.push(new node<Integer>(7));
        s.writeAllElements();
    }
    }
    

