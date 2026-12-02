package dsds;
import java.util.*;
public class MethOvLoadDifPara {
	static void show (int v) {
		System.out.println("Integer: " + v );
	}
	static void show (double v) {
		System.out.println("Double: " + v);
	}
	static void show(String v) {
		System.out.println("Text: " + v);
		
	}
	public static void main (String [] args) {
		show(10);
		show(3.14);
		show("Java");
	}
}
