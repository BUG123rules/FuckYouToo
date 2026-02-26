

import java.util.Scanner;
import shapes.*;

public class U2_L6_Activity_Two
{
  public static void main(String[] args)
  {
    
    Scanner scan = new Scanner(System.in);
    
    
    
    System.out.println("Enter number of sides: ");
    System.out.print("> ");
    int sNum = scan.nextInt();
    
    System.out.println("Enter the side length: ");
    System.out.print("> ");
    double sLength = scan.nextDouble();
    
    
    RegularPolygon polygon = new RegularPolygon(sNum, sLength);
        
    
    
    System.out.println("Area with " + polygon.getNumSides() + " sides: " + polygon.getArea());
    
    System.out.println("Incrementing the number of sides by two");
    polygon.addSides(2);
    System.out.println("Area with " + polygon.getNumSides() + " sides: " + polygon.getArea());
  }
}
