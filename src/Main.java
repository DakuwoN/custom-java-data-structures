import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        StudentBST database = new StudentBST();

        System.out.print("Enter Database Filename: ");
        String filename = input.nextLine().trim();

        try {
            Scanner fileScanner = new Scanner(new File(filename));
            while(fileScanner.hasNext()) {
                if(fileScanner.hasNextInt()) {
                    int id = fileScanner.nextInt();
                    String firstName = fileScanner.next();
                    String lastName = fileScanner.next();
                    double grade = fileScanner.nextDouble();

                    String fullName = firstName + " " + lastName;
                    database.insert(new Student(id, fullName, grade));
                } else {
                    fileScanner.nextLine();
                }
            }
        fileScanner.close();
        } catch (FileNotFoundException e) {
            System.out.println("*** Error: File Not Found. ***");
            return;
        }

        int choice = 0;
        while (choice != 6) {
            printMenu();
            choice = Integer.parseInt(input.nextLine().trim());
            switch (choice) {
                // New Student Registration
                case 1:
                    System.out.print("Enter Student ID: ");
                    int newID = Integer.parseInt(input.nextLine().trim());

                    System.out.print("Enter Student Name: ");
                    String newName = input.nextLine().trim();

                    System.out.print("Enter Student Grade: ");
                    double newGrade = Double.parseDouble(input.nextLine().trim());

                    database.insert(new Student(newID, newName, newGrade));
                    break;

                // Display Current Students
                case 2:
                    System.out.print("Enter Student ID: ");
                    int searchId = Integer.parseInt(input.nextLine().trim());

                    Student found = database.search(searchId);
                    if (found != null) {
                        System.out.println(found);
                    } else {
                        System.out.print("*** Error - Student ID Not Found! ***");
                    }
                    break;

                // Update Records
                case 3:
                    System.out.print("Enter Student ID ");
                    int updateId = Integer.parseInt(input.nextLine().trim());

                    Student toUpdate = database.search(updateId);
                    if (toUpdate != null) {
                        System.out.println(toUpdate);
                        System.out.print("Enter New Grade: ");
                        double updatedGrade = Double.parseDouble(input.nextLine().trim());
                        toUpdate.setGrade(updatedGrade);
                    } else {
                        System.out.print("*** Error - Student ID Not Found! ***");
                    }
                    break;

                // Highest grade 
                case 4:
                    Student highest = database.getHighestGrade();
                    if (highest != null) {
                        System.out.println(highest);
                    }
                    break;

                // Lowest grade 
                case 5:
                    Student lowest = database.getLowestGrade();
                    if (lowest != null) {
                        System.out.println(lowest);
                    }
                    break;

                case 6:
                    System.out.println("Exiting...");
                    break;
            }
        }
        input.close();
    }



        private static void printMenu(){
            System.out.println("Select an action: ");
            System.out.println("1. Register New Student");
            System.out.println("2. Display Existing Student Record");
            System.out.println("3. Update Existing Student Record");
            System.out.println("4. Display Student with Highest Grade");
            System.out.println("5. Display Student with Lowest Grade");
            System.out.println("6. Exit");
            System.out.print("Enter Choice: ");
            
        }
}

















    

