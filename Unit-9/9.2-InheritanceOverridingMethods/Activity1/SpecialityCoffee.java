public class SpecialityCoffee extends Coffee 
{
  
  private String flavor;

  
  public SpecialityCoffee() 
  {
    
    super();
    flavor = "vanilla";
  }

  
  public SpecialityCoffee(String size, String type, String flavor) 
  {
    
    this(size, false, 1, type, flavor);
  }

  
  public SpecialityCoffee(String size, boolean isSkinny, int shots, String type, String flavor)
  {
    
    super(size, isSkinny, shots, type);
    this.flavor = flavor;
  }
  
  
  public int getPrice()
  {
    
    int price = super.getPrice();
    
    
    if (super.getSize().matches("large|extra large")) 
    {
      price += 50;
    }
    else 
    {
      price += 30;
    }
    
    
    return price;
  }
  
  
  public String toString() 
  {
    
    return super.toString() + " with " + flavor;
  }

}