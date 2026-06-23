/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package maplesson;

import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map.Entry;
import java.util.Scanner;
import java.util.TreeMap;

/**
 *
 * @author aesar
 */
public class MapLesson {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        HashMap <String, Integer> hm= new HashMap<String,Integer>();
        hm.put("ayşenur", 12);
        hm.put("kübra",23);
        hm.put("ali", 42);
        System.out.println(hm);
        TreeMap<String,Integer> newhm= new TreeMap<String,Integer>();
       newhm.putAll(hm);
       System.out.println(newhm);
        System.out.println(hm.get("ayşenur"));
        System.out.println(newhm.firstKey());
        System.out.println(newhm.lastEntry());
        
       //tüm elemanları dolanmak için 
        for(Entry <String, Integer > eleman:hm.entrySet()){
            System.out.println(eleman);
        }
        
        //HACKERRANK SORUSU
        HashMap <String,Integer> tm= new HashMap<String,Integer>();
        Scanner sc= new Scanner(System.in);
        int n = sc.nextInt();
        sc.nextLine();
        
        for(int i=0;i<n;i++){
            String name=sc.nextLine();
            int phone=sc.nextInt();
            tm.put(name,phone);
           sc.nextLine();
        }
         while (sc.hasNext()){
             String sorgu=sc.nextLine();
             Integer phone = tm.get(sorgu);
             String result= sorgu;
             if(phone==null)
                 result="not found";
             else
                 result += "=" + phone;
             System.out.println(result);
                 
                 
             }}}
  
        
        
        
    
