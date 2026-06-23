/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package stackproject;

import java.util.Stack;

/**
 *
 * @author aesar
 */
public class StackProject {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        Stack myStack= new Stack();
        myStack.push("ayşenur");
        myStack.push(1);
        myStack.push("fds");
        System.out.println(myStack);
        
        if(myStack.isEmpty()){
            System.out.println("stack is empty");}
        else{
            System.out.println("stack is not empty");
            System.out.println("number of stack is:" +myStack.search(1));
            //pop en üsttteki elemanı alıyor ve stackten siliniyor gibi
               System.out.println("the end of stack:" +myStack.pop());
            //peek en üstteki elemanı alır ama silmez eğer pop yapsaydık 1 sayısı da silinirdi en son.
               System.out.println(myStack.peek());
               System.out.println(myStack);
            
        }
         // public boolean problem(String kark){
        //  Stack othStack= new Stack();
      
       
       //   for(char c :kark.toCharArray()){
           //    othStack.push(kark.toCharArray());
        //  if(c=='{'){
            //  othStack.push('}');}
        
         // if(c=='('){
            //  othStack.push(')');}
       
         // if(c=='['){
           //   othStack.push(']');}
        
           
        //if(othStack.isEmpty() || othStack.pop()!=c){
            
          // return false;
            
        Stack stack1=new Stack();
        stack1.push(1);
        stack1.push(2);
        stack1.push(3);
        stack1.push(4);
       System.out.println(stack1);
        System.out.println(stack1.search(4));  
    if(!stack1.isEmpty()){
       if( stack1.peek()==4){
           stack1.peek()=stack.search(2);
        
            
        }
            
        }
    }
        }

                
        
        
    
    

