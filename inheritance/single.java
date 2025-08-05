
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

public class single {
    public static void main(String[] args) {
        cat c=new cat();
        c.eat();
        c.meow();
    }
}
