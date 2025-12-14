package JavaAssignment;

public class Manager extends Employee {

    private double bonus;

    public Manager(int id, String name, double baseSalary, double bonus) {
        super(id, name, baseSalary);
        this.bonus = bonus;
    }

    public void setBonus(double bonus) {
        this.bonus = bonus;
    }

    public double getBonus() {
        return this.bonus;
    }
    public double calculateSalary() {
        return getBaseSalary() + bonus;
    }
    public void displayInfo() {
        super.displayInfo();
        System.out.println("Bonus : " + bonus);
    }
}
