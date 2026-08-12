package oops;

class StudentReport {
    int sId;
    String Name;
    int Total;
    int m1, m2, m3, m4, m5;
    float avg;
    String Grade;

    StudentReport(int sId, String Name, int m1, int m2, int m3, int m4, int m5) {
        this.sId = sId;
        this.Name = Name;
        this.m1 = m1;
        this.m2 = m2;
        this.m3 = m3;
        this.m4 = m4;
        this.m5 = m5;
        this.calculateResult();
    }

    void calculate(int m1, int m2, int m3, int m4, int m5) {
        avg = (m1 + m2 + m3 + m4 + m5) / 5.0f;
    }

    void getDetails() {
        System.out.println(this.sId + "," + this.Name + "," + this.avg+","+this.Grade+","+this.Total);
    }

    void calculateResult() {
        Total = m1 + m2 + m3 + m4 + m5;
        avg = Total / 5.0f;

        if (avg >= 90) {
            Grade = "O";
        } 
        else if (avg > 75) {
            Grade = "A+";
        } 
        else if (avg > 40) {
            Grade = "A";
        } 
        else {
            Grade = "F";
        }
    }
}

public class StudentReportCard {

    public static void main(String[] args) {

        StudentReport s1 = new StudentReport(101, "Rahul", 44, 50, 60, 70, 80);
        StudentReport s2 = new StudentReport(11, "lal", 45, 60, 60, 100, 80);
        StudentReport s3 = new StudentReport(100, "Ral", 14, 90, 07, 70, 80);

        s1.calculateResult();
        s1.Grade="A+++";
        s1.getDetails();
        
        

        
    }
}

