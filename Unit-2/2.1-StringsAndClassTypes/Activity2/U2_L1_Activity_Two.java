

import java.util.Scanner;

public class U2_L1_Activity_Two
{
  public static void main(String[] args)
  {
    
    Scanner scan = new Scanner(System.in);
    
    
    String itemName = "apple pie";
    System.out.println("The current order is " + itemName);
    
    System.out.println("I want to eat something else, what do you want to eat?");
    itemName = scan.nextLine();
    
    
    System.out.println("The order has changed to " + itemName);
  }
}
