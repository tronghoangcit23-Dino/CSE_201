package CSE201_Theory;

public class Student {
    
    String name;
    int age;

    public Student() {
        this.name = "";
        this.age = 0;
    }
 
    public static void main(String[] args) {
        System.out.println();

        Student ST1 = new Student();
        ST1.name = "Dino";
        ST1.age = 20;

        System.out.println("Name: " + ST1.name);
        System.out.println("Age: " + ST1.age);
    }
}
