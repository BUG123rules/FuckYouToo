public class Player 
{
  
  
  private static int numPlayers = 0;
  private String name;
  private int hp;
  
  private int x;
  private int y;
  private int z;
  private int direction;
  
  
  
  public Player()
  {
    
    
    numPlayers++;
    
    name = "P" + numPlayers;
    System.out.print(numPlayers);
    
    hp = 20;
    
    x = 0;
    y = 0;
    z = 0;
    
    direction = 1;
  }
  
  
  public Player(String n, int a, int b, int c)
  {
    
    
    numPlayers++;
    
    name = n;
    
    hp = 20;
    
    x = a;
    y = b;
    z = c;
    
    direction = 1;
  }
  
  
  public Player(String n, int a, int b, int c, int h , int d)
  {
    
    
    numPlayers++;
    
    name = n;
    
    if (h < 0)
      hp = 0;
    else
      hp = h;
    
    x = a;
    y = b;
    z = c;
    
    if (d >= 1 && d <= 6)
      direction = d;
    else
      direction = 1;
  }
  
  
  
  public static int getNumPlayers()
  {
    return numPlayers;
  }
  
  public String getName()
  {
    return name;
  }
  
  public int getX()
  {
    return x;
  }
  
  public int getY()
  {
    return y;
  }
  
  public int getZ()
  {
    return z;
  }
  
  public int getHp()
  {
    return hp;
  }
  
  public int getDirection()
  {
    return direction;
  }
  
  public double getDistance(int a, int b, int c)
  {
    return Math.sqrt(Math.pow(a - x, 2) + Math.pow(b - y, 2) + Math.pow(c - z, 2));
  }
  
  public double getDistance(Player p)
  {
    return Math.sqrt(Math.pow(p.getX() - x, 2) + Math.pow(p.getY() - y, 2) + Math.pow(p.getZ() - z, 2)); 
  }
  
  public String toString()
  {
    return "Name: " + name + "\nHealth: " + hp + "\nCoordinates: X " + x + " Y " + y + " Z " + z + "\nDirection: " + direction;
  }
  
  
  
  public void setHp(int h)
  {
    if (h < 0)
      hp = 0;
    else
      hp = h;
  }
  
  public void setDirection(int d)
  {
    if (d >= 1 && d <= 6)
      direction = d;
  }
  
  public void move(int d, int u)
  {
    
    int direction = getDirection();
    if (d >= 1 && d <= 6)
    {
      direction = d;
    }
    
    if (direction == 1) 
    {
      x += u;
    }
    else if (direction == 2) 
    {
      x -= u;
    }
    else if (direction == 3) 
    {
      y += u;
    }
    else if (direction == 4) 
    {
      y -= u;
    }
    else if (direction == 5) 
    {
      z += u;
    }
    else if (direction == 6) 
    {
      z -= u;
    }
  }
  
  public void teleport(int a, int b, int c)
  {
    x = a;
    y = b;
    z = c;
  }
  
  public void teleport(Player p)
  {
    x = p.getX();
    y = p.getY();
    z = p.getZ();
  }
  
  public void attack(Player p, int d)
  {
    if (p.getHp() > 0)
    {
      if (p.getHp() - d >= 0)
        p.setHp(p.getHp() - d);
      else
        p.setHp(0);
      setHp(getHp() + (d / 2));
    }
  }
}