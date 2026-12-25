import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

/**
 * Student Grade Manager.
 *
 * Compile: javac GradeManager.java
 * Run:     java GradeManager
 * Test:    java GradeManager < sample_input.txt
 */
public class GradeManager {

    static final int SUBJECTS = 5;

    static class Student {
        private final String name;
        private final int rollNumber;
        private final int[] marks;

        Student(String name, int rollNumber, int[] marks) {
            this.name = name;
            this.rollNumber = rollNumber;
            this.marks = marks.clone();
        }

        String getName() {
            return name;
        }

        int getRollNumber() {
            return rollNumber;
        }

        /** Sum of the 5 marks. */
        int total() {
            int sum = 0;
            for (int mark : marks) {
                sum += mark;
            }
            return sum;
        }

        /** Total out of 500, as a percentage (for example 412 -> 82.4). */
        double percentage() {
            return (total() * 100.0) / (SUBJECTS * 100);
        }

        /** A for 90 and above, B for 75 and above, C for 60 and above, D for 40 and above, otherwise F. */
        String grade() {
            double pct = percentage();
            if (pct >= 90.0) {
                return "A";
            } else if (pct >= 75.0) {
                return "B";
            } else if (pct >= 60.0) {
                return "C";
            } else if (pct >= 40.0) {
                return "D";
            } else {
                return "F";
            }
        }

        String formattedMarks() {
            StringBuilder sb = new StringBuilder();
            for (int i = 0; i < marks.length; i++) {
                sb.append(marks[i]);
                if (i < marks.length - 1) {
                    sb.append(", ");
                }
            }
            return sb.toString();
        }
    }

    /** Asks until the user types a whole number between min and max, then returns it. */
    static int readInt(Scanner in, String prompt, int min, int max) {
        while (true) {
            System.out.print(prompt);
            String line = in.nextLine().trim();
            if (line.isEmpty()) {
                System.out.println("Input cannot be empty. Please enter a whole number between " + min + " and " + max + ".");
                continue;
            }
            try {
                int value = Integer.parseInt(line);
                if (value < min || value > max) {
                    System.out.println("Number must be between " + min + " and " + max + ". Please try again.");
                } else {
                    return value;
                }
            } catch (NumberFormatException e) {
                System.out.println("Invalid number: \"" + line + "\". Please enter a whole number.");
            }
        }
    }

    static boolean rollExists(List<Student> students, int roll) {
        for (Student s : students) {
            if (s.getRollNumber() == roll) {
                return true;
            }
        }
        return false;
    }

    static String formatRow(Student s) {
        return String.format("| %-4d | %-20s | %-22s | %-5d | %-10.2f | %-5s |",
                s.getRollNumber(),
                s.getName(),
                s.formattedMarks(),
                s.total(),
                s.percentage(),
                s.grade());
    }

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        List<Student> students = new ArrayList<>();
        int count = readInt(in, "How many students? ", 1, 100);

        for (int i = 1; i <= count; i++) {
            String name;
            while (true) {
                System.out.print("Name of student " + i + ": ");
                name = in.nextLine().trim();
                if (!name.isEmpty()) {
                    break;
                }
                System.out.println("Name cannot be empty. Please try again.");
            }

            int roll;
            while (true) {
                roll = readInt(in, "Roll number: ", 1, 99999);
                if (!rollExists(students, roll)) {
                    break;
                }
                System.out.println("Roll number " + roll + " already exists. Please enter a unique roll number.");
            }

            int[] marks = new int[SUBJECTS];
            for (int s = 0; s < SUBJECTS; s++) {
                marks[s] = readInt(in, "Marks in subject " + (s + 1) + " (0-100): ", 0, 100);
            }
            students.add(new Student(name, roll, marks));
        }

        System.out.println();
        System.out.printf("| %-4s | %-20s | %-22s | %-5s | %-10s | %-5s |%n",
                "Roll", "Name", "Marks", "Total", "Percentage", "Grade");
        System.out.println("|------|----------------------|------------------------|-------|------------|-------|");
        for (Student s : students) {
            System.out.println(formatRow(s));
        }

        Student topper = students.get(0);
        for (Student s : students) {
            if (s.total() > topper.total()) {
                topper = s;
            }
        }
        System.out.println();
        System.out.println("Class topper: " + topper.getName() + " (roll " + topper.getRollNumber() + ") with "
                + topper.total() + " / " + (SUBJECTS * 100) + ".");

        System.out.println();
        while (true) {
            int searchRoll = readInt(in, "Roll number to search (0 to quit): ", 0, 99999);
            if (searchRoll == 0) {
                break;
            }
            Student found = null;
            for (Student s : students) {
                if (s.getRollNumber() == searchRoll) {
                    found = s;
                    break;
                }
            }
            if (found != null) {
                System.out.println(formatRow(found));
            } else {
                System.out.println("No student with roll number " + searchRoll + ".");
            }
        }
    }
}