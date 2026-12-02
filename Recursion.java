package dsds;
import java.util.*;
public class Recursion {
	
 static void countdown(int n) {

	 if (n == 0) {
		 System.out.print("Go!");
	 	}else {
	 	System.out.println(n);
	 		countdown(n - 1);
	 		}
 }
 public static void main (String [] args) {
			countdown(3);	
	 	}
 }
