

import java.util.Scanner;

class U1_L5_Activity_Two 
{
  public static void main(String[] args) 
  {
    
    Scanner scan = new Scanner(System.in);
    
    
    System.out.println("Please enter a four digit number:");
    int num = scan.nextInt();
    
    
    System.out.println("");
    System.out.println("Here are the digits:");
    
    int digit4 = num % 10;
    System.out.println(digit4);
    
    int digit3 = num / 10 % 10;
    System.out.println(digit3);
    
    int digit2 = num / 100 % 10;
    System.out.println(digit2);
    
    int digit1 = num / 1000;
    System.out.println(digit1);
  }
}