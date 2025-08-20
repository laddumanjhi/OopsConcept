package Com.Oops;

class Student {
    private String name;  // private data member
    private int age;

    // Getter and Setter (Encapsulation)
    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }

    public int getAge() {
        return age;
    }
    public void setAge(int age) {
        if(age > 0) this.age = age;
    }
}
public class encapsulation {
    public static void main(String[] args) {
        Student s = new Student();
        s.setName("Codex");
        s.setAge(20);
        System.out.println(s.getName() + " " + s.getAge());
    }
}
