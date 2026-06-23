/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package filecreating;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

/**
 *
 * @author aesar
 */
public class FileCreating {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args)throws IOException {
        // TODO code application logic here
    File file = new File ("kod.txt");
    if(!file.exists()){
        file.createNewFile();}
    
        String val="kodlama vakti";
        FileWriter fWriter= new FileWriter(file,false);
        BufferedWriter bWriter=new BufferedWriter(fWriter);
        bWriter.write(val);
        bWriter.write("\nJava Dersleri");
        bWriter.close();
        
        FileReader fReader= new FileReader(file);
        String line;
        BufferedReader bReader= new BufferedReader(fReader);
        while((line = bReader.readLine())!=null){
            System.out.println(line);
        }
        bReader.close();
                
        }
        
        
    }
    
    
    

