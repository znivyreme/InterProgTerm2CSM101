package dsds;
import java.util.*;
public class MethodOverloadingPARAORDER {
static void display (String n, int a) {
	System.out.println(n + "is " + a );
	}
static void display ( int n, String a) {
	System.out.println(a  + " years old: " + n);
}
public static void main (String [] args){
	display ("Ana ", 20);
	display (20, "Ana");
}
}
