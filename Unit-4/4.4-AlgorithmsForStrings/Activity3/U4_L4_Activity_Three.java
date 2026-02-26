

import java.util.Scanner;

public class U4_L4_Activity_Three
{
  public static void main(String[] args)
  {
    
    Scanner scan = new Scanner(System.in);
    
    
    System.out.println("Enter two strings:");
    String str1 = scan.nextLine();
    String str2 = scan.nextLine();
    
    
    if (str1.length() == str2.length()) 
    {
      for (int i = str1.length(); i > 0; i--)
      {
        System.out.print(str2.substring(i - 1, i));
        System.out.print(str1.substring(i - 1, i));
      }
    }
    else 
    {
      System.out.println("error");
    }
  }
}