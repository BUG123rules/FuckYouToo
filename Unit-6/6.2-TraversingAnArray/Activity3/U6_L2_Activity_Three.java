public class U6_L2_Activity_Three
{
  public static int numDivisible(int num, int[] arr)
  {
    
    int divisor = num; 
    int numsDivisible = 0; 
    
    
    for (int i = 0; i < arr.length; i++)
    {
      if (arr[i] % divisor == 0)
      {
        numsDivisible++;
      }
    }
    
    
    return numsDivisible;
  }
}
