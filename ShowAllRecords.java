
import java.util.ArrayList;

public class ShowAllRecords {

    public static void show(ArrayList<Employee> employees) {

        if (employees.isEmpty()) {
            System.out.println("No employee records available!");
            return;
        }

        System.out.printf(
                "%-3s %-20s %-5s %-22s %-22s %-20s%n",
                "ID",
                "Name",
                "Age",
                "Department",
                "Designation",
                "Reporting To"
        );

        System.out.println(
                "----------------------------------------------------------------------------------------------"
        );

        for (Employee e : employees) {

            System.out.printf(
                    "%-3d %-20s %-5d %-22s %-22s %-20s%n",
                    e.id,
                    e.name,
                    e.age,
                    e.department,
                    e.designation,
                    e.reportingTo
            );
        }
    }
}
