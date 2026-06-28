import java.util.*;

public class ExamScoreAnalyzer {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<Integer> scores = new ArrayList<>();


        while (true) {
            System.out.println("\n1. Add Score");
            System.out.println("2. View All Scores");
            System.out.println("3. Show Highest, Lowest, and Average Score");
            System.out.println("4. Exit");
            System.out.print("Enter your choice: ");
            int choice = sc.nextInt();

            switch (choice) {
                case 1:
                    System.out.print("Enter score: ");
                    int score = sc.nextInt();
                    if (score >= 0 && score <= 100) {
                        scores.add(score);
                        System.out.println("Score added successfully!");
                    } else {
                        System.out.println("Invalid score! Please enter between 0 and 100.");
                    }
                    break;

                case 2:
                    System.out.println("\nAll Scores: " + scores);
                    break;

                case 3:
                    if (scores.isEmpty()) {
                        System.out.println("No scores available!");
                    } else {
                        int max = Collections.max(scores);
                        int min = Collections.min(scores);
                        double avg = 0;
                        for (int s : scores) {
                            avg += s;
                        }
                        avg /= scores.size();

                        System.out.println("\nScore Analysis:");
                        System.out.println("Highest Score: " + max);
                        System.out.println("Lowest Score: " + min);
                        System.out.printf("Average Score: %.2f\n", avg);
                    }
                    break;

                case 4:
                    System.out.println("Exiting");
                    sc.close();
                    return;

                default:
                    System.out.println("Invalid choice! Try again.");
            }
        }
    }
}
