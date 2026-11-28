package service;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Comparator;

import model.Student;

public class StudentService {
    
    
    private ArrayList<Student> students =
            new ArrayList<>();

    private static final String FILE_PATH =
        "C:\\Users\\hasini\\OneDrive\\Desktop\\StudentManagementSystem\\students.txt";

    // ADD STUDENT
    public void addStudent(Student student) {

        for (Student existingStudent : students) {

            if (existingStudent.getName()
                    .equalsIgnoreCase(student.getName())) {

                System.out.println(
                        "A student with this name already exists."
                );

                return;
            }
        }

        students.add(student);

        System.out.println(
                "Student added successfully!"
        );
    }


    // DISPLAY STUDENTS
    public void displayStudents() {

        if (students.isEmpty()) {

            System.out.println(
                    "No students available."
            );

            return;
        }

        System.out.println(
                "\n===== STUDENT LIST ====="
        );

        for (Student student : students) {

            student.display();
        }
    }


    // SEARCH STUDENT
    public void searchStudent(String name) {

        boolean found = false;

        for (Student student : students) {

            if (student.getName()
                    .equalsIgnoreCase(name)) {

                student.display();

                found = true;

                break;
            }
        }

        if (!found) {

            System.out.println(
                    "Student not found."
            );
        }
    }


    // UPDATE STUDENT
    public void updateStudent(
            String name,
            String newName,
            int newAge,
            String newGender,
            int newYear,
            double newMaths,
            double newJava,
            double newDbms,
            double newOperatingSystems,
            double newComputerNetworks) {

        for (int i = 0; i < students.size(); i++) {

            Student oldStudent = students.get(i);

            if (oldStudent.getName()
                    .equalsIgnoreCase(name)) {

                Student updatedStudent =
                        new Student(
                                newName,
                                newAge,
                                newGender,
                                newYear,
                                newMaths,
                                newJava,
                                newDbms,
                                newOperatingSystems,
                                newComputerNetworks
                        );

                students.set(i, updatedStudent);

                System.out.println(
                        "Student updated successfully!"
                );

                return;
            }
        }

        System.out.println(
                "Student not found."
        );
    }


    // DELETE STUDENT
    public void deleteStudent(String name) {

        for (int i = 0; i < students.size(); i++) {

            if (students.get(i).getName()
                    .equalsIgnoreCase(name)) {

                students.remove(i);

                System.out.println(
                        "Student deleted successfully!"
                );

                return;
            }
        }

        System.out.println(
                "Student not found."
        );
    }

    public void sortStudentsByName() {

        if (students.isEmpty()) {
                System.out.println("No students available to sort.");
                return;
        }

        students.sort(
                Comparator.comparing(Student::getName, String.CASE_INSENSITIVE_ORDER)
        );

        System.out.println("Students sorted by name successfully!");
    }

    public void showStatistics() {

        if (students.isEmpty()) {
                System.out.println("No students available.");
                return;
        }

        double totalPercentage = 0;
        double highestPercentage = students.get(0).getPercentage();
        double lowestPercentage = students.get(0).getPercentage();

        String highestStudent = students.get(0).getName();
        String lowestStudent = students.get(0).getName();

        for (Student student : students) {

                double percentage = student.getPercentage();

                totalPercentage = totalPercentage + percentage;

                if (percentage > highestPercentage) {
                highestPercentage = percentage;
                highestStudent = student.getName();
                }

                if (percentage < lowestPercentage) {
                lowestPercentage = percentage;
                lowestStudent = student.getName();
                }
        }

        double averagePercentage = totalPercentage / students.size();

        System.out.println();
        System.out.println("=================================");
        System.out.println("       STUDENT STATISTICS");
        System.out.println("=================================");
        System.out.println("Total Students       : " + students.size());
        System.out.println("Average Percentage   : " + averagePercentage);
        System.out.println("Highest Percentage   : " + highestPercentage);
        System.out.println("Highest Student      : " + highestStudent);
        System.out.println("Lowest Percentage    : " + lowestPercentage);
        System.out.println("Lowest Student       : " + lowestStudent);
        System.out.println("=================================");
    }

    public void showDashboard() {

        System.out.println();
        System.out.println("================================================");
        System.out.println("          STUDENT MANAGEMENT DASHBOARD");
        System.out.println("================================================");

        if (students.isEmpty()) {
                System.out.println("No student records available.");
                System.out.println("================================================");
                return;
        }

        int male = 0;
        int female = 0;
        int other = 0;

        double totalPercentage = 0;

        for (Student student : students) {

                totalPercentage += student.getPercentage();

                if (student.getGender().equalsIgnoreCase("Male")) {
                male++;
                } else if (student.getGender().equalsIgnoreCase("Female")) {
                female++;
                } else {
                other++;
                }
        }

        double average = totalPercentage / students.size();

        System.out.println("Total Students       : " + students.size());
        System.out.println("Male Students        : " + male);
        System.out.println("Female Students      : " + female);
        System.out.println("Other Students       : " + other);
        System.out.println("Average Percentage   : " + average);

        System.out.println("================================================");
    }

    public void searchByYear(int year) {

        boolean found = false;

        System.out.println();
        System.out.println("===== STUDENTS OF YEAR " + year + " =====");

        for (Student student : students) {

                if (student.getYear() == year) {
                student.display();
                found = true;
                }
        }

        if (!found) {
                System.out.println("No students found for this year.");
        }
    }

    public void searchByGender(String gender) {

        boolean found = false;

        System.out.println();
        System.out.println("===== " + gender.toUpperCase() + " STUDENTS =====");

        for (Student student : students) {

                if (student.getGender().equalsIgnoreCase(gender)) {
                student.display();
                found = true;
                }
        }

        if (!found) {
                System.out.println("No students found.");
        }
    }

    public void showTopStudents() {

        if (students.isEmpty()) {
                System.out.println("No students available.");
                return;
        }

        ArrayList<Student> topStudents = new ArrayList<>(students);

        topStudents.sort(
                Comparator.comparingDouble(Student::getPercentage).reversed()
        );

        System.out.println();
        System.out.println("================================================");
        System.out.println("                 TOP STUDENTS");
        System.out.println("================================================");

        int limit = Math.min(3, topStudents.size());

        for (int i = 0; i < limit; i++) {

                Student student = topStudents.get(i);

                System.out.println(
                (i + 1) + ". " +
                student.getName() +
                " - " +
                student.getPercentage() +
                "% - Grade " +
                student.getGrade()
                );
        }

        System.out.println("================================================");
        }

        public void generateReportCard(String name) {

                boolean found = false;

                for (Student student : students) {

                        if (student.getName().equalsIgnoreCase(name)) {

                        System.out.println();
                        System.out.println("================================================");
                        System.out.println("                 STUDENT REPORT");
                        System.out.println("================================================");

                        System.out.println("Name              : " + student.getName());
                        System.out.println("Age               : " + student.getAge());
                        System.out.println("Gender            : " + student.getGender());
                        System.out.println("Year              : " + student.getYear());

                        System.out.println("------------------------------------------------");

                        System.out.println("Maths             : " + student.getMaths());
                        System.out.println("Java              : " + student.getJava());
                        System.out.println("DBMS              : " + student.getDbms());
                        System.out.println("Operating Systems : "
                                + student.getOperatingSystems());
                        System.out.println("Computer Networks : "
                                + student.getComputerNetworks());

                        System.out.println("------------------------------------------------");

                        System.out.println("Total Marks       : " + student.getTotal());
                        System.out.println("Percentage        : "
                                + student.getPercentage() + "%");
                        System.out.println("Grade             : " + student.getGrade());

                        System.out.println("================================================");

                        double percentage = student.getPercentage();

                        if (percentage >= 90) {
                                System.out.println("Performance       : EXCELLENT");
                        } else if (percentage >= 80) {
                                System.out.println("Performance       : VERY GOOD");
                        } else if (percentage >= 70) {
                                System.out.println("Performance       : GOOD");
                        } else if (percentage >= 60) {
                                System.out.println("Performance       : AVERAGE");
                        } else {
                                System.out.println("Performance       : NEEDS IMPROVEMENT");
                        }

                        System.out.println("================================================");

                        found = true;
                        break;
                        }
                }

                if (!found) {
                        System.out.println("Student not found.");
                }
       }
    
    // SAVE STUDENTS
    public void saveStudents() {

                try (FileWriter writer = new FileWriter(FILE_PATH)) {

                        for (Student student : students) {

                        writer.write(
                                student.getName() + "," +
                                student.getAge() + "," +
                                student.getGender() + "," +
                                student.getYear() + "," +
                                student.getMaths() + "," +
                                student.getJava() + "," +
                                student.getDbms() + "," +
                                student.getOperatingSystems() + "," +
                                student.getComputerNetworks() +
                                System.lineSeparator()
                        );
                        }

                        System.out.println("Student data saved successfully!");
                        System.out.println("Saved to: " + FILE_PATH);

                } catch (IOException e) {

                        System.out.println("Error while saving student data.");
                        System.out.println(e.getMessage());
                }
     }


    // LOAD STUDENTS
   public void loadStudents() {

        java.io.File file = new java.io.File(FILE_PATH);

        if (!file.exists()) {
                System.out.println("No saved student data found.");
                return;
        }

        try (BufferedReader reader =
                        new BufferedReader(new FileReader(file))) {

                String line;

                while ((line = reader.readLine()) != null) {

                if (line.trim().isEmpty()) {
                        continue;
                }

                String[] data = line.split(",");

                if (data.length != 9) {
                        System.out.println("Invalid student record skipped.");
                        continue;
                }

                try {

                        String name = data[0];
                        int age = Integer.parseInt(data[1]);
                        String gender = data[2];
                        int year = Integer.parseInt(data[3]);

                        double maths = Double.parseDouble(data[4]);
                        double javaMarks = Double.parseDouble(data[5]);
                        double dbms = Double.parseDouble(data[6]);
                        double operatingSystems =
                                Double.parseDouble(data[7]);
                        double computerNetworks =
                                Double.parseDouble(data[8]);

                        Student student = new Student(
                                name,
                                age,
                                gender,
                                year,
                                maths,
                                javaMarks,
                                dbms,
                                operatingSystems,
                                computerNetworks
                        );

                        students.add(student);

                } catch (NumberFormatException e) {

                        System.out.println(
                                "Invalid data skipped: " + line
                        );
                }
                }

                System.out.println(
                        students.size() + " student(s) loaded successfully."
                );

        } catch (IOException e) {

                System.out.println("Error while loading student data.");
                System.out.println(e.getMessage());
        }
   }
   // GUI SUPPORT METHODS

        public ArrayList<Student> getStudents() {
        return new ArrayList<>(students);
        }

        public Student findStudent(String name) {
        for (Student student : students) {
                if (student.getName().equalsIgnoreCase(name)) {
                return student;
                }
        }
        return null;
        }

        public boolean removeStudent(String name) {
        for (int i = 0; i < students.size(); i++) {
                if (students.get(i).getName().equalsIgnoreCase(name)) {
                students.remove(i);
                saveStudents();
                return true;
                }
        }
        return false;
        }

        public boolean updateStudentFromGUI(
                String name,
                String newName,
                int age,
                String gender,
                int year,
                double maths,
                double javaMarks,
                double dbms,
                double operatingSystems,
                double computerNetworks) {

        for (int i = 0; i < students.size(); i++) {
                if (students.get(i).getName().equalsIgnoreCase(name)) {
                students.set(i, new Student(
                        newName, age, gender, year,
                        maths, javaMarks, dbms,
                        operatingSystems, computerNetworks
                ));
                saveStudents();
                return true;
                }
        }
        return false;
        }

        public boolean addStudentFromGUI(Student student) {
        for (Student existing : students) {
                if (existing.getName().equalsIgnoreCase(student.getName())) {
                return false;
                }
        }

        students.add(student);
        saveStudents();
        return true;
        }
}