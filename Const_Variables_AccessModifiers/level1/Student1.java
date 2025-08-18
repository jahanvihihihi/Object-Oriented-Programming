class Student {
    public int rollNumber;
    protected String name;
    private double CGPA;

    Student(int rollNumber, String name, double CGPA) {
        this.rollNumber = rollNumber;
        this.name = name;
        this.CGPA = CGPA;
    }

    public double getCGPA() { return CGPA; }
    public void setCGPA(double CGPA) { this.CGPA = CGPA; }

    public void display() {
        System.out.println(rollNumber + " | " + name + " | " + CGPA);
    }
}

class PostgraduateStudent extends Student {
    String specialization;
    PostgraduateStudent(int rollNumber, String name, double CGPA, String specialization) {
        super(rollNumber, name, CGPA);
        this.specialization = specialization;
    }

    public void displayPG() {
        System.out.println(rollNumber + " | " + name + " | " + specialization + " | " + getCGPA());
    }
}
public class Student1 {
    public static void main(String[] args) {
        Student s = new Student(101, "Aman", 8.5);
        s.display();
        s.setCGPA(9.0);
        s.display();

        PostgraduateStudent pg = new PostgraduateStudent(201, "Raj", 9.2, "AI");
        pg.displayPG();
    }
}
