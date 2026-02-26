

import java.util.Scanner;
 
public class U2_L4_Activity_One
{
  public static void main(String[] args)
  {
    
    Scanner scan = new Scanner(System.in);
    
    
    
    System.out.println("Enter first string");
    String s1 = scan.nextLine();
    
    System.out.println("Enter second string");
    String s2 = scan.nextLine();
    
    System.out.println("Enter number of letters from each word");
    int n = scan.nextInt();
    
    
    
    System.out.println(s1.substring(s1.length() - n, s1.length()) + s2.substring(0, n));
  }
}
