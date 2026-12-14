import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    // name of the file we save students in
    static String fileName = "students.txt";

    // scanner for the keyboard, all methods can use it
    static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        System.out.println("txt File is here: "+ new File(fileName).getAbsolutePath());

        String prompt = """
            Choose one option:
            1. Show all students
            2. Add a student
            3. Delete a student
            4. Exit
            """;
        while (true) {
            System.out.println(prompt);

            // if user types letters and not a number, ask again
            if (!scanner.hasNextInt()) {
                System.out.println("Please type a number 1 to 4");
                scanner.nextLine();
                continue;
            }
            int num = scanner.nextInt();
            scanner.nextLine(); // eat the enter key

            if (num < 1 || num > 4) {
                System.out.println("Please type a number 1 to 4");
                continue;
            }
            if (num == 1) {
                // show all
                showAllStudents();
            } else if (num == 2) {
                // add student
                addStudent();
            } else if (num == 3) {
                // delete student
                deleteStudent();
            } else {
                System.out.println("Exit...");
                break;
            }
        }
        scanner.close();
    }

    // read the file and put all students in a list
    private static ArrayList<Student> loadStudents() {
        ArrayList<Student> list = new ArrayList<>();
        File file = new File(fileName);

        // if there is no file yet, there is no students, so give empty list
        if (!file.exists()) {
            return list;
        }

        try {
            Scanner reader = new Scanner(file);
            // read the file line by line
            while (reader.hasNextLine()) {
                String line = reader.nextLine();
                if (!line.isEmpty()) { // skip empty lines
                    list.add(Student.fromLine(line));
                }
            }
            reader.close();
        } catch (IOException e) {
            System.out.println("Can not read the file");
        }
        return list;
    }

    // write all students to the file again (old stuff in file get deleted)
    private static void saveStudents(ArrayList<Student> list) {
        try {
            FileWriter writer = new FileWriter(fileName); // no true here, so it write over the file
            for (Student s : list) {
                writer.write(s.toLine() + "\n");
            }
            writer.close();
        } catch (IOException e) {
            System.out.println("Can not write the file");
        }
    }

    private static void showAllStudents() {
        ArrayList<Student> list = loadStudents();
        if (list.isEmpty()) {
            System.out.println("No students yet");
            return;
        }
        System.out.println("All students:");
        for (Student s : list) {
            System.out.println(s);
        }
    }

    private static void addStudent() {
        System.out.print("Enter ID: ");
        int id = scanner.nextInt();
        scanner.nextLine(); // eat the enter key

        // check if this id is already used
        ArrayList<Student> list = loadStudents();
        for (Student s : list) {
            if (s.getId() == id) {
                System.out.println("This ID is already used");
                return;
            }
        }

        System.out.print("Enter name: ");
        String name = scanner.nextLine();
        // comma will break the file, so we dont allow it
        if (name.contains(",")) {
            System.out.println("Name can not have a comma");
            return;
        }

        System.out.print("Enter score: ");
        int score = scanner.nextInt();
        scanner.nextLine(); // eat the enter key

        Student student = new Student(id, name, score);

        try {
            FileWriter writer = new FileWriter(fileName, true); // true means add to the end of the file
            writer.write(student.toLine() + "\n");
            writer.close();
            System.out.println("Student added");
        } catch (IOException e) {
            System.out.println("Can not write the file");
        }
    }

    private static void deleteStudent() {
        System.out.print("Enter ID to delete: ");
        int id = scanner.nextInt();
        scanner.nextLine(); // eat the enter key

        ArrayList<Student> list = loadStudents();

        // find the student with this id
        Student found = null;
        for (Student s : list) {
            if (s.getId() == id) {
                found = s;
            }
        }

        if (found == null) {
            System.out.println("Student not found");
            return;
        }

        // we cant delete one line from a file, so we remove it from the list
        // and then write the whole list to the file again
        list.remove(found);
        saveStudents(list);
        System.out.println("Student deleted");
    }
}
