package Session10.b5;

public class Mammal extends Animal {
    protected boolean hasFur;

    Mammal(String name,int age,boolean hasFur){
        super(name,age);
        this.hasFur=true;
    }
    @Override
    public void showInfo(){
        super.showInfo();
        System.out.println("Has fur: "+hasFur);
    }
}
