package Session11.b3;

public abstract class Employee {
    protected int id;
    protected String name;

    public Employee(int id, String name) {
        this.id = id;
        this.name = name;
    }

    public abstract double calculateSalary();
    public void showInfo(){
        System.out.println("Nhân viên: "+name);
        System.out.println("ID: "+id);
    }
}
