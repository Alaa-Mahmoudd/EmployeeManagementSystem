package JavaAssignment;

public class Intern extends Employee
{
    public Intern(int id, String name, double baseSalary) {
        super(id, name, baseSalary);
    }
    public double calculateSalary() {
        return 3000;
    }
    public void displayInfo() {
        super.displayInfo();

    }

}
