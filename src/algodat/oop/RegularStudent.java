package algodat.oop;

/**
 * Regular student category with standard semester tuition fee (Rp 5,000,000).
 */
public class RegularStudent extends Student {

    public RegularStudent(String studentId, String name, String major, double gpa) {
        super(studentId, name, major, gpa);
    }

    @Override
    public long calculateTuitionFee() {
        return 5_000_000L;
    }
}
