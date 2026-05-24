package Session12.b1.entity;

public class Lecturer extends Staff  {
    //A.thuoc tinh
    private int teachingHours;
    //B.constructor
    public Lecturer(int id, String name, double baseSalary, int teachingHours) {
        super(id, name, baseSalary);
        this.teachingHours = teachingHours;
    }

    public Lecturer(int teachingHours) {
        this.teachingHours = teachingHours;
    }
    //C.getter setter

    public int getTeachingHours() {
        return teachingHours;
    }

    public void setTeachingHours(int teachingHours) {
        this.teachingHours = teachingHours;
    }

    //D.methods:
    @Override
    public double calculateTotalSalary() {
        return baseSalary+teachingHours*200000;
    }
}
