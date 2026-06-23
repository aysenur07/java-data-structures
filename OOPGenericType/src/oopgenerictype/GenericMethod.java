/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package oopgenerictype;

/**
 *
 * @author aesar
 */
public class GenericMethod {
    public <E> void genericMethod(E[] arr){
        for(E item:arr){
            System.out.println(item);
        }
        
    }
    
}
