package algodat.oop;

import java.util.Objects;

/**
 * Abstract base class representing a university student, preserved from the original repository.
 */
public abstract class Student implements Comparable<Student> {
    private final String studentId;
    private final String name;
    private final String major;
    private final double gpa;

    protected Student(String studentId, String name, String major, double gpa) {
        this.studentId = Objects.requireNonNull(studentId, "studentId cannot be null");
        this.name = Objects.requireNonNull(name, "name cannot be null");
        this.major = Objects.requireNonNull(major, "major cannot be null");
        this.gpa = gpa;
    }

    public String getStudentId() {
        return studentId;
    }

    public String getName() {
        return name;
    }

    public String getMajor() {
        return major;
    }

    public double getGpa() {
        return gpa;
    }

    /** Returns the semester tuition fee for this student category in IDR (Rp). */
    public abstract long calculateTuitionFee();

    @Override
    public int compareTo(Student other) {
        return this.studentId.compareTo(other.studentId);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof Student other)) {
            return false;
        }
        return studentId.equals(other.studentId);
    }

    @Override
    public int hashCode() {
        return studentId.hashCode();
    }

    @Override
    public String toString() {
        return getClass().getSimpleName() + ": " + studentId + " - " + name
                + " (" + major + ", GPA " + String.format("%.2f", gpa) + ")";
    }
}
