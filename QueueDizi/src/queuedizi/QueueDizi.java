/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package queuedizi;

/**
 *
 * @author aesar
 */
public class QueueDizi {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        QueueYapýsý kuyruk = new QueueYapýsý(5);
        kuyruk.enQueue(10);
        kuyruk.enQueue(20);
        kuyruk.enQueue(30);
        kuyruk.enQueue(40);
        kuyruk.enQueue(50);
        kuyruk.elemanSayýsý();
        kuyruk.yazdýr();
        kuyruk.deQueue();
        System.out.println("kuyruðun baþýndaki eleman " +kuyruk.dizi[kuyruk.front]);
        System.out.println("kuyruðun sonundaki eleman " + kuyruk.dizi[kuyruk.rear]);
        
        
    }
    
}
