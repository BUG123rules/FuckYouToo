

import java.util.Scanner;

class U1_L4_Activity_One
{
  public static void main(String[] args)
  {
    
    Scanner scan = new Scanner(System.in);
    
    
    System.out.println("Enter starting number (must be an integer)");
    System.out.print(">");
    int num = scan.nextInt();
    
    
    num++;
    System.out.println("number is now " + num);
    num++;
    System.out.println("number is now " + num);
    num++;
    System.out.println("number is now " + num);
    num++;
    System.out.println("number is now " + num);
    num--;
    System.out.println("number is now " + num);
    num--;
    System.out.println("number is now " + num);
    num--;
    System.out.println("number is now " + num);
    num--;
    System.out.println("number is now " + num);
  }
}