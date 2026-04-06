import java.io.*;
class BufferDemo
{
    public static void main(String args[])throws IOException
	{
	  BufferedWriter bw= new BufferedWriter(new FileWriter("sample.txt"));
	  bw.write("Hello Raghava");
	  bw.newLine();
	  bw.write("Buffered Writer Class");
	  bw.close();
	  System.out.println("Text is written in the sample.txt");
	  BufferedReader br= new BufferReader(new FileReader("sample.txt"));
	  String line;
	  System.out.println("Read the data from txt file");
	  while((line=br.readline())!=null)
	  {
		  
	  }
	}
	
}