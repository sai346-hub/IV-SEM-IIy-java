import java.util.*;
class ListDemo
{
	public static void main(String args[])
	{
		ArrayList<Integer> li= new ArrayList<>();
		li.add(10);
		li.add(20);
		li.add(30);
		li.add(40);
		li.add(50);
		System.out.println(li);
		//Read
		System.out.println("After Read Operation: " +li.get(3));
		//update
		li.set(0,100);
		System.out.println("After Updation: " +li);
		//Remove
		li.remove(2);
		System.out.println("After Deletion: " +li);
		li.add(3,200);
		System.out.println(li);
		
		LinkedList<String> linkedList = new LinkedList<>();
        linkedList.add("Dog");
        linkedList.add("Cat");
        linkedList.add("Horse");

        System.out.println("\nLinkedList Elements:" + linkedList);


	}
}
