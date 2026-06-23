/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package stackp1;

/**
 *
 * @author aesar
 */
public class StackYýðýn {
    int dizi[];
    int size;
    int indis;

public StackYýðýn(int size){
    this.size=size;
    dizi=new int[size];
    indis=-1;
}
public void push(int data){ //ekleme
    if(isFull()){
        System.out.println("stack dolu");
       }
    else{
        indis++;
      dizi[indis]=data;
        System.out.println("eklenen : " + dizi[indis]);}
}
public int pop(){
    if(isEmpty()){
        System.out.println("stack boþ");
  return -1;
    }else{
        return dizi[indis--];
    }
}
public boolean isEmpty(){
    return dizi[indis]== -1;
}
public boolean isFull(){
    return (indis==size-1);
}
    
    
    
}