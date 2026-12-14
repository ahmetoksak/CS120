// this class is one student
public class Student {
    private int id;
    private String name;
    private int score;

    // make a new student
    public Student(int id, String name, int score) {
        this.id = id;
        this.name = name;
        this.score = score;
    }

    // get the id
    public int getId() {
        return id;
    }

    // make the student to one line for the file, like "1,John,80"
    public String toLine() {
        return id + "," + name + "," + score;
    }

    // take one line from the file and make a student from it
    public static Student fromLine(String line) {
        String[] parts = line.split(","); // cut the line where the commas are
        int id = Integer.parseInt(parts[0]);
        String name = parts[1];
        int score = Integer.parseInt(parts[2]);
        return new Student(id, name, score);
    }

    // this is how the student looks when we print it
    public String toString() {
        return "ID: " + id + "  Name: " + name + "  Score: " + score;
    }
}