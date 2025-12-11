import java.util.*;

public class CGPACalculator {

    // Convert grade letter to grade point
    public static int getGradePoint(String grade) {
        switch (grade.toUpperCase()) {
            case "O":  return 10;
            case "A+": return 9;
            case "A":  return 8;
            case "B+": return 7;
            case "B":  return 6;
            case "C":  return 5;
            case "E":  return 0;
            default:
                System.out.println("Invalid grade! Counting as 0.");
                return 0;
        }
    }

    // Calculate SGPA for one semester
    public static double calculateSGPA(Scanner sc, int semNo) {
        System.out.print("Enter number of subjects in Semester " + semNo + ": ");
        int subjects = sc.nextInt();

        double totalPoints = 0;
        int totalCredits = 0;

        for (int i = 1; i <= subjects; i++) {
            System.out.println("Subject " + i + ":");

            System.out.print("   Enter grade (O, A+, A, B+, B, C, E): ");
            String grade = sc.next();

            System.out.print("   Enter credit of subject: ");
            int credit = sc.nextInt();

            int gradePoint = getGradePoint(grade);
            totalPoints += gradePoint * credit;
            totalCredits += credit;
        }

        return totalPoints / totalCredits;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        double[] sgpa = new double[8];  
        int[] semUsed = new int[8];
        int count = 0;

        System.out.println("\n===================================");
        System.out.println("       CGPA CALCULATOR (8 SEM)     ");
        System.out.println("===================================\n");

        for (int i = 1; i <= 8; i++) {
            System.out.print("Do you want to enter details for Semester " + i + "? (yes/no): ");
            String choice = sc.next();

            if (choice.equalsIgnoreCase("yes")) {
                double semSGPA = calculateSGPA(sc, i);
                sgpa[count] = semSGPA;
                semUsed[count] = i;
                count++;

                System.out.printf("\n>>> SGPA for Semester %d = %.2f\n\n", i, semSGPA);
            }
        }

        // Display all entered SGPA clearly
        System.out.println("\n===================================");
        System.out.println("      SEMESTER-WISE SGPA SUMMARY   ");
        System.out.println("===================================");

        double total = 0;

        for (int i = 0; i < count; i++) {
            System.out.printf("Semester %d SGPA : %.2f\n", semUsed[i], sgpa[i]);
            total += sgpa[i];
        }

        // Calculate CGPA
        double cgpa = (count > 0) ? (total / count) : 0;

        System.out.println("-----------------------------------");
        System.out.printf("Total Semesters Entered: %d\n", count);
        System.out.printf("Final CGPA: %.2f\n", cgpa);
        System.out.println("===================================");
        System.out.println("          CALCULATION DONE         ");
        System.out.println("===================================\n");

        sc.close();
    }
}
