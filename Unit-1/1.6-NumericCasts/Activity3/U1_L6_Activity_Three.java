

import java.util.Scanner;

class U1_L6_Activity_Three 
{
  public static void main(String[] args) 
  {
    
    Scanner scan = new Scanner(System.in);
    
    System.out.println("Please input a decimal number:");
    double decimal = scan.nextDouble();
    
    
    double tenth = ((decimal - (int) decimal) * 10); 
    double hundr = ((tenth - (int) tenth) * 10); 
    double thous = ((hundr - (int) hundr) * 10); 
    
    System.out.println("Answer: " + (int) tenth + " " + (int) hundr + " " + (int) thous);
  }
}
