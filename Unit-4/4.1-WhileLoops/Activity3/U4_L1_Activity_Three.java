

import java.util.Scanner;

public class U4_L1_Activity_Three
{
  public static void main(String[] args)
  {
    
    Scanner scan = new Scanner(System.in);
    
    
    System.out.println("Input a word:");
    String word = scan.nextLine();
    
    int n = 2;
    
    
    for (int i = 0; i <= word.length();)
    {
      if (word.indexOf(word) % 2 == 0)
      {
        System.out.print(word.substring(i, i + n)); i += 3;
        while (i + n > word.length())
          n--;
      }
    }
  }
}
