package algodat.oop;

/**
 * Transfer student category with transfer semester tuition fee (Rp 6,000,000).
 */
public class TransferStudent extends Student {

    public TransferStudent(String studentId, String name, String major, double gpa) {
        super(studentId, name, major, gpa);
    }

    @Override
    public long calculateTuitionFee() {
        return 6_000_000L;
    }
}
