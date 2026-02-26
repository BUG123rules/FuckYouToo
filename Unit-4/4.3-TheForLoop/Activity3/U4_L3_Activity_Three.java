

import java.util.Scanner;

public class U4_L3_Activity_Three
{
  public static void main(String[] args)
  {
    
    Scanner scan = new Scanner(System.in);
    
    
    System.out.println("Enter a number between 0 and 50:");
    int num = scan.nextInt();
    
    
    int c = 0;
    
    
    
    if (num > 0 && num < 50)
    {
      for (int i = num; i <= 50; i++)
      {
        System.out.print(i + " ");
        c++;
        if (c == 5)
        {
          System.out.println("");
          c = 0;
        }
      }
    }
    else 
      System.out.println("error");
  }
}