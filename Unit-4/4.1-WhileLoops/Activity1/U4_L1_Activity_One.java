

import java.util.Scanner;

public class U4_L1_Activity_One
{
  public static void main(String[] args)
  {
    
    Scanner scan = new Scanner(System.in);
    
    
    System.out.println("Enter any numbers (Enter 5 to stop)");
    int x = 0, sum = 0;
    while (x != 5)
    {
      x = scan.nextInt();
      sum += x;
    }
    sum -= 5; 
    
    
    System.out.println("Sum is " + sum);
  }
}