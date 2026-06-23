/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package stackodev;

/**
 *
 * @author aesar
 */
public class BaðlýListYapý {
    
    int size;
    int count;
    Node top;
    
    public BaðlýListYapý(int size){
        this.size=size;
        count=0;
        top=null;
}
    public void push(int data ){
        Node eleman = new Node(data);
        if(isFull()){
            System.out.println("Liste dolu ekleme yapýlamaz");
       }else{
            if(isEmpty()){
                top=eleman;
                System.out.println(top.data + "  eklendi");
            }else{
           eleman.next=top;
           top=eleman;
                System.out.println(top.data + " eklendi");
        } count++;
        }
        
    }
    public void pop(){
        if(isEmpty()){
            System.out.println("silinecek eleman yok");
        }else{
            
            if(isFull()){
                     System.out.println(top.data + " çýkartýldý");
                top=top.next;
           count--;
            }
        }
    }
    public void print (){
        if(isEmpty()){
            System.out.println("yazdýrýlcak eleman yok");
        }else{
            Node temp=top;
            while (temp!=null){
                            System.out.print(temp.data +" -->");
             temp=temp.next;}
             
        }System.out.println("son");
           
        }
    

    private boolean isFull() {
    return count==size;
}

    private boolean isEmpty() {
        return count==0;
    }
        
}