
import java.util.ArrayList;
import java.util.Scanner;

public class RemoveEmployee {

    public static void remove(
            ArrayList<Employee> employees,
            Scanner sc) {

        System.out.print("Enter Employee ID to remove: ");

        int id = sc.nextInt();

        boolean removed = employees.removeIf(
                e -> e.id == id
        );

        if (removed) {

            System.out.println(
                    "Employee with ID " +
                    id +
                    " has been successfully removed."
            );

        } else {

            System.out.println(
                    "Employee with ID " +
                    id +
                    " not found!"
            );
        }
    }
}
