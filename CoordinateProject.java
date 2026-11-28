
package coordinateproject;


public class CoordinateProject {

    
    public static void main(String[] args) {
       
        Point center = new Point();
        double radius = 5.0;
        
        Circle c = new Circle(radius,center);
        
        System.out.println(c.getArea());
        System.out.println(c.getPerimeter());
        
        c.setRadius(0.5);
        System.out.println(c.getArea());
        System.out.println(c.getPerimeter());
        
        
    }
    
}
