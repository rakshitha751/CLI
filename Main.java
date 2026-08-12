
import java.util.ArrayList;
import java.util.Scanner;

public class Main {

    // Input employee records
    public static void inputEmployees(
            ArrayList<Employee> employees,
            Scanner sc) {

        System.out.print("Enter number of employees: ");
        int n = sc.nextInt();
        sc.nextLine();

        for (int i = 1; i <= n; i++) {

            System.out.println(
                    "\n===== Enter Employee " +
                    i +
                    " Details ====="
            );

            System.out.print("Enter ID: ");
            int id = sc.nextInt();
            sc.nextLine();

            System.out.print("Enter Name: ");
            String name = sc.nextLine();

            System.out.print("Enter Age: ");
            int age = sc.nextInt();
            sc.nextLine();

            System.out.print("Enter Department: ");
            String department = sc.nextLine();

            System.out.print("Enter Designation: ");
            String designation = sc.nextLine();

            System.out.print("Enter Reporting To: ");
            String reportingTo = sc.nextLine();

            Employee employee = new Employee(
                    id,
                    name,
                    age,
                    department,
                    designation,
                    reportingTo
            );

            employees.add(employee);
        }
    }


    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        ArrayList<Employee> employees =
                new ArrayList<>();


        // Input all employee records
        inputEmployees(employees, sc);


        int choice;

        do {

            System.out.println(
                    "\n===== Employee Management System ====="
            );

            System.out.println("1. Show All Records");
            System.out.println("2. Search and Update Records");
            System.out.println("3. Remove Employee");
            System.out.println("4. Exit");

            System.out.print("Enter your choice: ");

            choice = sc.nextInt();


            switch (choice) {

                case 1:

                    ShowAllRecords.show(employees);

                    break;


                case 2:

                    SearchAndUpdateRecords.searchAndUpdate(
                            employees,
                            sc
                    );

                    break;


                case 3:

                    RemoveEmployee.remove(
                            employees,
                            sc
                    );

                    break;


                case 4:

                    System.out.println("Exiting...");

                    break;


                default:

                    System.out.println(
                            "Invalid Choice!"
                    );
            }

        } while (choice != 4);


        sc.close();
    }
}
