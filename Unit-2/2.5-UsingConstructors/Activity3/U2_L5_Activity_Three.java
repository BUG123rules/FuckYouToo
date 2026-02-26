

import java.util.Scanner;
import shapes.*;

public class U2_L5_Activity_Three
{
  public static void main(String[] args)
  {
    
    Scanner scan = new Scanner(System.in);
    
    
    System.out.println("Type a side length:");
    double sLength = scan.nextDouble();
    
    
    RegularPolygon s1 = new RegularPolygon(sLength);
    RegularPolygon s2 = new RegularPolygon(4, sLength);
    
    
    System.out.println(s1);
    System.out.println(s2);
  }
}
