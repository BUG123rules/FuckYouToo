

import java.util.Scanner;

class U1_L6_Activity_Two 
{
  public static void main(String[] args) 
  {
    
    Scanner scan = new Scanner(System.in);
    
    
    System.out.println("Please input two decimal numbers:");
    double decimal1 = scan.nextDouble();
    double decimal2 = scan.nextDouble();
    
    
    int int1 = (int) (decimal1 + 0.5); 
    int int2 = (int) (decimal2 + 0.5);
    int answer = int1 + int2;
    
    
    System.out.println("Answer: " + int1 + " + " + int2 + " = " + answer);
  }
}
