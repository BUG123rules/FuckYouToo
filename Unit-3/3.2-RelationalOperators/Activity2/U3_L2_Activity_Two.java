

import java.util.Scanner;

public class U3_L2_Activity_Two
{
  public static void main(String[] args)
  {
    
    Scanner scan = new Scanner(System.in);
    
    
    System.out.println("Please enter two numbers:");
    double num1 = scan.nextDouble();
    double num2 = scan.nextDouble();
    
    
    if (num1 <= num2)
    {
      System.out.println("Smallest is: " + num1);
    }
    if (num1 > num2)
    {
      System.out.println("Smallest is: " + num2);
    }
  }
}