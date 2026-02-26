

import java.util.Scanner;

class U1_L2_Activity_Two 
{
  public static void main(String[] args) 
  {
    
    Scanner scan = new Scanner(System.in);
    
    
    System.out.println("Please enter four names:");
    String firstName = scan.nextLine();
    String secondName = scan.nextLine();
    String thirdName = scan.nextLine();
    String fourthName = scan.nextLine();
    
    
    System.out.println("");
    System.out.println(fourthName + " " + secondName + " " + thirdName + " " + firstName);
    
  }
}
