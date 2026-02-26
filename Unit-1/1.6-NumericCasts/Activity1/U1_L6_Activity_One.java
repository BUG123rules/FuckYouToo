

import java.util.Scanner;

class U1_L6_Activity_One 
{
  public static void main(String[] args) 
  {
    
    Scanner scan = new Scanner(System.in);

    
    System.out.println("Please enter the numerator:");
    int numer = scan.nextInt();
    System.out.println("Please enter the denominator:");
    int denom = scan.nextInt();
    
    
    double decimal = (double) numer / denom;
    
    
    System.out.println("");
    System.out.println("The decimal value is: " + decimal);
  }
}
