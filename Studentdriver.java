import java.util.*;
class Studentdriver
{
    public static void main(String[] args)
	{
	  Arraylist<Studentinfo> li = new Arraylist<>();
	  li.add(new Studentinfo(1, " Raghava", 98));
	  li.add(new Studentinfo(2, " Hasan", 94));
	  li.add(new Studentinfo(3, "Sai", 93));
      Collections.sort(li,new NameComparator());
	  System.out.println(li);
	}
	
}