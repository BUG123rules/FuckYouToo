

import java.util.Scanner;
import assignment2.Airplane;

public class Assignment2
{
  public static void main(String[] args)
  {
    
    Scanner scan = new Scanner(System.in);
    
    
    System.out.println("Enter the details of the third airplane (call-sign, distance, bearing and altitude):");
    
    String pCSign = scan.nextLine().toUpperCase(); 
    Double pDist = scan.nextDouble(); 
    Integer pBear = scan.nextInt(); 
    Integer pAlti = scan.nextInt(); 
    System.out.println("");
    
    
    
    Airplane plane1 = new Airplane("AAA01", 1.0, 0, 0);
    
    Airplane plane2 = new Airplane("AAA02", 15.8, 128, 30000);
    
    Airplane plane3 = new Airplane(pCSign, pDist, pBear, pAlti);
    
    
    
    System.out.println("Initial Positions:");
    System.out.println("\"Airplane 1\": " + plane1.toString()); 
    System.out.println("\"Airplane 2\": " + plane2.toString()); 
    System.out.println("\"Airplane 3\": " + plane3.toString()); 
    System.out.println("");
    
    System.out.println("Initial Distances:");
    double distDiff1 = plane1.distTo(plane2); 
    System.out.println("The distance between Airplane 1 and Airplane 2 is " + distDiff1 + " miles.");
    double distDiff2 = plane1.distTo(plane3); 
    System.out.println("The distance between Airplane 1 and Airplane 3 is " + distDiff2 + " miles.");
    double distDiff3 = plane2.distTo(plane3); 
    System.out.println("The distance between Airplane 2 and Airplane 3 is " + distDiff3 + " miles.");
    System.out.println("");
    
    System.out.println("Initial Height Differences:");
    int altiDiff1 = (int) Math.abs(plane1.getAlt() - plane2.getAlt()); 
    System.out.println("The difference in height between Airplane 1 and Airplane 2 is " + altiDiff1 + " feet.");
    int altiDiff2 = (int) Math.abs(plane1.getAlt() - plane3.getAlt()); 
    System.out.println("The difference in height between Airplane 1 and Airplane 3 is " + altiDiff2 + " feet.");
    int altiDiff3 = (int) Math.abs(plane2.getAlt() - plane3.getAlt()); 
    System.out.println("The difference in height between Airplane 2 and Airplane 3 is " + altiDiff3 + " feet.");
    System.out.println("");
    
    
    
    plane1.move(distDiff3, 65); 
    
    plane1.gainAlt();
    plane1.gainAlt();
    plane1.gainAlt();
    
    plane2.move(8, 135); 
    
    plane2.loseAlt();
    plane2.loseAlt();
    
    plane3.move(5, 55); 
    
    plane3.loseAlt();
    plane3.loseAlt();
    plane3.loseAlt();
    plane3.loseAlt();
    
    
    
    System.out.println("New Positions:");
    System.out.println("\"Airplane 1\": " + plane1.toString()); 
    System.out.println("\"Airplane 2\": " + plane2.toString()); 
    System.out.println("\"Airplane 3\": " + plane3.toString()); 
    System.out.println("");
    
    System.out.println("New Distances:");
    distDiff1 = plane1.distTo(plane2); 
    System.out.println("The distance between Airplane 1 and Airplane 2 is " + distDiff1 + " miles.");
    distDiff2 = plane1.distTo(plane3); 
    System.out.println("The distance between Airplane 1 and Airplane 3 is " + distDiff2 + " miles.");
    distDiff3 = plane2.distTo(plane3); 
    System.out.println("The distance between Airplane 2 and Airplane 3 is " + distDiff3 + " miles.");
    System.out.println("");
    
    System.out.println("New Height Differences:");
    altiDiff1 = (int) Math.abs(plane1.getAlt() - plane2.getAlt()); 
    System.out.println("The difference in height between Airplane 1 and Airplane 2 is " + altiDiff1 + " feet.");
    altiDiff2 = (int) Math.abs(plane1.getAlt() - plane3.getAlt()); 
    System.out.println("The difference in height between Airplane 1 and Airplane 3 is " + altiDiff2 + " feet.");
    altiDiff3 = (int) Math.abs(plane2.getAlt() - plane3.getAlt()); 
    System.out.println("The difference in height between Airplane 2 and Airplane 3 is " + altiDiff3 + " feet.");
    System.out.println("");
  }
}
