package Session12.b1.entity;

public class AdminStaff extends Staff {
    //A.
    private double bonus;
    //B.
    public AdminStaff(int id, String name, double baseSalary, double bonus) {
        super(id, name, baseSalary);
        this.bonus = bonus;
    }

    public AdminStaff(double bonus) {
        this.bonus = bonus;
    }
    //C.
    public double getBonus() {
        return bonus;
    }

    public void setBonus(double bonus) {
        this.bonus = bonus;
    }
    //D.
    @Override
    public double calculateTotalSalary() {
        return baseSalary+bonus;
    }
}
