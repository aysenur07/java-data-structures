/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package mylistf2;

import java.util.Scanner;

/**
 *
 * @author aesar
 */
public class MyListF2 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        Scanner sc = new Scanner(System.in);
        BaðlýListe b1= new BaðlýListe();
        int secim=-1,sayý,indis;
        
            while(secim!=0){
                System.out.println("1 - Basa Ekle");
                System.out.println("2 - Sona Ekle");
                System.out.println("3 - Araya Ekle");
                System.out.println("4 - Baþtan Sil");
                System.out.println("5 - Sondan Sil ");
                System.out.println("6 - Aradan Sil");
                System.out.println("0 - Çýkýþ");
                System.out.println("SEÇÝMÝNÝZ");
            secim=sc.nextInt();
            if(secim==1){
                System.out.println("sayý: ");
            sayý=sc.nextInt();
           b1.basaEkle(sayý);}
            
            else if(secim==2){
        System.out.println("sayý:");
        sayý=sc.nextInt();
        b1.sonaEkle(sayý);
    }
            else if(secim==3){
        System.out.println("indis:");
        indis=sc.nextInt();
        System.out.println("sayý: ");
        sayý=sc.nextInt();
        b1.arayaEkle(indis,sayý);
        
    }
            else if(secim==4){
                b1.bastanSil();
            }
            else if(secim ==5){
                b1.sondanSil();
            }
            else if(secim==6){
                System.out.println("indis: ");
                indis=sc.nextInt();
                b1.aradanSil(indis);
                
            }
    
    b1.printAll();
                    
    }
    
}
}