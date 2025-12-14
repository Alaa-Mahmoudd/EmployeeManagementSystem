package JavaAssignment;

public class SalesPerson extends Employee
{
    private double commission;
    public SalesPerson(int id, String name, double baseSalary,double commission) {
        super(id, name, baseSalary);
        this.commission=commission;
    }
    public void setCommission(double commission){
        this.commission=commission;
    }
    public double getCommission(){
        return this.commission;
    }
    public double calculateSalary() {
        return getBaseSalary() + commission;
    }
    public void displayInfo() {
        super.displayInfo();
        System.out.println("Commission: " + commission);
    }
}
