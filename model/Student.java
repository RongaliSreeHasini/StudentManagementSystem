package model;

public class Student extends Person implements Printable {

    private String gender;
    private int year;

    private double maths;
    private double java;
    private double dbms;
    private double operatingSystems;
    private double computerNetworks;

    public Student(
            String name,
            int age,
            String gender,
            int year,
            double maths,
            double java,
            double dbms,
            double operatingSystems,
            double computerNetworks) {

        super(name, age);

        this.gender = gender;
        this.year = year;

        this.maths = maths;
        this.java = java;
        this.dbms = dbms;
        this.operatingSystems = operatingSystems;
        this.computerNetworks = computerNetworks;
    }

    public String getGender() {
        return gender;
    }

    public int getYear() {
        return year;
    }

    public double getMaths() {
        return maths;
    }

    public double getJava() {
        return java;
    }

    public double getDbms() {
        return dbms;
    }

    public double getOperatingSystems() {
        return operatingSystems;
    }

    public double getComputerNetworks() {
        return computerNetworks;
    }

    public double getTotal() {

        return maths
                + java
                + dbms
                + operatingSystems
                + computerNetworks;
    }

    public double getPercentage() {

        return getTotal() / 5;
    }

    public String getGrade() {

        double percentage = getPercentage();

        if (percentage >= 90) {
            return "A+";
        }
        else if (percentage >= 80) {
            return "A";
        }
        else if (percentage >= 70) {
            return "B";
        }
        else if (percentage >= 60) {
            return "C";
        }
        else {
            return "D";
        }
    }

    @Override
    public void display() {

        System.out.println("-----------------------------------");

        System.out.println("Name                : " + getName());
        System.out.println("Age                 : " + getAge());
        System.out.println("Gender              : " + gender);
        System.out.println("Year                : " + year);

        System.out.println("-----------------------------------");

        System.out.println("Maths               : " + maths);
        System.out.println("Java                : " + java);
        System.out.println("DBMS                : " + dbms);
        System.out.println("Operating Systems   : " + operatingSystems);
        System.out.println("Computer Networks   : " + computerNetworks);

        System.out.println("-----------------------------------");

        System.out.println("Total Marks         : " + getTotal());
        System.out.println("Percentage          : " + getPercentage());
        System.out.println("Grade               : " + getGrade());

        System.out.println("-----------------------------------");
    }

    @Override
    public void printDetails() {

        System.out.println("Student details printed.");
        display();
    }
}