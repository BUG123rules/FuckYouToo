

import java.util.Scanner;

public class U4_L1_5_Activity_Two
{
  public static void main(String[] args)
  {
    
    Scanner scan = new Scanner(System.in);
    
    
    int n = scan.nextInt();
    
    
    int sum = 0;
    
    
    while (n > 0)
    {
      sum = sum + n;
      n--;
    }
    
    
    System.out.println(sum);
  }
}