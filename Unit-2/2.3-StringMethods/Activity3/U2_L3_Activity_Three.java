

import java.util.Scanner;

public class U2_L3_Activity_Three
{
  public static void main(String[] args)
  {
    
    Scanner scan = new Scanner(System.in);
    
    
    
    System.out.println("Enter first word:");
    String w1 = scan.nextLine().toLowerCase();
    
    System.out.println("Enter second word:");
    String w2 = scan.nextLine().toLowerCase();
    
    
    int wordResult = w1.compareTo(w2);
    
    
    System.out.println("Result: " + wordResult);
  }
}