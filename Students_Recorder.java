package dsd;
import java.util.ArrayList;
import java.util.Scanner;
import java.io.*;

public class Students_Recorder {
static ArrayList<String> students = new ArrayList<>();
	    static ArrayList<Integer> studentIDs = new ArrayList<>();
	    static Scanner scan = new Scanner(System.in);

	    // METHOD 1: ADD NEW STUDENT
	    static void addStudent() {

	        System.out.print("Enter Student ID: ");
	        int id = scan.nextInt();
	        scan.nextLine();

	        if (studentIDs.contains(id)) {
	            System.out.println("Student ID already exists!");
	            return;
	        }

	        System.out.print("Enter Student Name: ");
	        String name = scan.nextLine();

	        students.add(name);
	        studentIDs.add(id);

	        System.out.println("New student added!");

	    }

	    // METHOD 2: SAVE RECORDS
	    static void writeFile() {

	        try {

	            File path = new File("students.txt");

	            BufferedWriter writer =
	                new BufferedWriter(new FileWriter(path));

	            for (int i = 0; i < students.size(); i++) {

	                writer.write(studentIDs.get(i) + "," +
	                             students.get(i));

	                writer.newLine();

	            }

	            writer.close();

	            System.out.println("Records saved!");

	        } catch (IOException e) {

	            System.out.println("Error saving file!");

	        }

	    }

	    // METHOD 3: LOAD RECORDS
	    static void readFile() {

	        File path = new File("students.txt");

	        if (!path.exists()) {
	            System.out.println("No records found!");
	            return;
	        }

	        try {

	            BufferedReader reader =
	                new BufferedReader(new FileReader(path));

	            String line;

	            while ((line = reader.readLine()) != null) {

	                String[] data = line.split(",", 2);

	                if (data.length == 2) {
	                    System.out.println("Student ID: " + data[0]);
	                    System.out.println("Student Name: " + data[1]);
	                    System.out.println("--------------------");
	                }

	            }

	            reader.close();

	        } catch (IOException e) {

	            System.out.println("Error reading file!");

	        }

	    }

	    // METHOD 4: SEARCH STUDENT
	    static void searchStudent() {

	        System.out.print("Enter Student ID to search: ");
	        int searchID = scan.nextInt();

	        boolean found = false;

	        for (int i = 0; i < studentIDs.size(); i++) {

	            if (studentIDs.get(i) == searchID) {

	                System.out.println("Student Found!");
	                System.out.println("Student ID: " +
	                                   studentIDs.get(i));
	                System.out.println("Student Name: " +
	                                   students.get(i));

	                found = true;
	                break;

	            }

	        }

	        if (!found) {
	            System.out.println("Student not found!");
	        }

	    }
	    
	 // METHOD 5: SUMMARY
	    static void summary() {

	        System.out.println("\n------ STUDENT SUMMARY ------");

	        System.out.println("Total Students: " + students.size());

	        if (students.isEmpty()) {

	            System.out.println("No student records available!");

	        } else {

	            for (int i = 0; i < students.size(); i++) {

	                System.out.println("Student ID: " + studentIDs.get(i));
	                System.out.println("Student Name: " + students.get(i));
	                System.out.println("--------------------");

	            }

	        }

	    }

	    // MAIN METHOD
	    public static void main(String[] args) {

	        int choice;

	        do {

	            System.out.println("\n------ STUDENT MENU ------");
	            System.out.println("1: Add New Student");
	            System.out.println("2: Save Records");
	            System.out.println("3: View Records");
	            System.out.println("4: Search Student");
	            System.out.println("5: Summary");
	            System.out.println("0: Quit");

	            System.out.print("Enter choice: ");
	            choice = scan.nextInt();

	            switch (choice) {

	                case 1:
	                    scan.nextLine();
	                    addStudent();
	                    break;

	                case 2:
	                    writeFile();
	                    break;

	                case 3:
	                    readFile();
	                    break;

	                case 4:
	                    searchStudent();
	                    break;
	                case 5:
	                    summary();
	                    break;

	                case 0:
	                    System.out.println("Thank you!");
	                    break;

	                default:
	                    System.out.println("Invalid choice!");
	            }

	        } while (choice != 0);

	    }

	}

