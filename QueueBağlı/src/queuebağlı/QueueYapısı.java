/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package queuebaðlý;

/**
 *
 * @author aesar
 */
public class QueueYapýsý {
    Node front; //head
    Node rear;  //
    int count;
    int size;
    public  QueueYapýsý(int size){
        this.size=size;
        count=0;//kuyruk yapýsý boþ
        front=null;
        rear=null;
    }
    public void enQueue(int data){
        if(isFull()){
            System.out.println("kuyruk dolu ekleme yapýlamadý");
        }else{
            Node eleman= new Node(data);
            if(isEmpty()){
                front=eleman;
                rear=eleman;
                System.out.println(data + "kuyruða eklendi");
            } else{ 
                rear.next=eleman;
                rear=rear.next;
                System.out.println(data +" kuyruða eklendi");
                
            }count ++;
    
        }}
        public void deQueue(){
            if(isEmpty()){
                System.out.println("kuyruk boþ, silincek eleman yok");
            }else{
                System.out.println(front.data + "silindi");
                front=front.next;
                count--;
            }
        }
        public void print(){
            if(isEmpty()){
                System.out.println("kuyruk boþ eleman yok");
            }else{
                Node temp=front;
                System.out.println("baþ <--");
                while(temp!=null){
                    System.out.println(temp.data + "<--");
                temp=temp.next;
                }
                System.out.println("SON");
        
                }}
    private boolean isEmpty() {
        return count== 0;
         }
    private boolean isFull() {
        return count ==size;
        }
    }

