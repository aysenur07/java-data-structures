/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package stack;

/**
 *
 * @author aesar
 */
public class stackClass {
    public node start;
    public stackClass(node start){
        this.start = start;
    }
    public void push(node n){
     if(start == null){
         this.start = n;
     }
     else{
     node current = start;
     while(current.hasNext()){
         current = current.next;
     }
     current.addNext(n);
     }
    }
    public void pop(){
        node current = start;
        node ref = start;
        if(current == null){
            System.out.println("Stack is empty.");
        }
        else{
        while(current.hasNext()){
            ref = current;
            current = current.next;
        }
        System.out.println("Popped:"+current.data);
        ref.next = null;
        }
        }
    public void writeAllElements(){
        node current = start;
        if(current == null){
            System.out.println("Stack is empty");
        }
        else{
            while(current != null){
                current.writeData();
                current = current.next;
            }
        }
    }
    
}
