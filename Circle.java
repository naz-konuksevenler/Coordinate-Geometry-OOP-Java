
package coordinateproject;


public class Circle {
    
    private double radius;
    private Point center;
    private double perimeter;
    private double area;
    
    public void calculatePerimeter(){
        this.perimeter = Math.PI*2*this.radius; 
    }
    
    public void calculateArea(){
        this.area = Math.PI*Math.pow(this.radius, 2);
    }
    
    public Circle(){
        this.radius = 1.0;
        this.center = new Point();
        this.calculatePerimeter();
        this.calculateArea();;
    }
    
    public Circle(double radius, Point center){
        this.radius = radius;
        this.center = center;
        this.calculatePerimeter();
        this.calculateArea();
    }
    
    public double getRadius(){
        return this.radius;
    }
    
    public Point getCenter(){
        return this.center;
    }
    
    public double getPerimeter(){
        return this.perimeter;
    }
    
    public double getArea(){
        return this.area;
    }
    
    public void setRadius(double radius){
        this.radius = radius;
        calculateArea();
        calculatePerimeter();
    }
    
    public void setCenter(Point center){
        this.center = center; 
    }
    
}
