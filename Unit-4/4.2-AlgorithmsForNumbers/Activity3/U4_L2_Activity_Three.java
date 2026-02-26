

import java.util.Scanner;

public class U4_L2_Activity_Three
{
  public static void main(String[] args)
  {
    
    Scanner scan = new Scanner(System.in);
    
    
    int cont = 1;
    double longitude, latitude;
    
    double farNorth = -90;
    double farSouth = 90;
    double farEast = -180;
    double farWest = 180;
    
    
    while (cont == 1)
    {
      
      System.out.println("Please enter the longitude:");
      longitude = scan.nextDouble();
      
      System.out.println("Please enter the latitude:");
      latitude = scan.nextDouble();
      
      
      if ((longitude >= -180 && longitude <= 180) && (latitude >= -90 && latitude <= 90))
      {
        if (latitude > farNorth)
          farNorth = latitude;
        if (latitude < farSouth)
          farSouth = latitude;
        if (longitude > farEast)
          farEast = longitude;
        if (longitude < farWest)
          farWest = longitude;
      }
      else 
      {
        System.out.println("Incorrect Latitude or Longitude");
      }
      
      System.out.println("Would you like to enter another location?");
      cont = scan.nextInt();
    }
    
    
    System.out.println("Farthest North: " + farNorth);
    System.out.println("Farthest South: " + farSouth);
    System.out.println("Farthest East: " + farEast);
    System.out.println("Farthest West: " + farWest);
  }
}
