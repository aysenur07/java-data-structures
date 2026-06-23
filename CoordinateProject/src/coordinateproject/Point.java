/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package coordinateproject;

/**
 *
 * @author aesar
 */
public class Point {
    private double x;
    private double y;
    
    public Point(){
        this.x=0.0;
        this.y=0.0;
    }
    public Point (double x, double y){
        this.x=x;
        this.y=y;
    }
    public double getX(){
        return this.x;
    }
    public double getY(){
        return this.y;
    }
    public void setX(double x){
        this.x=x;
    }
    public void setY(double y){
        this.y=y;
    }
    public double calculateDistance(Point p){
        double dif_x=this.x - p.getX();
        double dif_y=this.y - p.getY();
        double distance = Math.sqrt(Math.pow(dif_x,2)+ Math.pow(dif_y,2));
          return distance;
    }
}



