

import java.util.Scanner;

class U1_L5_Activity_One 
{
  public static void main(String[] args) 
  {
    
    Scanner scan = new Scanner(System.in);
    
    
    System.out.println("Please enter a three digit number:");
    int num = scan.nextInt();
    
    
    System.out.println("");
    System.out.println("Here are the digits:");
    
    int digit1 = num / 100;
    System.out.println(digit1);
    
    int digit2 = num / 10 % 10;
    System.out.println(digit2);
    
    int digit3 = num % 10;
    System.out.println(digit3);
  }
}