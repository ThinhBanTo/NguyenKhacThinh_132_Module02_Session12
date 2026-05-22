package Session10.b5;

public class Elephant extends Mammal {
    Elephant(String name, int age,boolean hasFur) {
        super(name, age, hasFur);
    }
    @Override
    public void makeSound() {
        System.out.println(name+ " says: Pawooooo!");
    }
    public void sprayWater(){
        System.out.println(name+ " is spraying water");
    }
}
