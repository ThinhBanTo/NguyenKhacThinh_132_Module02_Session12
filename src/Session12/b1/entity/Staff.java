package Session12.b1.entity;

public abstract class Staff {
    //A.thuoc tinh
    protected int id;
    protected String name;
    protected double baseSalary;
    //B: constructor
    public Staff(int id, String name, double baseSalary) {
        this();
        this.id = id;
        this.name = name;
        this.baseSalary = baseSalary;
    }

    public Staff() {
    }
    //C: getter setter

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getBaseSalary() {
        return baseSalary;
    }

    public void setBaseSalary(double baseSalary) {
        this.baseSalary = baseSalary;
    }

    //D: method
    public double calculateTotalSalary() {
        return baseSalary;
    }
}
