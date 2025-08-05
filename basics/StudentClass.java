package basics;


public class StudentClass{
    public static class students{
        String name;
        int rno;
        double percent;
    }
    public static void main(String[] args){
       
    students s1 = new students(); //declaration
       s1.name="Shivam";
       s1.rno =33;// initizn
       s1.percent =43.4;
        System.out.println(s1.name);
    }
}