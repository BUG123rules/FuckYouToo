import java.util.ArrayList;

public class U7_L6_Activity_Two
{
  public static int insertSort(ArrayList<Integer> list)
  {
    
    int count = 0;
    
    for (int pos = 1; pos < list.size(); pos++)
    {
      
      int temp = list.get(pos);
      int index = pos;
      
      for (int rPos = index; rPos > 0; rPos--)
      {
        
        count++;
        
        if (index > 0 && temp < list.get(index - 1))
        {
          list.set(index, list.get(index - 1));
          index--;
        }
        else
        {
          break;
        }
      }
      list.set(index, temp);
    }

    
    return count;
  }
}