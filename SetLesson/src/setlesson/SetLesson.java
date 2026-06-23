/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package setlesson;

import java.util.HashSet;
import java.util.Iterator;
import java.util.Scanner;
import java.util.Set;

/**
 *
 * @author aesar
 */
public class SetLesson {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        
        Set <String> set= new HashSet<String>();
        set.add("bir");
        set.add("iki");
        set.add("bir");
        set.add("4");
       // set.remove("bir"); (dersek eğer bir gider )
        set.forEach(e-> System.out.println(e));
        Iterator<String> it= set.iterator();
      //  while(it.hasNext()){
          //  System.out.println("it geziyor: " + it.next());
          while(it.hasNext()){
              String e = it.next();
              System.out.println("it geziyor :" + e);
              if(e.equals("4"))
                  it.remove();
          }
          set.forEach(e->System.out.println(e));
          
          
          // HACKERRANK SORU
      // System.out.println("....................");
      //   Scanner s = new Scanner(System.in);
       // int t = s.nextInt();
      //  String [] pair_left = new String[t];
      //  String [] pair_right = new String[t];
        
        // for (int i = 0; i < t; i++) {
           // pair_left[i] = s.next();
            //pair_right[i] = s.next();
        // }

      //  Set<String> pairSet = new HashSet<>();
        //int count=0;
       // for (int i = 0; i < t; i++) {
         //   String st= pair_left[i]+"."+pair_right[i];
           // if (pairSet.add(st)){
             //   count++;
               // System.out.println(count);
                
         //   }
           
        //}
        

   
          
    }}
    
