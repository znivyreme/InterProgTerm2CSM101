package dsd;
import java.util.*;
import java.io.*;
public class Blahblah {
	static ArrayList<String> fruits = new ArrayList<>();
    static Scanner scan = new Scanner(System.in);

    // METHOD 1: WRITE FILE
    static void writeFile(String newFruit) {

        try {
            File path = new File("fruits.txt");

            if (!path.exists()) {
                path.createNewFile();
            }

            FileWriter filewriter =
                new FileWriter(path.getAbsoluteFile(), true);

            BufferedWriter bufferedwriter =
                new BufferedWriter(filewriter);

            bufferedwriter.write(newFruit);
            bufferedwriter.newLine();

            bufferedwriter.close();

            System.out.println("Saved!");

        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    // METHOD 2: READ FILE
    static void readFile() {

        File path = new File("fruits.txt");

        if (!path.exists()) {
            System.out.println("No records found!");
            return;
        }

        try {
            BufferedReader reader =
                new BufferedReader(new FileReader(path));

            String line;

            while ((line = reader.readLine()) != null) {
                System.out.println(line);
            }

            reader.close();

        } catch (IOException e) {
            System.out.println("Error reading file: " + e.getMessage());
        }
    }

    // MAIN METHOD
    public static void main(String[] args) {

        while (true) {

            System.out.println("\n------OPTIONS------");
            System.out.println("1: Add new items");
            System.out.println("2: Save Items");
            System.out.println("3: View items");
            System.out.println("0: Quit");

            System.out.print("Enter choice: ");
            int choice = scan.nextInt();

            switch (choice) {

                case 1: {
                    System.out.print("Enter new fruit: ");
                    String newfruit = scan.next();

                    fruits.add(newfruit);

                    System.out.println("New fruit added!");
                    break;
                }

                case 2: {

                    if (fruits.isEmpty()) {
                        System.out.println("No new fruits to save!");
                    } else {

                        for (String newFruit : fruits) {
                            writeFile(newFruit);
                        }

                        fruits.clear();

                        System.out.println("All items saved!");
                    }

                    break;
                }

                case 3: {
                    System.out.println("\n--- FRUIT RECORDS ---");
                    readFile();
                    break;
                }

                case 0: {
                    System.out.println("Thank you!");
                    System.exit(0);
                    break;
                }

                default: {
                    System.out.println("Invalid choice!");
                }
            }
        }
    }
}
