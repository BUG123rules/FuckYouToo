public class U10_L1_Activity_One
{
  
  public static int count = 0;
  public static int max = 0;
  
  
  public static void printUpToEnd(int n)
  {
    
    if (count < 1)
      max = n;
      
    
    n %= 10;
    n += count * 10;
    
    
    if (n > 0)
      System.out.print(n + " ");
    
    count++;
    
    
    if (n < max)
      printUpToEnd(n);
  }
}