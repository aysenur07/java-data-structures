/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dsproject4;

import java.util.Stack;

/**
 *
 * @author aesar
 */
public class uygulama {
    static int evaluatePostfix(String exp){
        Stack <Integer> stack = new Stack<>();
        for(int i =0;i<exp.length();i++){
            char c = exp.charAt(i);
        
       if (Character.isDigit(c)){
           stack.push(c -'0');
       }else{
            int val1 = stack.pop();
            int val2 = stack.pop();
            switch (c) {
                case '+':
                    stack.push(val2 + val1);
                    break;
                case '-':
                    stack.push(val2 - val1);
                    break;
                case '/':
                    stack.push(val2 / val1);
                    break;
                case '*':
                    stack.push(val2 * val1);
                    break;
                }
            }
        }
        return stack.pop();
    }
       }
    
    

