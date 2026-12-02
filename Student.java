public class Student {
    private final String name;
    private final String registerNumber;
    private final String department;
    private final String semester;
    private final int[] marks;

    public Student(String name, String registerNumber, String department, String semester, int[] marks) {
        if (marks == null) {
            throw new IllegalArgumentException("Marks cannot be null.");
        }

        this.name = name;
        this.registerNumber = registerNumber;
        this.department = department;
        this.semester = semester;
        this.marks = marks.clone();
    }

    public String getName() {
        return name;
    }

    public String getRegisterNumber() {
        return registerNumber;
    }

    public String getDepartment() {
        return department;
    }

    public String getSemester() {
        return semester;
    }

    public int[] getMarks() {
        return marks.clone();
    }
}
