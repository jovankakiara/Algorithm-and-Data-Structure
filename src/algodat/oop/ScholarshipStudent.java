package algodat.oop;

/**
 * Scholarship student category with waived semester tuition fee (Rp 0).
 */
public class ScholarshipStudent extends Student {

    public ScholarshipStudent(String studentId, String name, String major, double gpa) {
        super(studentId, name, major, gpa);
    }

    @Override
    public long calculateTuitionFee() {
        return 0L;
    }
}
