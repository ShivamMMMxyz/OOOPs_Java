
class parent {
    void showParent(){
        System.out.println("this  is from parent class");
    }
}

interface father{
void showFather();
}
interface mother{
void showmother();
}
class child extends parent implements father,mother{
    public void showFather(){
        System.out.println("this is from father interface");
    }
    public void showmother(){
        System.out.println("this is from mother interface");
    }
    void showchild(){
        System.out.println("this is from child class");
    }
}

public class Hybrid {
    
public static void main(String[] args) {
    child c= new child();
    c.showchild();
    c.showFather();
    c.showmother();
}

}
