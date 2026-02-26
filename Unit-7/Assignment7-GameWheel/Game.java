import java.util.ArrayList;

public class Game
{
  public static void play(GameWheel g)
  {
    
    String spin = "";
    int totalPrize = 0;
    ArrayList<String> spins = new ArrayList<String>();
    
    
    for (int trial = 0; trial < 3; trial++)
    {
      
      int pos = (int)(Math.random() * 20);
      
      int amount = g.getSlice(pos).getPrizeAmount();
      totalPrize += amount;
      
      spin += "\nSpin " + (trial + 1) + " - " + g.getSlice(pos);
      spins.add(g.getSlice(pos).getColor());
    }
    
    
    boolean bonus = true;
    for (int pos = 0; pos < spins.size() - 1; pos++)
    {
      if (spins.get(pos).equals(spins.get(pos + 1)))
      {
        continue;
      }
      else
      {
        bonus = false;
      }
    }
    
    
    if (bonus)
    {
      
      totalPrize *= 2;
      
      System.out.println("Total prize money: $" + totalPrize + "\n" + spin);
      System.out.println("Three " + spins.get(0) + "s = double your money!");
    }
    else
    {
      
      System.out.println("Total prize money: $" + totalPrize + "\n" + spin);
    }
  }
}