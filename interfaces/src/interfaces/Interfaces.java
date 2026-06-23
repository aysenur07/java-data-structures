/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package interfaces;

/**
 *
 * @author aesar
 */
public class Interfaces {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        //ilk kod videosuda sadece bu kısım :
       // ICustomerDal customerDal2=new MySqlCustomerDal();
       // System.out.println(customerDal2);
       //2.videodaki kısım silip yukardakileri:aşağıda
       CustomerManager customerManager= new CustomerManager();
       customerManager.customerDal= new MySqlCustomerDal();
       customerManager.add();
       
       //CLASS' TAKİ 2.YÖNTEM İSE AŞAĞIDA :
       //CustomerManager customerManager = new CustomerManager(new OracleCustomerDal());
       //customerManager.add();
        
    }
    
}
