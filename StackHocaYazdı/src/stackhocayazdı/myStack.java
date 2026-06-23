/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package stackhocayazdı;

/**
 *
 * @author aesar
 */
public class myStack <T> {
    public int top;
    public Object [] stackArray;
    public int  size;
    
    public myStack (int maxSize){
        this.size=maxSize ;
        this.stackArray=new Object [maxSize];
        this.top=-1;
    }
    public void push (T value){
        if(!isFull()){
            this.stackArray[this.top+1]= value;
            this.top++;}
        else{
            System.out.println("stack is full");
        }}
        public T pop(){
            if(isEmpty()){
                System.out.println("stack is Empty! ");
                return null;
            }else{
                return (T)this.stackArray[top--];
            }}
        public boolean isEmpty(){
            return this.top==-1; // -1 e eşit yani boş demek 
      
        }
    

    public boolean isFull() {
      return top==this.size -1; 

}
}
