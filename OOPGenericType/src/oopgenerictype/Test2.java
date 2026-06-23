/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package oopgenerictype;

/**
 *
 * @author aesar
 */
public class Test2<T,U> {
    T obj1;
    U obj2;
    Test2 (T obj1, U obj2){
        this.obj1=obj1;
        this.obj2=obj2;
        
    }
    public void print (){
        System.out.println(obj1);
        System.out.println(obj2);
    }
    
}
