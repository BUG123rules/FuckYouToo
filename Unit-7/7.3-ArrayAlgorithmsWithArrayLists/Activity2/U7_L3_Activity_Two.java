import java.util.ArrayList;

public class U7_L3_Activity_Two
{
  public static void printStatistics(ArrayList<Integer> list)
  {
    
    int sum = 0;
    String mode = "no single mode";
    
    int count = 0, maxCount = 1, savedNum = 0;
    
    
    for (Integer num: list)
    {
      
      sum += num;
      
      count = 0;
      for (Integer num2: list)
      {
        if (num == num2)
          count++;
      }
      
      if (num != savedNum)
      {
        if (count > maxCount)
        {
          mode = num.toString();
          
          savedNum = num;
          maxCount = count;
        }
        else if (count == maxCount)
        {
          mode = "no single mode";
        }
      }
    }
    
    double avg = (double) sum / list.size();
    
    
    System.out.println("Sum: " + sum + "\nAverage: " + avg + "\nMode: " + mode);
  }
}
