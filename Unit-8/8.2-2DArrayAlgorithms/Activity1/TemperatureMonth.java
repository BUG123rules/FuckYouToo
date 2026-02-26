public class TemperatureMonth
{
  private double[][] temperatures;

  public TemperatureMonth(double[][] t)
  {
    temperatures = t;
  }

  public double[] getMaxTempWeekly()
  {
    
    double[] arr = new double[temperatures.length];

    
    for (int pos = 0; pos < temperatures.length; pos++)
    {
      
      double maxTemp = temperatures[pos][0];
      
      for (int pos2 = 0; pos2 < temperatures[pos].length; pos2++)
      {
        if (temperatures[pos][pos2] > maxTemp)
          maxTemp = temperatures[pos][pos2];
      }
      
      arr[pos] = maxTemp;
    }
    
    
    return arr;
  }

  public double[] getMinTempWeekly()
  {
    
    double[] arr = new double[temperatures.length];

    
    for (int pos = 0; pos < temperatures.length; pos++)
    {
      
      double minTemp = temperatures[pos][0];
      
      for (int pos2 = 0; pos2 < temperatures[pos].length; pos2++)
      {
        if (temperatures[pos][pos2] < minTemp)
          minTemp = temperatures[pos][pos2];
      }
      
      arr[pos] = minTemp;
    }
    
    
    return arr;
  }

  public double getRange()
  {
    
    double min = temperatures[0][0], max = temperatures[0][0];
    
    
    for (int pos = 0; pos < temperatures.length; pos++)
    {
      
      for (int pos2 = 0; pos2 < temperatures[pos].length; pos2++)
      {
        
        if (temperatures[pos][pos2] > max)
          max = temperatures[pos][pos2];
        
        if (temperatures[pos][pos2] < min)
          min = temperatures[pos][pos2];
      }
    }
    
    
    return max - min;
  }

  public double getCertainTemp(int week, int day)
  {
    
    return temperatures[week][day];
  }
}