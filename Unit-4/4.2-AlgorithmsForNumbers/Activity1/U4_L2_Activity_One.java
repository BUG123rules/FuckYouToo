

import java.util.Scanner;

public class U4_L2_Activity_One
{
  public static void main(String[] args)
  {
    
    Scanner scan = new Scanner(System.in);
    
    
    System.out.println("Enter two numbers:");
    int num1 = scan.nextInt(), num2 = scan.nextInt();
    
    
    System.out.print("");
    while (num1 < num2)
    {
      if (num1 % 2 == 0) 
      {
        num1++;
        System.out.print(num1 + " ");
      }
      else
      {
        System.out.print(num1 + " ");
      }
      num1++;
    }
  }
}