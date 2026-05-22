package Session10.b5;

public class Animal {
    protected String name;
    protected int age;

    Animal(String name,int age){
        this.name=name;
        this.age=age;
    }

    public void showInfo(){
        System.out.println("Name: "+name+", Age: "+age);
    }
    public void makeSound(){
        System.out.println("Animal is making Sound");
    }
    public void eat(){
        System.out.println(name+" is eating");
    }
    public void eat(String food){
        System.out.println(name+" is eating "+food);
    }
}
