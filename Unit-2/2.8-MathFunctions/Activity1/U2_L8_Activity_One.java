

import java.util.Scanner;
import testing.Math;

public class U2_L8_Activity_One
{
  public static void main(String[] args)
  {
    
    Scanner scan = new Scanner(System.in);
    
    
    System.out.println("Enter a positive integer:");
    int n = scan.nextInt();
    
    
    System.out.println((int) Math.round((Math.random() * n) + 2));
    System.out.println((int) Math.round((Math.random() * n) + 2));
    System.out.println((int) Math.round((Math.random() * n) + 2));
  }
}
