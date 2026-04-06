import java.util.TreeSet;

class TreeSetDemo
{
    public static void main(String args[])
    {
        TreeSet<String> tset = new TreeSet<>();

        tset.add("Sai");
        tset.add("Vinni");
        tset.add("Rajesh");

        System.out.println(tset);

        System.out.println("Read:");
        for(String s : tset)
        {
            System.out.println(s);
        }

        tset.remove("Rajesh");

        System.out.println("Update: " + tset.add("Harika"));

        tset.remove("Harika");

        System.out.println("Remove: " + tset);
    }
}