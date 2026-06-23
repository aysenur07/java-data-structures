/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package coordinateproject;

/**
 *
 * @author aesar
 */
public class CoordinateProject {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        Point p1 = new Point();
        Point p2= new Point(1.5,3); 
         double d = p1.calculateDistance(p2);
         System.out.println(d);
         Line l1= new Line (p1,p2);
         System.out.println(l1.getLength());
         l1.setP1(new Point(1.5,0));
          System.out.println(l1.getLength());
          System.out.println("quad lengths");
          Quad Q = new Quad ();
          System.out.println( "1.edge |  " + Q.getL1());
          System.out.println( "2.edge |  " + Q.getL2());
          System.out.println( "3.edge |  " + Q.getL3());
          System.out.println( "4.edge |  " + Q.getL4());

          System.out.println("...................");
         Point center = new Point();
        double radius=2.0;
         circle c = new circle (radius,center);
           System.out.println(c.getArea());
           System.out.println(c.getPerimeter());
           c.setRadius(0.5);
           System.out.println(c.getArea()); 
           System.out.println(c.getPerimeter());
         
          
        
        
        
        
        
        
    }
    
}
