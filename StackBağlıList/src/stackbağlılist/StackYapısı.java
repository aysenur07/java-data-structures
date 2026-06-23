/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package stackbaðlýlist;

/**
 *
 * @author aesar
 */
public class StackYapýsý {
    int size;
    int count;
    Node top;
    public StackYapýsý(int size){
        this.size=size;
        count=0;
        top=null;
    }
    public void push(int data){
        Node eleman=new Node(data);
        if(isFull()){
            System.out.println("STACK DOLU EKLEME YAPILAMAZ");
        }else{
            if(isEmpty()){
                top=eleman;
                System.out.println(top.data +" stack'e eklendi ");
            }
            else{
                eleman.next=top;
                top=eleman;
                System.out.println(top.data + " stack 'e eklendi");
            }count ++;
            
        }
    }
    public void pop(){
        if(isEmpty()){
            System.out.println("stack boþ çýkartacak eleman yok");
        }else{
            System.out.println(top.data + " çýkarýldý.");
            top = top.next;
             count--;        }
    }
    public void print(){
        if(isEmpty()){
            System.out.println("stack boþ , yazdýrcak eleman yok");
        }else{
            Node temp=top;
            System.out.println("stacteki veriler:");
            while(temp!=null){
                System.out.println(temp.data);
                temp=temp.next;}
            System.out.println("\n");
            }
        }
    public void topGöster(){
        if(isEmpty()){
            System.out.println("stack boþ");
        }else{
            System.out.println("en üstteki düðümün datasý:" +top.data);
            
        }
    }
    
    public boolean isFull(){
        return size==count;
    }
    public boolean isEmpty(){
        return count==0;
    }
}
