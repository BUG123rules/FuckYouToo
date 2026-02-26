public class Rectangle
{
  
  private double bs, ht;
  
  
  
  public Rectangle()
  {
    bs = 1;
    ht = 1;
  }
  
  
  public Rectangle(double x, double y)
  {
    if (x > 1)
      bs = x;
    else
      bs = 1;
    if (y > 1)
      ht = y;
    else
      ht = 1;
  }
  
  
  public boolean equals(Rectangle x)
  {
    return (bs == x.getBase()) && (ht == x.getHeight());
  }
  
  
  public double getArea()
  {
    return bs * ht;
  }
  
  
  public double getBase()
  {
    return bs;
  }
  
  
  public double getDiagonal()
  {
    return Math.sqrt(Math.pow(bs, 2) + Math.pow(ht, 2));
  }
  
  
  public double getHeight()
  {
    return ht;
  }
  
  
  public double getPerimeter()
  {
    return (bs * 2) + (ht * 2);
  }
  
  
  public void setBase(double x)
  {
    if (x > 0)
    {
      bs = x;
    }
  }
  
  
  public void setHeight(double x)
  {
    if (x > 0)
    {
      ht = x;
    }
  }
  
  
  public String toString()
  {
    String str = "rectangle with base " + bs + ", height " + ht;
    return str;
  }
}