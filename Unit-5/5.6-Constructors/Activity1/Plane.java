public class Plane
{
  private int location;
  private String str = "";
  
  
  public Plane()
  {
    
    location = 0;
  }
  
  
  public Plane(int loc)
  {
    
    if (loc >= -2000 && loc <= 2000)
    {
      location = loc;
    }
    
    else
    {
      location = 0;
    }
  }
  
  
  public void upward()
  {
    if (location + 100 <= 2000)
    {
      location += 100;
    }
  }
  
  
  public void downward()
  {
    if (location - 100 >= -2000)
    {
      location -= 100;
    }
  }
  
  
  public int getLocation()
  {
    return location;
  }
  
  
  public String toString()
  {
    str = "";
    for(int i = location / 100; i > -20; i--)
    {
      str += " ";
    }
    str += "@";
    return str;
  }
}