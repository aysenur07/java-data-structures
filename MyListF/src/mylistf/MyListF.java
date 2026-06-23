/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package mylistf;

/**
 *
 * @author aesar
 */
public class MyListF {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        TekYonluLýst tyList= new TekYonluLýst();
        tyList.basaEkle(45);
        tyList.basaEkle(50);
        tyList.sonaEkleme(100);
         tyList.sonaEkleme(39);
        
        System.out.println("baþtaki duðum :" +tyList.head.data);
        System.out.println("sondaki düðüm :" +tyList.tail.data);
        tyList.arayaekleme(3,25);
        tyList.arayaekleme(4,70);
        tyList.arayaekleme(0,3);
         tyList.printAll();
        /*/BAÞTAN ELEMAN SÝLME 
     
       tyList.bastanSil();
       tyList.bastanSil();
       tyList.printAll();
       tyList.bastanSil();
       tyList.printAll();
       tyList.bastanSil();
       tyList.bastanSil();
       tyList.bastanSil();
       tyList.printAll();*/
        
        /*SONDAN ELEMAN SÝLME 
        tyList.sondanSil();
        tyList.sondanSil();
        tyList.sondanSil();
        tyList.sondanSil();
        tyList.printAll();*/
        
        //ARADAN ELEMAN SÝLME 
       tyList.aradanSil(2);
       tyList.aradanSil(3);
       tyList.aradanSil(4);
   tyList.printAll();
        
    }
    
}
