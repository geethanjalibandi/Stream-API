package Streamapi;
import java.io.*;
public class check_Exception {
 public static void main(String[] args) {
	 try {
		 FileReader file=new FileReader("student.txt");
		 System.out.println("file open by geetha");
		 file.close();
	 }
	 catch(IOException e) {
		 System.out.println(e.getMessage());
	 }
 }
}
