import java.util.*;
class Studentinfo
{
  int id;
  String name;
  int marks;
  Studentinfo(int id,String name, int marks)
  {
    this.id = id;
     this.name = name;
      this.marks= marks;	 
  }
   public String toString()
   {
     return id+ " " + name + marks;
   }
}   