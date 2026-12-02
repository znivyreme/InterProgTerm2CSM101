package dsds;
import java.util.*;
public class W5A1Laput {
static void printMessage(String greetings) {
	System.out.println(greetings);
	}
static void printMessage(String name, String greetings) {
	System.out.println(name + greetings);
	}
static void printMessage(String name, int age) {
	System.out.println(name + age);
	}
static void display(String name, String age) {
System.out.print(name + age);
	}
public static void main (String [] args) {
	printMessage("Happy Birthday, Vinz Laput");
	printMessage ("Jayvee, ", "Happy Birthday");
	printMessage("Vinz ", 19);
	printMessage("Vinz ", "777");
	}
}
