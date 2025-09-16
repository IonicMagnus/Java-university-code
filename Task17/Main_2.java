public class Main_2 {
    public static void main(String[] args) {
        Student student = new Student("Alice Smith", 20, "789 Oak Ave", "S456");
        student.showDetails();

        student.updateStudentInfo("101 Pine Rd");
        student.showDetails();

        student.updateStudentInfo(21);
        student.showDetails();

        student.graduate();
        student.showDetails();
    }
}