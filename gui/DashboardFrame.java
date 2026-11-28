package gui;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Component;
import java.awt.Cursor;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.GridLayout;
import java.util.ArrayList;
import javax.swing.BorderFactory;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.SwingConstants;
import javax.swing.SwingUtilities;
import javax.swing.table.DefaultTableModel;
import model.Student;
import service.StudentService;

public class DashboardFrame extends JFrame {

    private final StudentService service = new StudentService();

    private final Color background = new Color(245, 247, 252);
    private final Color sidebarColor = new Color(28, 39, 65);
    private final Color blue = new Color(65, 105, 225);

    private JLabel totalLabel;
    private JLabel averageLabel;
    private JLabel topperLabel;

    public DashboardFrame() {

        service.loadStudents();

        setTitle("Student Management System");
        setSize(1050, 650);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());
        getContentPane().setBackground(background);

        // SIDEBAR

        JPanel sidebar = new JPanel();
        sidebar.setBackground(sidebarColor);
        sidebar.setPreferredSize(new Dimension(220, 650));
        sidebar.setLayout(new BoxLayout(sidebar, BoxLayout.Y_AXIS));
        sidebar.setBorder(
                BorderFactory.createEmptyBorder(25, 15, 20, 15));

        JLabel logo = new JLabel("STUDENT HUB");
        logo.setFont(new Font("Arial", Font.BOLD, 21));
        logo.setForeground(Color.WHITE);

        sidebar.add(logo);
        sidebar.add(Box.createVerticalStrut(35));

        addMenuButton(sidebar, "Dashboard", this::refreshDashboard);
        addMenuButton(sidebar, "Add Student", this::addStudent);
        addMenuButton(sidebar, "Display Students", this::displayStudents);
        addMenuButton(sidebar, "Search Student", this::searchStudent);
        addMenuButton(sidebar, "Update Student", this::updateStudent);
        addMenuButton(sidebar, "Delete Student", this::deleteStudent);
        addMenuButton(sidebar, "Report Card", this::reportCard);
        addMenuButton(sidebar, "Statistics", this::statistics);
        addMenuButton(sidebar, "Export to Excel", this::exportStudents);

        sidebar.add(Box.createVerticalGlue());

        addMenuButton(sidebar, "Exit", () -> {
            int answer = JOptionPane.showConfirmDialog(
                    this,
                    "Save and exit the application?",
                    "Confirm Exit",
                    JOptionPane.YES_NO_OPTION);

            if (answer == JOptionPane.YES_OPTION) {
                service.saveStudents();
                dispose();
                System.exit(0);
            }
        });

        // MAIN PANEL

        JPanel main = new JPanel(new BorderLayout(15, 20));
        main.setBackground(background);
        main.setBorder(
                BorderFactory.createEmptyBorder(30, 30, 30, 30));

        JLabel heading = new JLabel("Dashboard");
        heading.setFont(new Font("Arial", Font.BOLD, 30));

        JLabel subtitle =
                new JLabel("Manage student academic records");
        subtitle.setForeground(Color.GRAY);

        JPanel header = new JPanel();
        header.setOpaque(false);
        header.setLayout(new BoxLayout(header, BoxLayout.Y_AXIS));

        header.add(heading);
        header.add(Box.createVerticalStrut(8));
        header.add(subtitle);

        main.add(header, BorderLayout.NORTH);

        // DASHBOARD CARDS

        JPanel cards = new JPanel(new GridLayout(1, 3, 18, 18));
        cards.setOpaque(false);

        totalLabel = new JLabel("0");
        averageLabel = new JLabel("0.00%");
        topperLabel = new JLabel("No students yet");

        cards.add(createCard(
                "TOTAL STUDENTS",
                totalLabel,
                blue));

        cards.add(createCard(
                "AVERAGE PERCENTAGE",
                averageLabel,
                new Color(30, 160, 110)));

        cards.add(createCard(
                "TOPPER",
                topperLabel,
                new Color(220, 145, 45)));

        JPanel center = new JPanel(new BorderLayout(10, 20));
        center.setOpaque(false);

        center.add(cards, BorderLayout.NORTH);

        JLabel welcome = new JLabel(
                "<html><center>"
                + "<h2>Welcome to Student Hub!</h2>"
                + "Manage student records and academic results."
                + "</center></html>",
                SwingConstants.CENTER);

        welcome.setFont(new Font("Arial", Font.PLAIN, 16));

        center.add(welcome, BorderLayout.CENTER);

        main.add(center, BorderLayout.CENTER);

        add(sidebar, BorderLayout.WEST);
        add(main, BorderLayout.CENTER);

        refreshDashboard();

        setVisible(true);
    }

    // CREATE CARD

    private JPanel createCard(
            String title, JLabel value, Color accent) {

        JPanel card = new JPanel();

        card.setBackground(Color.WHITE);
        card.setLayout(new BoxLayout(card, BoxLayout.Y_AXIS));

        card.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createMatteBorder(
                        0, 5, 0, 0, accent),
                BorderFactory.createEmptyBorder(
                        25, 15, 20, 10)));

        JLabel heading = new JLabel(title);
        heading.setFont(new Font("Arial", Font.BOLD, 15));
        heading.setForeground(accent);

        value.setFont(new Font("Arial", Font.BOLD, 19));
        value.setForeground(sidebarColor);

        card.add(heading);
        card.add(Box.createVerticalStrut(20));
        card.add(value);

        return card;
    }

    // SIDEBAR BUTTON

    private void addMenuButton(
            JPanel sidebar, String text, Runnable action) {

        JButton button = new JButton(text);

        button.setMaximumSize(new Dimension(200, 42));
        button.setPreferredSize(new Dimension(190, 42));
        button.setAlignmentX(Component.LEFT_ALIGNMENT);
        button.setHorizontalAlignment(SwingConstants.LEFT);

        button.setFont(new Font("Arial", Font.PLAIN, 14));
        button.setForeground(Color.WHITE);
        button.setBackground(sidebarColor);

        button.setFocusPainted(false);
        button.setBorderPainted(false);
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));

        button.addActionListener(e -> action.run());

        sidebar.add(button);
        sidebar.add(Box.createVerticalStrut(7));
    }

    // REFRESH DASHBOARD

    private void refreshDashboard() {

        ArrayList<Student> students = service.getStudents();

        totalLabel.setText(String.valueOf(students.size()));

        if (students.isEmpty()) {
            averageLabel.setText("0.00%");
            topperLabel.setText("No students yet");
            return;
        }

        double totalPercentage = 0;
        double highestPercentage = -1;
        String topperName = "";

        for (Student student : students) {

            double percentage = student.getPercentage();

            totalPercentage += percentage;

            if (percentage > highestPercentage) {
                highestPercentage = percentage;
                topperName = student.getName();
            }
        }

        double average = totalPercentage / students.size();

        averageLabel.setText(
                String.format("%.2f%%", average));

        topperLabel.setText(
                "<html>" + topperName
                + "<br>"
                + String.format("%.2f%%", highestPercentage)
                + "</html>");
    }

    // ADD STUDENT

    private void addStudent() {

        JTextField name = new JTextField();
        JTextField age = new JTextField();

        JComboBox<String> gender =
                new JComboBox<String>(
                        new String[]{"Male", "Female", "Other"});

        JComboBox<Integer> year =
                new JComboBox<Integer>(
                        new Integer[]{1, 2, 3, 4});

        JTextField maths = new JTextField();
        JTextField java = new JTextField();
        JTextField dbms = new JTextField();
        JTextField os = new JTextField();
        JTextField cn = new JTextField();

        Object[] fields = {
            "Name:", name,
            "Age:", age,
            "Gender:", gender,
            "Year:", year,
            "Maths (0-100):", maths,
            "Java (0-100):", java,
            "DBMS (0-100):", dbms,
            "Operating Systems (0-100):", os,
            "Computer Networks (0-100):", cn
        };

        int result = JOptionPane.showConfirmDialog(
                this, fields, "Add Student",
                JOptionPane.OK_CANCEL_OPTION);

        if (result != JOptionPane.OK_OPTION) {
            return;
        }

        try {

            String studentName = name.getText().trim();
            int studentAge =
                    Integer.parseInt(age.getText().trim());

            double m = Double.parseDouble(maths.getText().trim());
            double j = Double.parseDouble(java.getText().trim());
            double d = Double.parseDouble(dbms.getText().trim());
            double o = Double.parseDouble(os.getText().trim());
            double c = Double.parseDouble(cn.getText().trim());

            if (studentName.isEmpty()
                    || studentAge < 1 || studentAge > 100
                    || m < 0 || m > 100
                    || j < 0 || j > 100
                    || d < 0 || d > 100
                    || o < 0 || o > 100
                    || c < 0 || c > 100) {

                throw new IllegalArgumentException(
                        "Enter a name, age from 1-100, "
                        + "and marks from 0-100.");
            }

            Student student = new Student(
                    studentName,
                    studentAge,
                    (String) gender.getSelectedItem(),
                    (Integer) year.getSelectedItem(),
                    m, j, d, o, c);

            if (service.addStudentFromGUI(student)) {

                JOptionPane.showMessageDialog(
                        this, "Student added successfully!");

                refreshDashboard();

            } else {

                JOptionPane.showMessageDialog(
                        this,
                        "A student with this name already exists.");
            }

        } catch (NumberFormatException ex) {

            JOptionPane.showMessageDialog(
                    this,
                    "Enter valid numbers for age and marks.",
                    "Invalid Input",
                    JOptionPane.ERROR_MESSAGE);

        } catch (IllegalArgumentException ex) {

            JOptionPane.showMessageDialog(
                    this, ex.getMessage(),
                    "Invalid Input",
                    JOptionPane.ERROR_MESSAGE);
        }
    }

    // DISPLAY STUDENTS

    private void displayStudents() {

    ArrayList<Student> students = service.getStudents();

    String[] columns = {
        "Name", "Age", "Gender", "Year",
        "Maths", "Java", "DBMS", "OS", "CN",
        "Percentage", "Grade"
    };

    DefaultTableModel model = new DefaultTableModel(columns, 0) {
        @Override
        public boolean isCellEditable(int row, int column) {
            return false;
        }
    };

    for (Student s : students) {
        model.addRow(new Object[]{
            s.getName(),
            s.getAge(),
            s.getGender(),
            s.getYear(),
            s.getMaths(),
            s.getJava(),
            s.getDbms(),
            s.getOperatingSystems(),
            s.getComputerNetworks(),
            s.getPercentage(),
            s.getGrade()
        });
    }

    JTable table = new JTable(model);
    table.setAutoCreateRowSorter(true);
    table.setRowHeight(25);

    JTextField searchField = new JTextField(20);

    JComboBox<String> yearFilter = new JComboBox<>(
            new String[]{"All Years", "1", "2", "3", "4"});

    JPanel searchPanel = new JPanel();

    searchPanel.add(new JLabel("Search Name:"));
    searchPanel.add(searchField);
    searchPanel.add(new JLabel("Filter Year:"));
    searchPanel.add(yearFilter);

    JPanel panel = new JPanel(new BorderLayout(5, 10));

    panel.add(searchPanel, BorderLayout.NORTH);
    panel.add(new JScrollPane(table), BorderLayout.CENTER);

    Runnable filterTable = () -> {

        String searchText =
                searchField.getText().trim().toLowerCase();

        String selectedYear =
                (String) yearFilter.getSelectedItem();

        javax.swing.table.TableRowSorter<DefaultTableModel> sorter =
                new javax.swing.table.TableRowSorter<>(model);

        table.setRowSorter(sorter);

        sorter.setRowFilter(
                new javax.swing.RowFilter<DefaultTableModel, Integer>() {

            @Override
            public boolean include(
                    Entry<? extends DefaultTableModel,
                    ? extends Integer> entry) {

                String name =
                        entry.getStringValue(0).toLowerCase();

                String year =
                        entry.getStringValue(3);

                boolean nameMatches =
                        name.contains(searchText);

                boolean yearMatches =
                        selectedYear.equals("All Years")
                        || year.equals(selectedYear);

                return nameMatches && yearMatches;
            }
        });
    };

    searchField.getDocument().addDocumentListener(
            new javax.swing.event.DocumentListener() {

        @Override
        public void insertUpdate(
                javax.swing.event.DocumentEvent e) {
            filterTable.run();
        }

        @Override
        public void removeUpdate(
                javax.swing.event.DocumentEvent e) {
            filterTable.run();
        }

        @Override
        public void changedUpdate(
                javax.swing.event.DocumentEvent e) {
            filterTable.run();
        }
    });

    yearFilter.addActionListener(e -> filterTable.run());

    JOptionPane.showMessageDialog(
            this,
            panel,
            "Student Records",
            JOptionPane.PLAIN_MESSAGE);
}

    // UPDATE STUDENT

    private void updateStudent() {

        String name = JOptionPane.showInputDialog(
                this, "Enter the existing student name:");

        if (name == null || name.trim().isEmpty()) {
            return;
        }

        Student s = service.findStudent(name.trim());

        if (s == null) {
            JOptionPane.showMessageDialog(
                    this, "Student not found.");
            return;
        }

        JTextField newName = new JTextField(s.getName());
        JTextField age = new JTextField(
                String.valueOf(s.getAge()));

        JComboBox<String> gender =
                new JComboBox<String>(
                        new String[]{"Male", "Female", "Other"});

        gender.setSelectedItem(s.getGender());

        JComboBox<Integer> year =
                new JComboBox<Integer>(
                        new Integer[]{1, 2, 3, 4});

        year.setSelectedItem(s.getYear());

        JTextField maths =
                new JTextField(String.valueOf(s.getMaths()));

        JTextField java =
                new JTextField(String.valueOf(s.getJava()));

        JTextField dbms =
                new JTextField(String.valueOf(s.getDbms()));

        JTextField os =
                new JTextField(
                        String.valueOf(s.getOperatingSystems()));

        JTextField cn =
                new JTextField(
                        String.valueOf(s.getComputerNetworks()));

        Object[] fields = {
            "Name:", newName,
            "Age:", age,
            "Gender:", gender,
            "Year:", year,
            "Maths:", maths,
            "Java:", java,
            "DBMS:", dbms,
            "Operating Systems:", os,
            "Computer Networks:", cn
        };

        int result = JOptionPane.showConfirmDialog(
                this, fields, "Update Student",
                JOptionPane.OK_CANCEL_OPTION);

        if (result != JOptionPane.OK_OPTION) {
            return;
        }

        try {

            int a = Integer.parseInt(age.getText().trim());

            double m = Double.parseDouble(maths.getText().trim());
            double j = Double.parseDouble(java.getText().trim());
            double d = Double.parseDouble(dbms.getText().trim());
            double o = Double.parseDouble(os.getText().trim());
            double c = Double.parseDouble(cn.getText().trim());

            if (newName.getText().trim().isEmpty()
                    || a < 1 || a > 100
                    || m < 0 || m > 100
                    || j < 0 || j > 100
                    || d < 0 || d > 100
                    || o < 0 || o > 100
                    || c < 0 || c > 100) {

                throw new IllegalArgumentException(
                        "Check the name, age, and marks.");
            }

            boolean updated = service.updateStudentFromGUI(
                    name.trim(),
                    newName.getText().trim(),
                    a,
                    (String) gender.getSelectedItem(),
                    (Integer) year.getSelectedItem(),
                    m, j, d, o, c);

            if (updated) {

                JOptionPane.showMessageDialog(
                        this, "Student updated!");

                refreshDashboard();

            } else {

                JOptionPane.showMessageDialog(
                        this, "Unable to update student.");
            }

        } catch (NumberFormatException ex) {

            JOptionPane.showMessageDialog(
                    this, "Enter valid numeric values.");

        } catch (IllegalArgumentException ex) {

            JOptionPane.showMessageDialog(
                    this, ex.getMessage());
        }
    }

    // DELETE STUDENT

    private void deleteStudent() {

        String name = JOptionPane.showInputDialog(
                this, "Enter student name to delete:");

        if (name == null || name.trim().isEmpty()) {
            return;
        }

        int answer = JOptionPane.showConfirmDialog(
                this,
                "Delete " + name + "?",
                "Confirm Delete",
                JOptionPane.YES_NO_OPTION);

        if (answer == JOptionPane.YES_OPTION) {

            if (service.removeStudent(name.trim())) {

                JOptionPane.showMessageDialog(
                        this, "Student deleted.");

                refreshDashboard();

            } else {

                JOptionPane.showMessageDialog(
                        this, "Student not found.");
            }
        }
    }

    // REPORT CARD

    private void reportCard() {

        String name = JOptionPane.showInputDialog(
                this, "Enter student name:");

        if (name == null || name.trim().isEmpty()) {
            return;
        }

        Student s = service.findStudent(name.trim());

        if (s == null) {
            JOptionPane.showMessageDialog(
                    this, "Student not found.");
            return;
        }

        JOptionPane.showMessageDialog(
                this,
                "STUDENT REPORT CARD\n\n"
                + "Name: " + s.getName()
                + "\nYear: " + s.getYear()
                + "\nMaths: " + s.getMaths()
                + "\nJava: " + s.getJava()
                + "\nDBMS: " + s.getDbms()
                + "\nOperating Systems: "
                + s.getOperatingSystems()
                + "\nComputer Networks: "
                + s.getComputerNetworks()
                + "\nTotal: " + s.getTotal()
                + "\nPercentage: " + s.getPercentage() + "%"
                + "\nGrade: " + s.getGrade(),
                "Report Card",
                JOptionPane.INFORMATION_MESSAGE);
    }

    // STATISTICS

    private void statistics() {

        ArrayList<Student> students = service.getStudents();

        if (students.isEmpty()) {
            JOptionPane.showMessageDialog(
                    this, "No students available.");
            return;
        }

        double total = 0;
        double highest = -1;
        double lowest = 101;

        String topName = "";
        String lowName = "";

        for (Student s : students) {

            double p = s.getPercentage();
            total += p;

            if (p > highest) {
                highest = p;
                topName = s.getName();
            }

            if (p < lowest) {
                lowest = p;
                lowName = s.getName();
            }
        }

        JOptionPane.showMessageDialog(
                this,
                "STUDENT STATISTICS\n\n"
                + "Total students: " + students.size()
                + "\nAverage percentage: "
                + String.format("%.2f", total / students.size()) + "%"
                + "\nHighest: " + topName + " (" + highest + "%)"
                + "\nLowest: " + lowName + " (" + lowest + "%)",
                "Statistics",
                JOptionPane.INFORMATION_MESSAGE);
    }
    private void searchStudent() {

        String name = JOptionPane.showInputDialog(
                this, "Enter student name:");

        if (name == null || name.trim().isEmpty()) {
                return;
        }

        Student student = service.findStudent(name.trim());

        if (student == null) {
                JOptionPane.showMessageDialog(
                        this, "Student not found.");
        } else {
                JOptionPane.showMessageDialog(
                        this,
                        "Name: " + student.getName()
                        + "\nAge: " + student.getAge()
                        + "\nGender: " + student.getGender()
                        + "\nYear: " + student.getYear()
                        + "\nPercentage: "
                        + student.getPercentage() + "%"
                        + "\nGrade: " + student.getGrade(),
                        "Student Details",
                        JOptionPane.INFORMATION_MESSAGE);
        }
    }

    // MAIN METHOD

    public static void main(String[] args) {
        SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {
                new DashboardFrame();
            }
        });
    }
    private void exportStudents() {
         ExportStudents.export(service.getStudents());
    }
}

