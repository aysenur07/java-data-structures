/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package homeworkf;

/**
 *
 * @author aesar
 */
public class myArray {
      private Object [] list;
    private int numberElement;
    private int maxElement;
    public myArray(int maxElement){
        this.numberElement=0;
    }
    public void addArray(Object newElement){
        if(this.numberElement<this.list.length){
            this.list[numberElement]=newElement;
            numberElement++;
        }
        System.out.println("added Array");
    }
    public void deleteArray(Object newElement){
        if(numberElement>this.list.length ){
     numberElement--;
            System.out.println(list[numberElement]);
            System.out.println("deleted Array");
        }}
        public void printArray(Object[] list){
            for(Object i :list){
                System.out.println("printed Array" + i);
        }
    }
}
    

