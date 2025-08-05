
interface pet{
    void friendly();
}

interface hunter{
    void hunt();
}

class tiger implements pet,hunter{
    public void friendly(){
        System.out.println("tiger can be a pet in rare case");
    }
    public void hunt(){
        System.out.println("tiger hunts in jungle");
    }
}

public class multiple {
    public static void main(String[] args) {
        tiger t=new tiger();
        t.friendly();
        t.hunt();
    }
}
