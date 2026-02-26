public class Car
{
  
  private String carMake;
  private String carModel;
  private int carYear;
  private double carMpg;
  private static int count = 0;
  private int carId;
  
  
  public Car()
  {
    
    carMake = "None";
    carModel = "None";
    carYear = 2000;
    carMpg = 0.0;
    
    count++;
    carId = count;
  }
  
  
  public Car(String make, String model, int year, double mpg)
  {
    
    carMake = make;
    carModel = model;
    
    if (year >= 1885 && year <= 2022)
    {
      carYear = year;
    }
    else if (year > 2022)
    {
      carYear = 2022;
    }
    else if (year < 1885)
    {
      carYear = 2000;
    }
    
    if (mpg >= 0)
    {
      carMpg = mpg;
    }
    else
    {
      carMpg = 0;
    }
    
    count++;
    carId = count;
  }
  
  
  public String toString()
  {
    return "ID: " + carId + "\nMake: " + carMake + "\nModel: " + carModel + "\nYear: " + carYear + "\nMPG: " + carMpg;
  }
}