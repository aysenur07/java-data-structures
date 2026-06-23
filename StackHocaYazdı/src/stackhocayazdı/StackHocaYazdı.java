/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package stackhocayazdı;

/**
 *
 * @author aesariot
 */
public class StackHocaYazdı {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        myStack mStack = new myStack (10);
        String word = "ABCDEFG";
         for(int i=0;i<word.length();i++){
             mStack.push(word.charAt(i));
         }
         for(int k =0;k<word.length();k++){
             System.out.print(mStack.pop()+" ");
         }
        System.out.println(" ");
    }
    
}
