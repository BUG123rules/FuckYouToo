

import java.util.Scanner;

public class U2_L8_Activity_Two
{
  public static void main(String[] args)
  {
    
    Scanner scan = new Scanner(System.in);
    
    
    
    System.out.println("Enter the first x-coordinate:");
    double x1 = scan.nextDouble();
    System.out.println("Enter the second x-coordinate:");
    double x2 = scan.nextDouble();
    
    System.out.println("Enter the first y-coordinate:");
    double y1 = scan.nextDouble();
    System.out.println("Enter the second y-coordinate:");
    double y2 = scan.nextDouble();
    
    
    double m = (y2 - y1) / (x2 - x1);
    
    
    System.out.println("Slope: " + m);
  }
}