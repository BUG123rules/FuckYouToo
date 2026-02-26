

import java.util.Scanner;

class U1_L4_Activity_Three 
{
  public static void main(String[] args) 
  {
    
    Scanner scan = new Scanner(System.in);
    
    
    double pi = 3.14;
    
    
    System.out.println("Enter a circumference:");
    double circumference = scan.nextDouble();
    
    
    double radius = (circumference / 2) / pi;
    System.out.println("Radius: " + radius);
    
    
    double area = (radius * radius) * pi;
    System.out.println("Area: " + area);
  }
}
