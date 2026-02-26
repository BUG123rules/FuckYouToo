public class StudentStatsArray 
{
  private final Student[] students;

  
  public StudentStatsArray(Student[] students) 
  {
    this.students = students;
  }

  
  public double averageGpa()
  {
    double total = 0;
    for (Student s: students)
    {
      total += s.getGpa();
    }
    return total / students.length; 
  }

  
  public double getGpaRange() 
  {
    double maxGpa = students[0].getGpa(), minGpa = students[0].getGpa();
    for (Student s: students)
    {
      if (s.getGpa() > maxGpa)
      {
        maxGpa = s.getGpa(); 
      }
      else if (s.getGpa() < minGpa)
      {
        minGpa = s.getGpa();
      }
    }
    return maxGpa - minGpa;
  }

  
  public String getLongestName()
  {
    String longestName = "";
    for (Student s: students)
    {
      if (s.getName().length() > longestName.length())
        longestName = s.getName();
    }
    return longestName;
  }

  
  public int getNumFreshman()
  {
    int numFreshman = 0;
    for (Student s: students)
    {
      if (s.getYear() == 1)
        numFreshman++;
    }
    return numFreshman;
  }

  
  
  public int search(String name) 
  {
    for (int i = 0; i < students.length; i++)
    {
      if (students[i].getName().contains(name))
      {
        return i;
      }
    }
    return -1;
  }

  
  
  public int search(double gpa) 
  {
    for (int i = 0; i < students.length; i++)
    {
      if (students[i].getGpa() >= gpa)
        return i;
    }
    return -1;
  }

  
  
  public int sortStatus() 
  {
    int sort = 0;
    double prevGpa = 0;
    prevGpa = students[0].getGpa();
    for (Student s: students)
    {
      if (s.getGpa() >= prevGpa)
      {
        sort = 1;
        prevGpa = s.getGpa();
      }
      else
      {
        sort = 0;
        break;
      }
      if (sort == 0)
        break;
    }
    if (sort == 1)
      return sort;
    prevGpa = students[0].getGpa();
    for (Student s: students)
    {
      if (s.getGpa() <= prevGpa)
      {
        sort = -1;
        prevGpa = s.getGpa();
      }
      else
      {
        sort = 0;
        break;
      }
      if (sort == 0)
        break;
    }
    return sort;
  }

  
  public String toString()
  {
    String output = "[\n";
    for (Student s : students)
    {
      output += "{\n";
      output += "\tname: " + s.getName() + ",\n";
      output += "\tgpa: " + s.getGpa() + ",\n";
      output += "\tyear: " + s.getYear() + "\n";
      output += "},\n";
    }
    output += "]";
    return output;
  }
}
