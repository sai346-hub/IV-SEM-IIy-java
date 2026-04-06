import java.util.HashSet;

class HashSetDemo
{
    public static void main(String args[])
    {
        HashSet<String> hset = new HashSet<>();

        hset.add("Sparrow");
        hset.add("Peacock");
        hset.add("Pigeon");

        System.out.println(hset);

        System.out.println("Read:");
        for(String s : hset)
        {
            System.out.println(s);
        }

        hset.remove("Pigeon");

        System.out.println("Update: " + hset.add("Parrot"));

        hset.remove("Parrot");

        System.out.println("Remove: " + hset);
    }
}