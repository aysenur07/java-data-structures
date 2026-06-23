/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package queuebaðlý;

/**
 *
 * @author aesar
 */
public class QueueBaðlý {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        QueueYapýsý kuyruk = new QueueYapýsý (5);
        kuyruk.enQueue(10);
        kuyruk.enQueue(20);
        kuyruk.enQueue(30);
        kuyruk.enQueue(40);
        kuyruk.enQueue(50);
        kuyruk.deQueue();//10 u siler ilk giren ilk çýkar
        kuyruk.print();
        System.out.println("kuyruktaki eleman sayýsý: " +kuyruk.count);
        System.out.println("kuyruk baþýndaki eleman " + kuyruk.front.data);
        System.out.println("kuyruk sonundaki eleman " + kuyruk.rear.data);        
    }
    
}
