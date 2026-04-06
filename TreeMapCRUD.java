import java.util.*;
class TreeMapCRUD
{
   public static void main(
import java.util.*;
class TreeMapCRUD
{
	public static void main(String args[])
	{
	    TreeMap<Integer, String> hmap = new TreeMap<>();
		tmap.put(1, "Java");
		tmap.put(2, "C++");
		tmap.put(3, "Python");
		System.out.println(tmap);
		
		System.out.println("Read Data");
		for(Map.Entry<Integer,String> entry : tmap.entrySet())
		{
			System.out.println(entry.getKey()+ "-->" +entry.getValue());
		}
		tmap.put(2, "C");
		System.out.println("After Updation(Key=2): "+tmap.get(2));
		tmap.remove(2);
		System.out.println("After Deletion: "+tmap);
	}
}
}