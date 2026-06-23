/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package linkedhashmaptreemap;

import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;

/**
 *
 * @author aesar
 */
public class LinkedHashMapTreeMap {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        
        TreeMap ogr = new TreeMap();
        ogr.put(90,"ayşe");
        ogr.put(30,"medine");
        ogr.put(50, "emirhan");
        Set set = ogr.entrySet();
        Iterator i =set.iterator();
        
        while(i.hasNext()){
            Map.Entry item = (Map.Entry)i.next();
            System.out.println(item.getKey() + "=>" + item.getValue());
            
            
        }
        LinkedHashMap ogr1= new LinkedHashMap();
         ogr1.put(90,"ayla");
        ogr1.put(30,"mehmet");
        ogr1.put(50, "emirhan");
        Set set1 = ogr1.entrySet();
        Iterator i1 =set1.iterator();
        
        while(i1.hasNext()){
            Map.Entry item1 = (Map.Entry)i1.next();
            System.out.println(item1.getKey() + "=>" + item1.getValue());
        }
        
       HashMap ogr2= new HashMap();
         ogr2.put(90,"ayşe");
        ogr2.put(30,"melis");
        ogr2.put(50, "ali");
        Set set2 = ogr2.entrySet();
        Iterator i2 =set2.iterator();
        
        while(i2.hasNext()){
            Map.Entry item2 = (Map.Entry)i2.next();
            System.out.println(item2.getKey() + "=>" + item2.getValue());
        }
        
        
    }
    
}
