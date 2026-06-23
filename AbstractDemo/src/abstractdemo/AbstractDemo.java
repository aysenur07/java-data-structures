/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package abstractdemo;

/**
 *
 * @author aesar
 */
public class AbstractDemo {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        CustomerManager customerManager= new CustomerManager();
       
        customerManager.databaseManager= new OracleDatabaseManager();
        customerManager.databaseManager= new SqlServerDatabaseManager();
         customerManager.getCustomers();
    }
    
}
