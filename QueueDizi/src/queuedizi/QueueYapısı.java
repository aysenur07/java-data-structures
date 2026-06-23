/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package queuedizi;

/**
 *
 * @author aesar
 */
public class QueueYapýsý {
    int[] dizi ;
    int size ;
    int front; //dizinin baþtaki elemaný
    int rear; //dizinin sondaki elemaný 
    
    public QueueYapýsý(int size){
        this.size=size;
        dizi = new int [size]; //kuyruk yapýmýz
        front=0;
        rear=-1;
    }
    public void enQueue(int data){
        if(isFull()){
            System.out.println("stack dolu , ekleme yapamazsýnýz ");
        }else{
            rear++;
            dizi[rear]=data;
            System.out.println(dizi[rear] + " kuyruða eklendi");}}
    public void deQueue(){
        if(isEmpty()){
            System.out.println("stack boþ , çýkartýlcak eleman yok");}
        else{
            int sayý =dizi[front];
            for(int i=1;i<=rear;i++){
                dizi[i-1]=dizi[i];}
            rear--;
            System.out.println(sayý + " kuyruktan çýkarýldý");}}
    private boolean isEmpty(){
        return rear==-1;}
    private boolean isFull(){
        return rear==size-1;
                
            }
    public void elemanSayýsý(){
        System.out.println("eleman sayýsý :" +  (rear+1));
                   
        }
    public void yazdýr(){
            int i= rear ;
            System.out.print("son <-- ");
            while(i>=0){
                System.out.print(dizi[i] + " <--");
                i--;}
                System.out.print("baþ " + " \n");
    }
     
}