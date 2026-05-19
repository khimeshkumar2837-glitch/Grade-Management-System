import java.util.Scanner;

public class GradeManagementSystem {
    private static String[] studentNames;
    private static double[][] studentMarks;
    private static final int MAX_STUDENTS = 100;
    private static final int SUBJECT_COUNT = 5;
    private static int studentCount = 0;
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        initializeArrays();
        boolean running = true;

        while(running) {
            System.out.println("\n=== GRADE MANAGEMENT SYSTEM ===");
            System.out.println("1. Add Student Marks");
            System.out.println("2. View All Students");
            System.out.println("3. Calculate Averages");
            System.out.println("4. Find Top Performers");
            System.out.println("5. Generate Report");
            System.out.println("6. Exit");
            System.out.print("Enter your choice: ");

            int choice = getValidInt(1, 6);

            switch(choice) {
                case 1:
                    addStudentMarks();
                    break;
                case 2:
                    viewAllStudents();
                    break;
                case 3:
                    calculateAverages();
                    break;
                case 4:
                    findTopPerformers();
                    break;
                case 5:
                    generateReport();
                    break;
                case 6:
                    running = false;
                    System.out.println("Thank you for using Grade Management System!");
                    break;
            }
        }
        scanner.close();
    }

    private static void initializeArrays() {
        studentNames = new String[MAX_STUDENTS];
        studentMarks = new double[MAX_STUDENTS][SUBJECT_COUNT];
    }

    private static void addStudentMarks() {
        if(studentCount >= MAX_STUDENTS) {
            System.out.println("Maximum student limit reached!");
            return;
        }

        System.out.println("\n=== ADD STUDENT MARKS ===");
        System.out.print("Enter Student Name: ");
        String name = scanner.nextLine();
        studentNames[studentCount] = name;

        String[] subjects = {"Mathematics", "Science", "English", "History", "Computer"};

        System.out.println("\nEnter marks for 5 subjects (out of 100):");
        for(int i = 0; i < SUBJECT_COUNT; i++) {
            System.out.print(subjects[i] + ": ");
            double mark = getValidMark();
            studentMarks[studentCount][i] = mark;
        }

        studentCount++;
        System.out.println("Student marks added successfully!");
    }

    private static double calculateStudentAverage(int studentIndex) {
        double sum = 0;
        for(int i = 0; i < SUBJECT_COUNT; i++) {
            sum += studentMarks[studentIndex][i];
        }
        return sum / SUBJECT_COUNT;
    }

    private static void calculateAverages() {
        System.out.println("\n=== STUDENT AVERAGES ===");
        for(int i = 0; i < studentCount; i++) {
            double average = calculateStudentAverage(i);
            String grade = getGrade(average);
            System.out.printf("%-20s: Average = %.2f, Grade = %s\n",
                            studentNames[i], average, grade);
        }
    }

    private static String getGrade(double average) {
        if(average >= 90) return "A+";
        else if(average >= 80) return "A";
        else if(average >= 70) return "B";
        else if(average >= 60) return "C";
        else if(average >= 50) return "D";
        else return "F";
    }

    private static int getValidInt(int min, int max) {
        int value;
        while(true) {
            try {
                value = scanner.nextInt();
                scanner.nextLine();
                if(value >= min && value <= max) {
                    return value;
                } else {
                    System.out.printf("Please enter a number between %d and %d: ", min, max);
                }
            } catch(Exception e) {
                System.out.print("Invalid input! Please enter a number: ");
                scanner.nextLine();
            }
        }
    }

    private static double getValidMark() {
        double mark;
        while(true) {
            try {
                mark = scanner.nextDouble();
                scanner.nextLine();
                if(mark >= 0 && mark <= 100) {
                    return mark;
                } else {
                    System.out.print("Marks must be between 0 and 100. Please re-enter: ");
                }
            } catch(Exception e) {
                System.out.print("Invalid input! Please enter a number: ");
                scanner.nextLine();
            }
        }
    }

    private static void viewAllStudents() {
        System.out.println("Viewing all students...");
    }

    private static void findTopPerformers() {
        System.out.println("Finding top performers...");
    }

    private static void generateReport() {
        System.out.println("Generating report...");
    }
}
