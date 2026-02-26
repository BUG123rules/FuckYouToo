

import java.util.Scanner;

public class U4_L4_Activity_One
{
  public static void main(String[] args)
  {
    
    Scanner scan = new Scanner(System.in);
    
    
    System.out.println("Input String:");
    String str = scan.nextLine().toLowerCase();
    
    
    int count = 0;
    
    for (int i = 0; i < str.length() - 1; i++)
    {
      if (str.substring(i, i + 2).equals("pa"))
        count++;
      else if (str.substring(i, i + 2).equals("pe")) 
        count++;
      else if (str.substring(i, i + 2).equals("pi")) 
        count++;
      else if (str.substring(i, i + 2).equals("po")) 
        count++;
      else if (str.substring(i, i + 2).equals("pu")) 
        count++;
    }
    
    
    System.out.println("Contains p followed by a vowel " + count + " times.");
  }
}