

import java.util.Scanner;

public class U2_L1_Activity_One
{
  public static void main(String[] args)
  {
    
    Scanner scan = new Scanner(System.in);
    
    
    System.out.println("What is your name?");
    String name = scan.nextLine();
    System.out.println("What is your favorite number?");
    int number = scan.nextInt();
    
    
    System.out.println("Your name is " + name + " and you like the number " + number + ".");
  }
}
