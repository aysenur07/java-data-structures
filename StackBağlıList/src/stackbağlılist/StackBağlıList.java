/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package stackbağlılist;

import java.util.Scanner;

/**
 *
 * @author aesar
 */
public class StackBağlıList {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
    Scanner sc= new Scanner(System.in);
        System.out.println("stack yapısına kaç eleman girmek istersiniz");
        int n= sc.nextInt();
    StackYapısı liste = new StackYapısı (n);
    int secim=-1,sayı;
    while(secim!=0){
        System.out.println("1 -ekle");
        System.out.println("2 -çıkar");
        System.out.println("3 - en üsttekini göster");
        System.out.println("4 -yazdır");
        System.out.println("0 - çıkış");
        System.out.println("seçiminiz:  ");
        secim=sc.nextInt();
        switch(secim){
            case 1: System.out.println("sayı: ");
            sayı=sc.nextInt();
            liste.push(sayı); break;
  
            case 2: liste.pop(); break;
   
            case 3 :liste.topGöster(); break;
            case 4: liste.print();break;
            case 0:System.out.println("çıkış yaptınız");
            default:System.out.println("hatalı seçim [0,4]"); break;
            
           
       
    
    
    }}}}
    
    
            
    

