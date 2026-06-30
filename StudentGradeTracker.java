import java.util.Scanner;

public class StudentGradeTracker {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of students: ");
        int n = sc.nextInt();
        sc.nextLine();

        String[] names = new String[n];
        int[] marks = new int[n];

        int total = 0;
        int highest = Integer.MIN_VALUE;
        int lowest = Integer.MAX_VALUE;

        for (int i = 0; i < n; i++) {

            // Name Validation
            while (true) {
                System.out.print("Enter Student Name: ");
                names[i] = sc.nextLine();

                if (names[i].trim().isEmpty()) {
                    System.out.println("Error: Name cannot be empty!");
                } else {
                    break;
                }
            }

            // Marks Validation
            while (true) {
                System.out.print("Enter Marks (0-100): ");

                if (sc.hasNextInt()) {
                    marks[i] = sc.nextInt();

                    if (marks[i] >= 0 && marks[i] <= 100) {
                        break;
                    } else {
                        System.out.println("Error: Marks must be between 0 and 100!");
                    }
                } else {
                    System.out.println("Error: Enter numbers only!");
                    sc.next();
                }
            }

            sc.nextLine();

            total += marks[i];

            if (marks[i] > highest)
                highest = marks[i];

            if (marks[i] < lowest)
                lowest = marks[i];
        }

        double average = (double) total / n;

        System.out.println("\n----- Student Report -----");
        for (int i = 0; i < n; i++) {
            System.out.println(names[i] + " : " + marks[i]);
        }

        System.out.println("\nAverage Marks : " + average);
        System.out.println("Highest Marks : " + highest);
        System.out.println("Lowest Marks  : " + lowest);

        sc.close();
    }
}