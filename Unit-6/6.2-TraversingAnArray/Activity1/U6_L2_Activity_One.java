public class U6_L2_Activity_One
{
  public static boolean containsNeg(double[] arr)
  {
    
    Boolean isNegative = false; 
    
    
    for (int i = 0; i < arr.length; i++)
    {
      if (arr[i] < 0)
      {
        isNegative = true; 
        break;
      }
    }
    
    
    return isNegative;
  }
}
