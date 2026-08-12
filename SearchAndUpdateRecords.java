
import java.util.ArrayList;
import java.util.Scanner;

public class SearchAndUpdateRecords {

    public static void searchAndUpdate(
            ArrayList<Employee> employees,
            Scanner sc) {

        System.out.print("Enter Employee ID to search: ");
        int id = sc.nextInt();
        sc.nextLine();

        Employee target = null;

        for (Employee e : employees) {

            if (e.id == id) {
                target = e;
                break;
            }
        }

        if (target == null) {

            System.out.println(
                    "Employee with ID " + id + " not found!"
            );

            return;
        }

        System.out.println(
                "\nEmployee Found: " +
                target.name +
                " (" +
                target.designation +
                ")"
        );

        System.out.println("\nSelect field to update:");
        System.out.println("1. Name");
        System.out.println("2. Age");
        System.out.println("3. Department");
        System.out.println("4. Designation");
        System.out.println("5. Reporting To");

        System.out.print("Enter choice: ");

        int choice = sc.nextInt();
        sc.nextLine();

        switch (choice) {

            case 1:
                System.out.print("Enter new Name: ");
                target.name = sc.nextLine();

                System.out.println(
                        "Name updated successfully!"
                );
                break;

            case 2:
                System.out.print("Enter new Age: ");
                target.age = sc.nextInt();
                sc.nextLine();

                System.out.println(
                        "Age updated successfully!"
                );
                break;

            case 3:
                System.out.print("Enter new Department: ");
                target.department = sc.nextLine();

                System.out.println(
                        "Department updated successfully!"
                );
                break;

            case 4:
                System.out.print("Enter new Designation: ");
                target.designation = sc.nextLine();

                System.out.println(
                        "Designation updated successfully!"
                );
                break;

            case 5:
                System.out.print("Enter new Reporting Manager: ");
                target.reportingTo = sc.nextLine();

                System.out.println(
                        "Reporting Manager updated successfully!"
                );
                break;

            default:
                System.out.println(
                        "Invalid update choice!"
                );
        }
    }
}
