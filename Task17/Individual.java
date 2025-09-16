interface AcademicAbility {
    void graduate();
}

public class Individual {
    String fullName;
    int years;
    String location;

    public Individual(String fullName, int years, String location) {
        System.out.println("Individual constructor");
        this.fullName = fullName;
        this.years = years;
        this.location = location;
    }

    public void showDetails() {
        System.out.println("Full Name: " + fullName);
        System.out.println("Years: " + years);
        System.out.println("Location: " + location);
    }
}

class Student extends Individual implements AcademicAbility{
    private String studentID;

    public Student(String fullName, int years, String location, String studentID){
        super(fullName, years, location);
        this.studentID = studentID;
    }

    public void updateStudentInfo(String new_location){
        this.location = new_location;
    }

    public void updateStudentInfo(int new_years){
        this.years = new_years;
    }

    @Override
    public void graduate(){
        System.out.println("Student " + studentID + " has graduated!");
        this.location = "Graduated";
    }

}