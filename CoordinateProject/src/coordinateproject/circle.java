/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package coordinateproject;

/**
 *
 * @author aesar
 */
public class circle {
    private double radius;
    private Point center ;
    private double perimeter;
    private double area;
    
    
    public circle(){
       this.radius=1.0;
       this.center= new Point();
       this.calculateArea();
       this.calculatePerimeter();
              
    }
    public circle(double radius ,Point center){  
         this.center=center;
         this.radius=radius;
         this.calculateArea();
         this.calculatePerimeter();
        
    }  
    private void calculatePerimeter(){
        this.perimeter= 2*Math.PI*radius;
    }
    private void calculateArea(){
        this.area=Math.PI*(Math.pow(radius,2));
}
    public double getRadius(){
        return this.radius;
    }
    public double getPerimeter(){
        return this.perimeter;
    }
    public double getArea(){
        return this.area;
    }
    public Point getCenter(){
        return this.center;
    }
    public void setCenter(Point center){
        this.center= center;
    }
    public void setRadius(double radius){
        this.radius= radius;
        calculatePerimeter();
        calculateArea();
    }
    }
    
        

