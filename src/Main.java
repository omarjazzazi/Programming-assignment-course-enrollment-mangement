import javax.swing.*;
import javax.swing.table.*;
import java.awt.*;
import java.awt.event.*;

public class Main {

    // -------------------------------------------------------
    // STUDENT CLASS
    // -------------------------------------------------------
    static class Student {
        String studentID, fullName, email, phone, dateOfBirth, major, academicYear;
        public Student(String studentID, String fullName, String email,
                       String phone, String dateOfBirth, String major, String academicYear) {
            this.studentID = studentID; this.fullName = fullName;
            this.email = email; this.phone = phone;
            this.dateOfBirth = dateOfBirth; this.major = major;
            this.academicYear = academicYear;
        }
    }

    // -------------------------------------------------------
    // COURSE CLASS
    // -------------------------------------------------------
    static class Course {
        String courseID, courseName, department, prerequisites;
        int maxCapacity, creditHours;
        public Course(String courseID, String courseName, String department,
                      int maxCapacity, int creditHours, String prerequisites) {
            this.courseID = courseID; this.courseName = courseName;
            this.department = department; this.maxCapacity = maxCapacity;
            this.creditHours = creditHours; this.prerequisites = prerequisites;
        }
    }

    // -------------------------------------------------------
    // ENROLLMENT CLASS
    // -------------------------------------------------------
    static class Enrollment {
        String enrollmentID, studentID, courseID, semester, grade, status, enrollmentDate;
        public Enrollment(String enrollmentID, String studentID, String courseID,
                          String semester, String grade, String status, String enrollmentDate) {
            this.enrollmentID = enrollmentID; this.studentID = studentID;
            this.courseID = courseID; this.semester = semester;
            this.grade = grade; this.status = status;
            this.enrollmentDate = enrollmentDate;
        }
    }

    // -------------------------------------------------------
    // INSTRUCTOR CLASS
    // -------------------------------------------------------
    static class Instructor {
        String instructorID, fullName, department, email;
        public Instructor(String instructorID, String fullName,
                          String department, String email) {
            this.instructorID = instructorID; this.fullName = fullName;
            this.department = department; this.email = email;
        }
    }

    // -------------------------------------------------------
    // WAITLIST CLASS
    // -------------------------------------------------------
    static class Waitlist {
        String waitlistID, studentID, courseID, requestDate;
        int positionRank;
        public Waitlist(String waitlistID, String studentID, String courseID,
                        int positionRank, String requestDate) {
            this.waitlistID = waitlistID; this.studentID = studentID;
            this.courseID = courseID; this.positionRank = positionRank;
            this.requestDate = requestDate;
        }
    }

    // -------------------------------------------------------
    // SAMPLE DATA
    // -------------------------------------------------------
    static Student[] students = {
        new Student("S001", "Ali Hassan",     "ali@uni.edu",    "0791111111", "2000-03-15", "Computer Science", "Year 2"),
        new Student("S002", "Sara Ahmed",     "sara@uni.edu",   "0792222222", "2001-07-22", "Mathematics",      "Year 1"),
        new Student("S003", "Omar Khalil",    "omar@uni.edu",   "0793333333", "1999-11-05", "Physics",          "Year 3"),
        new Student("S004", "Lina Nasser",    "lina@uni.edu",   "0794444444", "2002-01-30", "Computer Science", "Year 1"),
        new Student("S005", "Yousef Mansour", "yousef@uni.edu", "0795555555", "2000-09-18", "Engineering",      "Year 2")
    };

    static Course[] courses = {
        new Course("C101", "Introduction to Programming", "Computer Science", 30, 3, "None"),
        new Course("C102", "Data Structures",             "Computer Science", 25, 3, "C101"),
        new Course("C103", "Calculus I",                  "Mathematics",      40, 4, "None"),
        new Course("C104", "Physics I",                   "Physics",          35, 4, "None")
    };

    static Enrollment[] enrollments = {
        new Enrollment("E001", "S001", "C101", "Fall 2024",   "A",  "Active",    "2024-09-01"),
        new Enrollment("E002", "S001", "C103", "Fall 2024",   "B+", "Active",    "2024-09-01"),
        new Enrollment("E003", "S002", "C103", "Spring 2025", "A-", "Active",    "2025-02-01"),
        new Enrollment("E004", "S003", "C104", "Fall 2024",   "B",  "Completed", "2024-09-01"),
        new Enrollment("E005", "S004", "C101", "Spring 2025", "A",  "Active",    "2025-02-01")
    };

    static Instructor[] instructors = {
        new Instructor("I001", "Dr. Khalid Younis", "Computer Science", "khalid@uni.edu"),
        new Instructor("I002", "Dr. Hana Salem",    "Mathematics",      "hana@uni.edu"),
        new Instructor("I003", "Dr. Rami Nour",     "Physics",          "rami@uni.edu")
    };

    static Waitlist[] waitlist = {
        new Waitlist("W001", "S002", "C102", 1, "2024-08-20"),
        new Waitlist("W002", "S005", "C102", 2, "2024-08-21"),
        new Waitlist("W003", "S003", "C101", 1, "2025-01-15")
    };

    // -------------------------------------------------------
    // LINEAR SEARCH FUNCTIONS
    // -------------------------------------------------------
    static Student searchStudentByID(String targetID) {
        for (Student s : students)
            if (s.studentID.equalsIgnoreCase(targetID.trim())) return s;
        return null;
    }

    static Course searchCourseByID(String targetID) {
        for (Course c : courses)
            if (c.courseID.equalsIgnoreCase(targetID.trim())) return c;
        return null;
    }

    // -------------------------------------------------------
    // COLOR SCHEME
    // -------------------------------------------------------
    static Color DARK_BG     = new Color(15,  23,  42);
    static Color SIDEBAR_BG  = new Color(30,  41,  59);
    static Color CARD_BG     = new Color(30,  41,  59);
    static Color ACCENT      = new Color(99,  102, 241);
    static Color ACCENT_DARK = new Color(67,  56,  202);
    static Color TEXT_WHITE  = new Color(248, 250, 252);
    static Color TEXT_GRAY   = new Color(148, 163, 184);
    static Color SUCCESS     = new Color(34,  197, 94);
    static Color WARNING     = new Color(251, 191, 36);
    static Color DANGER      = new Color(239, 68,  68);
    static Color TABLE_ROW1  = new Color(30,  41,  59);
    static Color TABLE_ROW2  = new Color(15,  23,  42);

    // -------------------------------------------------------
    // MAIN WINDOW
    // -------------------------------------------------------
    static JPanel contentPanel;
    static CardLayout cardLayout;
    static JLabel statusBar;

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> buildUI());
    }

    static void buildUI() {
        JFrame frame = new JFrame("Course Enrollment Management System");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(1100, 700);
        frame.setLocationRelativeTo(null);
        frame.setBackground(DARK_BG);

        // Main layout
        JPanel mainPanel = new JPanel(new BorderLayout());
        mainPanel.setBackground(DARK_BG);

        // Sidebar
        mainPanel.add(buildSidebar(), BorderLayout.WEST);

        // Content area with CardLayout so we can switch between pages
        cardLayout = new CardLayout();
        contentPanel = new JPanel(cardLayout);
        contentPanel.setBackground(DARK_BG);
        contentPanel.add(buildDashboard(),   "dashboard");
        contentPanel.add(buildStudentsPage(), "students");
        contentPanel.add(buildCoursesPage(),  "courses");
        contentPanel.add(buildEnrollmentsPage(), "enrollments");
        contentPanel.add(buildInstructorsPage(), "instructors");
        contentPanel.add(buildWaitlistPage(), "waitlist");
        contentPanel.add(buildSearchPage(),   "search");

        mainPanel.add(contentPanel, BorderLayout.CENTER);

        // Status bar at the bottom
        statusBar = new JLabel("  Welcome to the Course Enrollment Management System");
        statusBar.setForeground(TEXT_GRAY);
        statusBar.setBackground(SIDEBAR_BG);
        statusBar.setOpaque(true);
        statusBar.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        statusBar.setBorder(BorderFactory.createEmptyBorder(5, 10, 5, 10));
        mainPanel.add(statusBar, BorderLayout.SOUTH);

        frame.setContentPane(mainPanel);
        frame.setVisible(true);
    }

    // -------------------------------------------------------
    // SIDEBAR
    // -------------------------------------------------------
    static JPanel buildSidebar() {
        JPanel sidebar = new JPanel();
        sidebar.setLayout(new BoxLayout(sidebar, BoxLayout.Y_AXIS));
        sidebar.setBackground(SIDEBAR_BG);
        sidebar.setPreferredSize(new Dimension(220, 0));
        sidebar.setBorder(BorderFactory.createEmptyBorder(20, 10, 20, 10));

        // Logo / title
        JLabel logo = new JLabel("  CEMS");
        logo.setFont(new Font("Segoe UI", Font.BOLD, 22));
        logo.setForeground(ACCENT);
        logo.setAlignmentX(Component.LEFT_ALIGNMENT);
        sidebar.add(logo);

        JLabel subtitle = new JLabel("  Enrollment System");
        subtitle.setFont(new Font("Segoe UI", Font.PLAIN, 11));
        subtitle.setForeground(TEXT_GRAY);
        subtitle.setAlignmentX(Component.LEFT_ALIGNMENT);
        sidebar.add(subtitle);
        sidebar.add(Box.createVerticalStrut(30));

        // Nav buttons
        String[][] navItems = {
            {"Dashboard",   "dashboard"},
            {"Students",    "students"},
            {"Courses",     "courses"},
            {"Enrollments", "enrollments"},
            {"Instructors", "instructors"},
            {"Waitlist",    "waitlist"},
            {"Search",      "search"}
        };

        for (String[] item : navItems) {
            JButton btn = createNavButton(item[0], item[1]);
            sidebar.add(btn);
            sidebar.add(Box.createVerticalStrut(5));
        }

        return sidebar;
    }

    static JButton createNavButton(String label, String page) {
        JButton btn = new JButton("  " + label);
        btn.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        btn.setForeground(TEXT_WHITE);
        btn.setBackground(SIDEBAR_BG);
        btn.setBorderPainted(false);
        btn.setFocusPainted(false);
        btn.setAlignmentX(Component.LEFT_ALIGNMENT);
        btn.setMaximumSize(new Dimension(200, 40));
        btn.setHorizontalAlignment(SwingConstants.LEFT);
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));

        btn.addMouseListener(new MouseAdapter() {
            public void mouseEntered(MouseEvent e) { btn.setBackground(ACCENT_DARK); }
            public void mouseExited(MouseEvent e)  { btn.setBackground(SIDEBAR_BG);  }
        });

        btn.addActionListener(e -> {
            cardLayout.show(contentPanel, page);
            statusBar.setText("  Viewing: " + label);
        });

        return btn;
    }

    // -------------------------------------------------------
    // DASHBOARD PAGE
    // -------------------------------------------------------
    static JPanel buildDashboard() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(DARK_BG);
        panel.setBorder(BorderFactory.createEmptyBorder(30, 30, 30, 30));

        JLabel title = new JLabel("Dashboard");
        title.setFont(new Font("Segoe UI", Font.BOLD, 26));
        title.setForeground(TEXT_WHITE);
        panel.add(title, BorderLayout.NORTH);

        // Stats cards
        JPanel cards = new JPanel(new GridLayout(1, 4, 20, 0));
        cards.setBackground(DARK_BG);
        cards.setBorder(BorderFactory.createEmptyBorder(30, 0, 30, 0));

        cards.add(buildStatCard("Students",    String.valueOf(students.length),    ACCENT));
        cards.add(buildStatCard("Courses",     String.valueOf(courses.length),     SUCCESS));
        cards.add(buildStatCard("Enrollments", String.valueOf(enrollments.length), WARNING));
        cards.add(buildStatCard("Waitlist",    String.valueOf(waitlist.length),    DANGER));

        panel.add(cards, BorderLayout.CENTER);

        // Recent students table
        JLabel recentLabel = new JLabel("Recent Students");
        recentLabel.setFont(new Font("Segoe UI", Font.BOLD, 16));
        recentLabel.setForeground(TEXT_WHITE);

        String[] cols = {"Student ID", "Full Name", "Major", "Academic Year"};
        Object[][] data = new Object[students.length][4];
        for (int i = 0; i < students.length; i++) {
            data[i][0] = students[i].studentID;
            data[i][1] = students[i].fullName;
            data[i][2] = students[i].major;
            data[i][3] = students[i].academicYear;
        }

        JTable table = buildTable(cols, data);
        JScrollPane scroll = new JScrollPane(table);
        scroll.getViewport().setBackground(DARK_BG);
        scroll.setBorder(BorderFactory.createEmptyBorder());

        JPanel bottom = new JPanel(new BorderLayout());
        bottom.setBackground(DARK_BG);
        bottom.add(recentLabel, BorderLayout.NORTH);
        bottom.add(scroll, BorderLayout.CENTER);

        panel.add(bottom, BorderLayout.SOUTH);
        return panel;
    }

    static JPanel buildStatCard(String label, String value, Color color) {
        JPanel card = new JPanel();
        card.setLayout(new BoxLayout(card, BoxLayout.Y_AXIS));
        card.setBackground(CARD_BG);
        card.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(color, 2, true),
            BorderFactory.createEmptyBorder(20, 20, 20, 20)
        ));

        JLabel val = new JLabel(value);
        val.setFont(new Font("Segoe UI", Font.BOLD, 36));
        val.setForeground(color);
        val.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel lbl = new JLabel(label);
        lbl.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        lbl.setForeground(TEXT_GRAY);
        lbl.setAlignmentX(Component.CENTER_ALIGNMENT);

        card.add(Box.createVerticalGlue());
        card.add(val);
        card.add(Box.createVerticalStrut(5));
        card.add(lbl);
        card.add(Box.createVerticalGlue());

        return card;
    }

    // -------------------------------------------------------
    // STUDENTS PAGE
    // -------------------------------------------------------
    static JPanel buildStudentsPage() {
        String[] cols = {"Student ID", "Full Name", "Email", "Phone", "Date of Birth", "Major", "Academic Year"};
        Object[][] data = new Object[students.length][7];
        for (int i = 0; i < students.length; i++) {
            data[i] = new Object[]{
                students[i].studentID, students[i].fullName, students[i].email,
                students[i].phone, students[i].dateOfBirth, students[i].major, students[i].academicYear
            };
        }
        return buildTablePage("Students", cols, data);
    }

    // -------------------------------------------------------
    // COURSES PAGE
    // -------------------------------------------------------
    static JPanel buildCoursesPage() {
        String[] cols = {"Course ID", "Course Name", "Department", "Max Capacity", "Credit Hours", "Prerequisites"};
        Object[][] data = new Object[courses.length][6];
        for (int i = 0; i < courses.length; i++) {
            data[i] = new Object[]{
                courses[i].courseID, courses[i].courseName, courses[i].department,
                courses[i].maxCapacity, courses[i].creditHours, courses[i].prerequisites
            };
        }
        return buildTablePage("Courses", cols, data);
    }

    // -------------------------------------------------------
    // ENROLLMENTS PAGE
    // -------------------------------------------------------
    static JPanel buildEnrollmentsPage() {
        String[] cols = {"Enrollment ID", "Student ID", "Course ID", "Semester", "Grade", "Status", "Enrollment Date"};
        Object[][] data = new Object[enrollments.length][7];
        for (int i = 0; i < enrollments.length; i++) {
            data[i] = new Object[]{
                enrollments[i].enrollmentID, enrollments[i].studentID, enrollments[i].courseID,
                enrollments[i].semester, enrollments[i].grade, enrollments[i].status, enrollments[i].enrollmentDate
            };
        }
        return buildTablePage("Enrollments", cols, data);
    }

    // -------------------------------------------------------
    // INSTRUCTORS PAGE
    // -------------------------------------------------------
    static JPanel buildInstructorsPage() {
        String[] cols = {"Instructor ID", "Full Name", "Department", "Email"};
        Object[][] data = new Object[instructors.length][4];
        for (int i = 0; i < instructors.length; i++) {
            data[i] = new Object[]{
                instructors[i].instructorID, instructors[i].fullName,
                instructors[i].department, instructors[i].email
            };
        }
        return buildTablePage("Instructors", cols, data);
    }

    // -------------------------------------------------------
    // WAITLIST PAGE
    // -------------------------------------------------------
    static JPanel buildWaitlistPage() {
        String[] cols = {"Waitlist ID", "Student ID", "Course ID", "Position Rank", "Request Date"};
        Object[][] data = new Object[waitlist.length][5];
        for (int i = 0; i < waitlist.length; i++) {
            data[i] = new Object[]{
                waitlist[i].waitlistID, waitlist[i].studentID, waitlist[i].courseID,
                waitlist[i].positionRank, waitlist[i].requestDate
            };
        }
        return buildTablePage("Waitlist", cols, data);
    }

    // -------------------------------------------------------
    // SEARCH PAGE — uses the linear search algorithm
    // -------------------------------------------------------
    static JPanel buildSearchPage() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(DARK_BG);
        panel.setBorder(BorderFactory.createEmptyBorder(30, 30, 30, 30));

        JLabel title = new JLabel("Search");
        title.setFont(new Font("Segoe UI", Font.BOLD, 26));
        title.setForeground(TEXT_WHITE);
        panel.add(title, BorderLayout.NORTH);

        // Search controls
        JPanel searchBar = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 20));
        searchBar.setBackground(DARK_BG);

        String[] options = {"Search by Student ID", "Search by Course ID", "Search Enrollments by Student ID"};
        JComboBox<String> dropdown = new JComboBox<>(options);
        dropdown.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        dropdown.setBackground(CARD_BG);
        dropdown.setForeground(TEXT_WHITE);
        dropdown.setPreferredSize(new Dimension(280, 36));

        JTextField searchField = new JTextField();
        searchField.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        searchField.setBackground(CARD_BG);
        searchField.setForeground(TEXT_WHITE);
        searchField.setCaretColor(TEXT_WHITE);
        searchField.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(ACCENT, 1, true),
            BorderFactory.createEmptyBorder(5, 10, 5, 10)
        ));
        searchField.setPreferredSize(new Dimension(200, 36));

        JButton searchBtn = new JButton("Search");
        searchBtn.setFont(new Font("Segoe UI", Font.BOLD, 13));
        searchBtn.setBackground(ACCENT);
        searchBtn.setForeground(TEXT_WHITE);
        searchBtn.setBorderPainted(false);
        searchBtn.setFocusPainted(false);
        searchBtn.setPreferredSize(new Dimension(100, 36));
        searchBtn.setCursor(new Cursor(Cursor.HAND_CURSOR));

        searchBar.add(dropdown);
        searchBar.add(searchField);
        searchBar.add(searchBtn);
        panel.add(searchBar, BorderLayout.CENTER);

        // Results area
        JTextArea results = new JTextArea();
        results.setFont(new Font("Segoe UI Mono", Font.PLAIN, 13));
        results.setBackground(CARD_BG);
        results.setForeground(TEXT_WHITE);
        results.setEditable(false);
        results.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));
        results.setText("Results will appear here...");

        JScrollPane scroll = new JScrollPane(results);
        scroll.setBorder(BorderFactory.createLineBorder(ACCENT, 1, true));
        scroll.getViewport().setBackground(CARD_BG);
        panel.add(scroll, BorderLayout.SOUTH);
        panel.setPreferredSize(new Dimension(0, 500));

        // Search button action — this is where the linear search runs
        searchBtn.addActionListener(e -> {
            String query = searchField.getText().trim();
            int selected = dropdown.getSelectedIndex();

            if (query.isEmpty()) {
                results.setText("Please enter an ID to search.");
                return;
            }

            StringBuilder output = new StringBuilder();

            // LINEAR SEARCH — option 1: search student by ID
            if (selected == 0) {
                Student found = searchStudentByID(query);
                if (found != null) {
                    output.append("Student found!\n");
                    output.append("------------------------------\n");
                    output.append("Student ID   : ").append(found.studentID).append("\n");
                    output.append("Full Name    : ").append(found.fullName).append("\n");
                    output.append("Email        : ").append(found.email).append("\n");
                    output.append("Phone        : ").append(found.phone).append("\n");
                    output.append("Date of Birth: ").append(found.dateOfBirth).append("\n");
                    output.append("Major        : ").append(found.major).append("\n");
                    output.append("Academic Year: ").append(found.academicYear).append("\n");
                    output.append("------------------------------");
                } else {
                    output.append("No student found with ID: ").append(query);
                }
            }

            // LINEAR SEARCH — option 2: search course by ID
            else if (selected == 1) {
                Course found = searchCourseByID(query);
                if (found != null) {
                    output.append("Course found!\n");
                    output.append("------------------------------\n");
                    output.append("Course ID    : ").append(found.courseID).append("\n");
                    output.append("Course Name  : ").append(found.courseName).append("\n");
                    output.append("Department   : ").append(found.department).append("\n");
                    output.append("Max Capacity : ").append(found.maxCapacity).append("\n");
                    output.append("Credit Hours : ").append(found.creditHours).append("\n");
                    output.append("Prerequisites: ").append(found.prerequisites).append("\n");
                    output.append("------------------------------");
                } else {
                    output.append("No course found with ID: ").append(query);
                }
            }

            // LINEAR SEARCH — option 3: search all enrollments by student ID
            else if (selected == 2) {
                boolean found = false;
                for (Enrollment en : enrollments) {
                    if (en.studentID.equalsIgnoreCase(query)) {
                        output.append("------------------------------\n");
                        output.append("Enrollment ID  : ").append(en.enrollmentID).append("\n");
                        output.append("Student ID     : ").append(en.studentID).append("\n");
                        output.append("Course ID      : ").append(en.courseID).append("\n");
                        output.append("Semester       : ").append(en.semester).append("\n");
                        output.append("Grade          : ").append(en.grade).append("\n");
                        output.append("Status         : ").append(en.status).append("\n");
                        output.append("Enrollment Date: ").append(en.enrollmentDate).append("\n");
                        found = true;
                    }
                }
                if (!found) output.append("No enrollments found for Student ID: ").append(query);
            }

            results.setText(output.toString());
            statusBar.setText("  Search completed for: " + query);
        });

        return panel;
    }

    // -------------------------------------------------------
    // REUSABLE TABLE PAGE BUILDER
    // -------------------------------------------------------
    static JPanel buildTablePage(String titleText, String[] cols, Object[][] data) {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(DARK_BG);
        panel.setBorder(BorderFactory.createEmptyBorder(30, 30, 30, 30));

        JLabel title = new JLabel(titleText);
        title.setFont(new Font("Segoe UI", Font.BOLD, 26));
        title.setForeground(TEXT_WHITE);
        title.setBorder(BorderFactory.createEmptyBorder(0, 0, 20, 0));
        panel.add(title, BorderLayout.NORTH);

        JTable table = buildTable(cols, data);
        JScrollPane scroll = new JScrollPane(table);
        scroll.getViewport().setBackground(TABLE_ROW1);
        scroll.setBorder(BorderFactory.createLineBorder(ACCENT, 1, true));
        panel.add(scroll, BorderLayout.CENTER);

        return panel;
    }

    // -------------------------------------------------------
    // REUSABLE TABLE BUILDER
    // -------------------------------------------------------
    static JTable buildTable(String[] cols, Object[][] data) {
        JTable table = new JTable(data, cols) {
            public boolean isCellEditable(int r, int c) { return false; }
        };

        table.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        table.setForeground(TEXT_WHITE);
        table.setBackground(TABLE_ROW1);
        table.setRowHeight(36);
        table.setShowGrid(false);
        table.setIntercellSpacing(new Dimension(0, 0));
        table.setSelectionBackground(ACCENT);
        table.setSelectionForeground(TEXT_WHITE);

        // Header styling
        JTableHeader header = table.getTableHeader();
        header.setFont(new Font("Segoe UI", Font.BOLD, 13));
        header.setBackground(ACCENT_DARK);
        header.setForeground(TEXT_WHITE);
        header.setBorder(BorderFactory.createEmptyBorder());

        // Alternating row colors
        table.setDefaultRenderer(Object.class, new DefaultTableCellRenderer() {
            public Component getTableCellRendererComponent(JTable t, Object val,
                    boolean sel, boolean foc, int row, int col) {
                super.getTableCellRendererComponent(t, val, sel, foc, row, col);
                setForeground(TEXT_WHITE);
                setBorder(BorderFactory.createEmptyBorder(0, 15, 0, 15));
                if (sel) {
                    setBackground(ACCENT);
                } else {
                    setBackground(row % 2 == 0 ? TABLE_ROW1 : TABLE_ROW2);
                }
                return this;
            }
        });

        return table;
    }
}