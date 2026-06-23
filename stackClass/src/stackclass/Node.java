/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package stackclass;

/**
 *
 * @author aesar
 */
public class Node <Type> {
     Type data;
    Node next;
    public Node(Type data){
        this.next = null;
        this.data = data;
    }
    public void addNext(Node next){
        this.next = next;
    }
    public void removeNext(){
        this.next = null;
    }
    public boolean hasNext(){
        return this.next != null;
    }
    public void writeData(){
        System.out.println(this.data);
    }
}

