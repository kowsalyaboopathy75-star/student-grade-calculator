public class GradeCalculator {
    public static final int SUBJECT_COUNT = 5;
    public static final int MAX_MARK = 100;
    public static final int PASS_MARK = 40;

    public Result calculate(Student student) {
        if (student == null) {
            throw new IllegalArgumentException("Student details are required.");
        }

        int[] marks = student.getMarks();
        if (marks.length != SUBJECT_COUNT) {
            throw new IllegalArgumentException("Exactly five subject marks are required.");
        }

        int total = 0;
        boolean passedEverySubject = true;
        for (int mark : marks) {
            if (mark < 0 || mark > MAX_MARK) {
                throw new IllegalArgumentException("Each mark must be between 0 and 100.");
            }
            total += mark;
            if (mark < PASS_MARK) {
                passedEverySubject = false;
            }
        }

        double average = total / (double) SUBJECT_COUNT;
        String grade = getGrade(average);
        return new Result(total, average, grade, passedEverySubject);
    }

    private String getGrade(double average) {
        if (average >= 90) {
            return "A+";
        } else if (average >= 80) {
            return "A";
        } else if (average >= 70) {
            return "B";
        } else if (average >= 60) {
            return "C";
        } else if (average >= 50) {
            return "D";
        } else if (average >= PASS_MARK) {
            return "E";
        }
        return "F";
    }

    public static class Result {
        private final int total;
        private final double average;
        private final String grade;
        private final boolean passed;

        private Result(int total, double average, String grade, boolean passed) {
            this.total = total;
            this.average = average;
            this.grade = grade;
            this.passed = passed;
        }

        public int getTotal() {
            return total;
        }

        public double getAverage() {
            return average;
        }

        public double getPercentage() {
            return average;
        }

        public String getGrade() {
            return grade;
        }

        public boolean hasPassed() {
            return passed;
        }
    }
}
