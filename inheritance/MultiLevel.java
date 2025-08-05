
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
class kitten extends cat{
    void weep(){
        System.out.println("kitten weeps");
    }
}


public class MultiLevel {
    public static void main(String[] args) {
        kitten k=new kitten();
        k.eat();
        k.meow();
        k.weep();
        
    }
}
