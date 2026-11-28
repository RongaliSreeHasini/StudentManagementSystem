package model;

public class Teacher extends Person implements Printable {

    private String subject;

    public Teacher(
            String name,
            int age,
            String subject) {

        super(name, age);

        this.subject = subject;
    }

    public String getSubject() {
        return subject;
    }

    @Override
    public void display() {

        System.out.println("-----------------------------------");
        System.out.println("Teacher Information");
        System.out.println("Name    : " + getName());
        System.out.println("Age     : " + getAge());
        System.out.println("Subject : " + subject);
        System.out.println("-----------------------------------");
    }

    @Override
    public void printDetails() {

        System.out.println("Teacher details printed.");
        display();
    }
}