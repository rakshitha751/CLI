
public class Employee {

    int id;
    String name;
    int age;
    String department;
    String designation;
    String reportingTo;

    public Employee(int id, String name, int age,
                    String department,
                    String designation,
                    String reportingTo) {

        this.id = id;
        this.name = name;
        this.age = age;
        this.department = department;
        this.designation = designation;
        this.reportingTo = reportingTo;
    }
}
