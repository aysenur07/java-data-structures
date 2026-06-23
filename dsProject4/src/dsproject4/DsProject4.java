/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package dsproject4;

import static dsproject4.uygulama.evaluatePostfix;

/**
 *
 * @author aesar
 */
public class DsProject4 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
         String exp = "231*+9-";
       
        // Function call
        System.out.println("postfix evaluation: "+ evaluatePostfix(exp));
    }
    }
    

