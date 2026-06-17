//extension allowed , modification note allowed known as open-closed principle
class Main {
    public static void main(String[] args) {
        Animal a1 = new Dog();
        Animal a2 = new Cat();
        a1.sound();
        a2.sound();
    }
}
//define what to do but not how to do
interface Animal {
    void sound();   
}

class Dog implements Animal {
    public void sound() {
        System.out.println("bow bow");
    }
}
class Cat implements Animal {
    public void sound() {
        System.out.println("meow");
    }
}

