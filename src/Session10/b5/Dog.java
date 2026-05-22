package Session10.b5;

public class Dog extends Mammal {

    Dog(String name, int age, boolean hasFur) {
        super(name, age, hasFur);
    }
    public void makeSound() {
        System.out.println(name+ " says: Woof Woof!");
    }
    public void fetchBall(){
        System.out.println(name+ " is fetching ball");
    }
}
