

import java.util.Scanner;

public class U4_L2_Activity_Two
{
  public static void main(String[] args)
  {
    
    Scanner scan = new Scanner(System.in);
    
    
    System.out.println("Enter a positive integer:");
    System.out.print("> "); int num = scan.nextInt();
    
    
    int c = 1; 
    int n = 10;
    int answer = 0;
    int resid = 0;
    
    
    while (c <= String.valueOf(num).length())
    {
      answer = (num % n) - resid;
      resid = resid + answer; 
      System.out.println(answer);
      n *= 10; 
      c++;
    }
  }
}