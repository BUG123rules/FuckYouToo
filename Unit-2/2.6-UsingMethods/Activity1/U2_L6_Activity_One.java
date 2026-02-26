

import java.util.Scanner;
import shapes.*;

public class U2_L6_Activity_One
{
  public static void main(String[] args)
  {
    
    Scanner scan = new Scanner(System.in);
    
    
    System.out.println("Enter the radius of the circle:");
    System.out.print("> ");
    double r = scan.nextDouble();
    Circle s = new Circle(r);
    
    
    System.out.println("A circle with a radius " + s.getRadius() + " has a circumference of " + s.getCircumference() + " and an area of " + s.getArea());
  }
}
