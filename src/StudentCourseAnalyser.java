import java.util.*;

public class StudentCourseAnalyser {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        ArrayList<String> students = new ArrayList<>();
        HashSet<String> courses = new HashSet<>();
        HashMap<String, HashMap<String, Integer>> studentScores = new HashMap<>();

        while (true) {
            System.out.println("Student Course Analyzer");
            System.out.println("1. Add Student");
            System.out.println("2. Add Course");
            System.out.println("3. Add Student Score for a Course");
            System.out.println("4. View All Students and Their Scores");
            System.out.println("5. Analyze a Student’s Performance");
            System.out.println("6. Exit");
            System.out.print("Enter your choice: ");
            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1:
                    System.out.print("Enter student name: ");
                    String student = sc.nextLine();
                    if (!students.contains(student)) {
                        students.add(student);
                        studentScores.put(student, new HashMap<>());
                        System.out.println("Student added successfully!");
                    } else {
                        System.out.println("Student already exists!");
                    }
                    break;

                case 2:
                    System.out.print("Enter course name: ");
                    String course = sc.nextLine();
                    if (courses.add(course)) {
                        System.out.println("Course added successfully!");
                    } else {
                        System.out.println("Course already exists!");
                    }
                    break;

                case 3:
                    System.out.print("Enter student name: ");
                    String sName = sc.nextLine();
                    if (!students.contains(sName)) {
                        System.out.println("Student not found!");
                        break;
                    }

                    System.out.print("Enter course name: ");
                    String cName = sc.nextLine();
                    if (!courses.contains(cName)) {
                        System.out.println("Course not found!");
                        break;
                    }

                    System.out.print("Enter score: ");
                    int score = sc.nextInt();

                    if (score < 0 || score > 100) {
                        System.out.println("Invalid score it Must be between 0 and 100.");
                        break;
                    }

                    studentScores.get(sName).put(cName, score);
                    System.out.println("Score added successfully!");
                    break;

                case 4:
                    System.out.println("All Students and Their Scores");
                    for (String s : students) {
                        System.out.println(s + " : " + studentScores.get(s));
                    }
                    break;

                case 5:
                    System.out.print("Enter student name: ");
                    String name = sc.nextLine();

                    if (!studentScores.containsKey(name) || studentScores.get(name).isEmpty()) {
                        System.out.println("No records found for this student!");
                        break;
                    }

                    HashMap<String, Integer> scores = studentScores.get(name);
                    Collection<Integer> values = scores.values();

                    int max = Collections.max(values);
                    int min = Collections.min(values);
                    double avg = values.stream().mapToInt(Integer::intValue).average().orElse(0.0);

                    System.out.println("Performance for " + name + ":");
                    System.out.println("Courses: " + scores);
                    System.out.println("Highest Score: " + max);
                    System.out.println("Lowest Score: " + min);
                    System.out.printf("Average Score: %.2f", avg);
                    break;

                case 6:
                    System.out.println("Exited");
                    sc.close();
                    return;

                default:
                    System.out.println("Invalid choice! Try again.");
            }
        }
    }
}
