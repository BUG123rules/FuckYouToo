

import java.util.Scanner;

public class U2_L8_Activity_Three
{
  public static void main(String[] args)
  {
    
    Scanner scan = new Scanner(System.in);
    
    
    System.out.println("Enter two doubles:");
    System.out.print(">");
    Double num1 = scan.nextDouble();
    System.out.print(">");
    Double num2 = scan.nextDouble();
    
    
    int diff = (int) Math.abs(Math.round(num2 - num1));
    
    
    System.out.println("Difference: " + diff);
  }
}