/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package oopgenerictype;

/**
 *
 * @author aesar
 */
public class OOPGenericType {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        Test1 <Integer> i = new Test1<Integer>(15);
        System.out.println(i.getObj());
        Test1<String> s = new Test1<String>("kodlama vakti");
        System.out.println(s.getObj());
        Test2<Integer,String> i1= new Test2<Integer,String>(1,"Adana");
        i1.print();
        Integer[] intArr= {1,2,3,4};
        genericMethod(intArr);
    }
          public static <E> void genericMethod(E[] arr){
        for(E item:arr){
            System.out.println(item);
        }
        
        
        
        
    }
    
}
