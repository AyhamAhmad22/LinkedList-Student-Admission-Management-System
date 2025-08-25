package proj1;


public class Major {
    private String majorName;
    private double acceptanceGrade;
    private double tawjihiWeight;
    private double placementTestWeight;
    StudentSLL studentlist;
    int accepted, rejected;
    Major(){

    }


    public Major(String majorName, double acceptanceGrade, double tw, double pt) {
        this.majorName = majorName;
        this.acceptanceGrade = acceptanceGrade;
        this.tawjihiWeight =tw;
        this.placementTestWeight = pt;
        this.studentlist = new StudentSLL();
    }
    @Override
    public String toString() {
        return   majorName  +
                ",\\|" + acceptanceGrade +
                ",\\|" + tawjihiWeight +
                "\\|" + placementTestWeight ;
    }
    public String toStringPrint() {
        return   majorName  +
                '|' + acceptanceGrade +
                '|' + tawjihiWeight +
                '|' + placementTestWeight ;
    }
    public double calcAdmissionMark(Student s) {
        double tawjihiWeight = this.getTawjihiWeight();
        double placementWeight = this.getPlacementTestWeight();
        double res = (s.getTawjihiGrade() * tawjihiWeight) + (s.getPlacementTestGrade() * placementWeight);
        return res;
    }
    public boolean validated(Student s){
        double mark = this.calcAdmissionMark(s);
        if (mark >= this.acceptanceGrade) {
            accepted++;
            return true;
        } else {
            rejected++;
            return false;
        }

    }

    public StudentSLL getStudentlist() {
        return studentlist;
    }

    public void setStudentlist(StudentSLL studentlist) {
        this.studentlist = studentlist;
    }

    public String getMajorName() {
        return majorName;
    }

    public void setMajorName(String majorName) {
        this.majorName=majorName;
    }

    public double getAcceptanceGrade() {
        return acceptanceGrade;
    }

    public void setAcceptanceGrade(double acceptanceGrade) {
        this.acceptanceGrade=acceptanceGrade;
    }

    public double getTawjihiWeight() {
        return tawjihiWeight;
    }

    public void setTawjihiWeight(double tawjihiWeight) {
        this.tawjihiWeight=tawjihiWeight;
    }

    public double getPlacementTestWeight() {
        return placementTestWeight;
    }

    public void setPlacementTestWeight(double placementTestWeight) {
        this.placementTestWeight=placementTestWeight;
    }


}
