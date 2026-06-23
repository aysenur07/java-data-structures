/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package interfaces;

/**
 *
 * @author aesar
 */
public class CustomerManager {
    ICustomerDal customerDal;
    public void add(){
        //iş kodları yazılır
       customerDal.Add();
    }
    
    //2.YÖNTEM İSE AŞAĞIDA :
    
    
    //public class CustomerManager {
   // ICustomerDal customerDal;
    // public CustomerManager(ICustomerDal customerDal){
    // this.customerDal= customerDal;}
   // public void add(){
        //iş kodları yazılır
      // customerDal.Add();
}
