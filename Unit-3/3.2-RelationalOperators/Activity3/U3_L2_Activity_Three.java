

import java.util.Scanner;

public class U3_L2_Activity_Three
{
  public static void main(String[] args)
  {
    
    Scanner scan = new Scanner(System.in);
    
    
    System.out.println("What is the temperature?");
    double temp = scan.nextDouble();
    
    
    if (temp < 97 || temp > 99)
    {
      System.out.println("NOT NORMAL");
    }
  }
}