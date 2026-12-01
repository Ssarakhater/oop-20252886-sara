/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

package javaapplication45;

/**
 *
 * @author sara khater
 */
public class Rectangle {
    private double length;
    private double width;
     public Rectangle(){
     length=0;
     width=0;
     }

    public Rectangle(double length, double width) {
        this.length = length;
        this.width = width;
    }
   public double calculateArea(){
    return length*width;
   }
   
   public boolean isSquare(){
   if(width==length)
       return true;
   else return false;
   }

    public double getLength() {
        return length;
    }

    public double getWidth() {
        return width;
    }

    public void setLength(double length) {
        this.length = length;
    }

    public void setWidth(double width) {
        this.width = width;
    }
   
    
    
}
