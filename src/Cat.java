public class Cat extends Animal {

    public Cat(String name, int age) {
        super(name, age);
    }

    public void catnap() {
        System.out.println(name + " goes for a catnap");
    }

    public void eat(){
        System.out.println(name + " eats cheeseburger");
    }
}
