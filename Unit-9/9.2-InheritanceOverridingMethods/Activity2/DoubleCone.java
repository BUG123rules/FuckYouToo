public class DoubleCone extends Cone
{
  
  private String flavor;
  private String flavor2;
  private String topping;
  
  
  public DoubleCone(String f, boolean w)
  {
    
    super(f, w);
    flavor = f;
    flavor2 = f;
  }
  
  
  public DoubleCone(String f1, String f2, boolean w)
  {
    
    super(f1, w);
    flavor = f1;
    flavor2 = f2;
  }
  
  
  public void setFlavor(String f)
  {
    
    super.setFlavor(f);
    flavor = f;
    flavor2 = f;
  }
  
  
  public void setFlavor(String f1, String f2)
  {
    
    super.setFlavor(f1);
    flavor = f1;
    flavor2 = f2;
  }
  
  
  public void addTopping(String t)
  {
    
    topping = t;
  }
  
  
  public String toString()
  {
    
    String output = "double " + super.toString();
    
    
    if (flavor.equals(flavor2)) 
    {
      output += " x2";
    }
    else 
    {
      output += " and " + flavor2;
    }
    
    
    if (topping != null)
      output += " with " + topping;
    
    
    return output;
  }
}