
class Animal{
    void eat(){
        System.out.println("animal eats food");
    }
}
class cat extends Animal{
    void meow(){
        System.out.println("cat meows");
    }
}
class dog extends Animal{
    void barks(){
        System.out.println("kutta bhokta h");
    }
}

public class hierarchical {
    public static void main(String[] args) {
        cat c=new cat();
        c.eat();
        c.meow();

        dog d=new dog();
        d.eat();
        d.barks();
    }
}
