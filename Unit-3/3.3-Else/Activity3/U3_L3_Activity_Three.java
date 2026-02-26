

import java.util.Scanner;

public class U3_L3_Activity_Three
{
  public static void main(String[] args)
  {
    
    Scanner scan = new Scanner(System.in);
    
    
    System.out.println("Please enter two integers:");
    System.out.print("> ");
    int x1 = scan.nextInt();
    System.out.print("> ");
    int x2 = scan.nextInt();
    
    
    int calAnswer = x1 + x2;
    System.out.println(x1 + " + " + x2 + " = ?"); 
    System.out.print("> ");
    int userAnswer = scan.nextInt();
    
    
    if (userAnswer == calAnswer)
    {
      System.out.println("Correct!");
    }
    else
    {
      System.out.println("Wrong");
    }
  }
}
