import java.io.*;
import java.util.*;

class Student {
    int rollNo;
    String name;

    Student(int rollNo, String name) {
        this.rollNo = rollNo;
        this.name = name;
    }

    void display() {
        System.out.println("Roll No: " + rollNo + ", Name: " + name);
    }

    String FileSave() {
        return "Roll No: " + rollNo + " | Name: " + name;
    }
}

public class StudentManagementSimple {

    private static final String FILE_NAME = "C:\\Users\\AniketSharma\\Desktop\\stud\\student.txt";
    private static final String LOG_FILE = "C:\\Users\\AniketSharma\\Desktop\\stud\\student_log.txt";

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<Student> students = loadData();
        System.out.println("Loaded " + students.size() + " students from file.");

        while (true) {
            System.out.println("\nSTUDENT MANAGEMENT");
            System.out.println("1. Add Student");
            System.out.println("2. Display All Students");
            System.out.println("3. Search by Roll No");
            System.out.println("4. Remove Student");
            System.out.println("5. Exit (Save & Quit)");
            System.out.print("Enter your choice: ");
            int choice = sc.nextInt();
            sc.nextLine();

            if (choice == 1) {
                System.out.print("Enter Roll No: ");
                int roll = sc.nextInt();
                sc.nextLine();
                System.out.print("Enter Name: ");
                String name = sc.nextLine();

                students.add(new Student(roll, name));
                AppendLog("Added: RollNo-" + roll + " Name: " + name);
                System.out.println("Student added!");

            } else if (choice == 2) {
                System.out.println("\nStudent List");
                if (students.isEmpty()) {
                    System.out.println("No students found.");
                } else {
                    for (Student s : students) {
                        s.display();
                    }
                }

            } else if (choice == 3) {
                System.out.print("Enter Roll No to search: ");
                int roll = sc.nextInt();
                boolean found = false;
                for (Student s : students) {
                    if (s.rollNo == roll) {
                        System.out.println("Found:");
                        s.display();
                        found = true;
                        break;
                    }
                }
                if (!found)
                    System.out.println("Student not found.");

            } else if (choice == 4) {
                System.out.print("Enter Roll No to remove: ");
                int roll = sc.nextInt();
                Student toRemove = null;
                for (Student s : students) {
                    if (s.rollNo == roll) {
                        toRemove = s;
                        break;
                    }
                }
                if (toRemove != null) {
                    students.remove(toRemove);
                    AppendLog("Removed: RollNo-" + toRemove.rollNo + " Name: " + toRemove.name);
                    System.out.println("Student removed.");
                } else {
                    System.out.println("Student not found.");
                }

            } else if (choice == 5) {
                SaveData(students);
                System.out.println("Data saved to Desktop!");
                System.out.println("Exiting...");
                break;
            } else {
                System.out.println("Invalid choice!");
            }
        }
        sc.close();
    }

    private static void SaveData(ArrayList<Student> students) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(FILE_NAME))) {
            for (Student s : students) {
                writer.write(s.FileSave());
                writer.newLine();
            }
        } catch (IOException e) {
            System.out.println(" Error saving the file: " + e.getMessage());
        }
    }

    private static ArrayList<Student> loadData() {
        ArrayList<Student> students = new ArrayList<>();
        try (Scanner fileReader = new Scanner(new File(FILE_NAME))) {
            while (fileReader.hasNextLine()) {
                String line = fileReader.nextLine().trim();
                if (!line.isEmpty()) {
                    String[] parts = line.split("\\|");
                    if (parts.length == 2) {
                        String rollPart = parts[0].replace("Roll No:", "").trim();
                        String namePart = parts[1].replace("Name:", "").trim();
                        int rollNo = Integer.parseInt(rollPart);
                        students.add(new Student(rollNo, namePart));
                    }
                }
            }
            System.out.println("Data loaded successfully from file!");
        } catch (FileNotFoundException e) {
            System.out.println("No previous data found, starting fresh.");
        }
        return students;
    }

    private static void AppendLog(String logText) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(LOG_FILE, true))) {
            String time = new Date().toString();
            writer.write(time + " | " + logText);
            writer.newLine();
        } catch (IOException e) {
            System.out.println("⚠Error writing log: " + e.getMessage());
        }
    }
}
