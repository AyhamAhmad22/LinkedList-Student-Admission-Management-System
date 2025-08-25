package proj1;

public class Student {
    private String studentID;
    private String studentName;
    private double tawjihiGrade;
    private double placementTestGrade;
    private String chosenMajor;
    private double admissionMark;


    public Student() {
    }


    public Student(String studentID, String studentName, double tawjihiGrade, double placementTestGrade, String chosenMajor, double admissionMark) {
        this.studentID = studentID;
        this.studentName = studentName;
        this.tawjihiGrade = tawjihiGrade;
        this.placementTestGrade = placementTestGrade;
        this.chosenMajor = chosenMajor;
        this.admissionMark = admissionMark;
    }

    public double getAdmissionMark() {
        return admissionMark;
    }

    public void setAdmissionMark(double admissionMark) {
        this.admissionMark = admissionMark;
    }

    public String getStudentID() {
        return studentID;
    }

    public void setStudentID(String studentID) {
        this.studentID = studentID;
    }

    public String getStudentName() {
        return studentName;
    }

    public void setStudentName(String studentName) {
        this.studentName = studentName;
    }

    public double getTawjihiGrade() {
        return tawjihiGrade;
    }

    public void setTawjihiGrade(double tawjihiGrade) {
        this.tawjihiGrade = tawjihiGrade;
    }

    public double getPlacementTestGrade() {
        return placementTestGrade;
    }

    public void setPlacementTestGrade(double placementTestGrade) {
        this.placementTestGrade = placementTestGrade;
    }

    public String getChosenMajor() {
        return chosenMajor;
    }

    public void setChosenMajor(String chosenMajor) {
        this.chosenMajor = chosenMajor;
    }

    @Override
    public String toString() {
        return studentID +
                "\\|" + studentName +
                "\\|" + tawjihiGrade +
                "\\|" + placementTestGrade +
                "\\|" + chosenMajor +
                "\\|" + admissionMark;
    }
    public String toStringPrint() {
        return studentID +
                '|' + studentName +
                '|' + tawjihiGrade +
                '|' + placementTestGrade +
                '|' + chosenMajor ;
    }
}
