package algodat.oop;

/**
 * Utility service printing semester tuition bills using polymorphism on {@link Student}.
 */
public class FinanceDepartment {

    public void printBill(Student student) {
        System.out.println(student.getName() + " (" + student.getStudentId()
                + ") -> semester tuition fee: Rp " + student.calculateTuitionFee());
    }
}
