/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package lucasnumbers;

/**
 *
 * @author aesar
 */
public class LucasNumbers {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
          // QUESTİON 3 LUCAS NUMBERS
        System.out.println("lucas numbers : " );
          for(int n=0;n<8;n++){
        System.out.println("___________________________");
        System.out.println("n    |   "   +"|  L(n)");
        System.out.println(n + "   |   |  " +lucas(n));
        }
        }  
     public static int lucas(int n ){
      if(n==0){
          return 2 ;
      }
      if(n ==1){
          return 1 ;
      }
      return lucas(n-1)+ lucas(n-2);
       
            
              
              
   }
}
    

        
        

    