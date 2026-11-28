import model.Person;
import model.Student;
import model.Teacher;
import service.StudentService;
import util.InputUtil;

public class Main {

    public static void main(String[] args) {

        StudentService service = new StudentService();

        // Load previously saved students
        service.loadStudents();

        int choice;

        do {

            System.out.println();
            System.out.println("=================================");
            System.out.println("      STUDENT MANAGEMENT SYSTEM");
            System.out.println("=================================");
            System.out.println("1. Add Student");
            System.out.println("2. Display Students");
            System.out.println("3. Search Student");
            System.out.println("4. Update Student");
            System.out.println("5. Delete Student");
            System.out.println("6. Save Students");
            System.out.println("7. Exit");
            System.out.println("8. OOP Demo");
            System.out.println("9. Sort Students");
            System.out.println("10. Student Statistics");
            System.out.println("11. Dashboard");
            System.out.println("12. Search by Year");
            System.out.println("13. Search by Gender");
            System.out.println("14. Top Students");
            System.out.println("15. Generate Report Card");
            System.out.println("=================================");

            choice = InputUtil.readInt("Enter your choice: ");

            switch (choice) {

                case 1:

                    System.out.println();
                    System.out.println("--- Add Student ---");

                    String name =
                            InputUtil.readString("Enter student name: ");

                    int age =
                            InputUtil.readAge("Enter student age: ");

                    String gender =
                            InputUtil.readGender("Enter gender: ");

                    int year =
                            InputUtil.readYear("Enter year: ");

                    System.out.println();
                    System.out.println("--- Enter Marks ---");

                    double maths =
                            InputUtil.readMarks("Enter Maths marks: ");

                    double javaMarks =
                            InputUtil.readMarks("Enter Java marks: ");

                    double dbms =
                            InputUtil.readMarks("Enter DBMS marks: ");

                    double operatingSystems =
                            InputUtil.readMarks(
                                    "Enter Operating Systems marks: ");

                    double computerNetworks =
                            InputUtil.readMarks(
                                    "Enter Computer Networks marks: ");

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

                    service.addStudent(student);

                    break;


                case 2:

                    service.displayStudents();

                    break;


                case 3:

                    String searchName =
                            InputUtil.readString(
                                    "Enter student name to search: ");

                    service.searchStudent(searchName);

                    break;


                case 4:

                    System.out.println();
                    System.out.println("--- Update Student ---");

                    String updateName =
                            InputUtil.readString(
                                    "Enter student name to update: ");

                    String newName =
                            InputUtil.readString(
                                    "Enter new name: ");

                    int newAge =
                            InputUtil.readAge(
                                    "Enter new age: ");

                    String newGender =
                            InputUtil.readGender(
                                    "Enter new gender: ");

                    int newYear =
                            InputUtil.readYear(
                                    "Enter new year: ");

                    System.out.println();
                    System.out.println("--- Enter New Marks ---");

                    double newMaths =
                            InputUtil.readMarks(
                                    "Enter new Maths marks: ");

                    double newJavaMarks =
                            InputUtil.readMarks(
                                    "Enter new Java marks: ");

                    double newDbms =
                            InputUtil.readMarks(
                                    "Enter new DBMS marks: ");

                    double newOperatingSystems =
                            InputUtil.readMarks(
                                    "Enter new Operating Systems marks: ");

                    double newComputerNetworks =
                            InputUtil.readMarks(
                                    "Enter new Computer Networks marks: ");

                    service.updateStudent(
                            updateName,
                            newName,
                            newAge,
                            newGender,
                            newYear,
                            newMaths,
                            newJavaMarks,
                            newDbms,
                            newOperatingSystems,
                            newComputerNetworks
                    );

                    break;


                case 5:

                    String deleteName =
                            InputUtil.readString(
                                    "Enter student name to delete: ");

                    service.deleteStudent(deleteName);

                    break;


                case 6:

                    service.saveStudents();

                    break;


                case 7:

                    service.saveStudents();

                    System.out.println();
                    System.out.println(
                            "Thank you for using Student Management System!"
                    );

                    break;

                case 8:

                        System.out.println();
                        System.out.println("===== OOP DEMONSTRATION =====");

                        Person person;

                        person = new Student(
                                "Demo Student",
                                20,
                                "Male",
                                2,
                                80,
                                85,
                                75,
                                90,
                                80
                        );

                        System.out.println();
                        System.out.println("Student Object:");
                        person.display();


                        person = new Teacher(
                                "Demo Teacher",
                                35,
                                "Java"
                        );

                        System.out.println();
                        System.out.println("Teacher Object:");
                        person.display();

                        break;

                case 9:

                        System.out.println();
                        System.out.println("===== SORT STUDENTS =====");

                        service.sortStudentsByName();

                        break;

                case 10:

                        System.out.println();
                        System.out.println("===== STUDENT STATISTICS =====");

                        service.showStatistics();

                        break;

                case 11:

                        service.showDashboard();

                        break;

                case 12:

                        int searchYear =
                                InputUtil.readYear("Enter year to search: ");

                        service.searchByYear(searchYear);

                        break;

                case 13:

                        String searchGender =
                                InputUtil.readGender("Enter gender to search: ");

                        service.searchByGender(searchGender);

                        break;

                case 14:

                        service.showTopStudents();

                        break;

                case 15:

                        String reportName =
                                InputUtil.readString("Enter student name: ");

                        service.generateReportCard(reportName);

                        break;


                default:

                    System.out.println(
                            "Invalid choice. Please try again."
                    );
            }

        } while (choice != 7);
    }
}