public class Student {
    // Static attribute để tạo MSSV tự động tăng
    private static long nextId = 1;

    private final String id; // Sử dụng final vì ID không thay đổi sau khi tạo
    private String fullName;
    private int yearOfAdmission;
    private String major;
    private double gpa;

    // Constructor đầy đủ
    public Student(String fullName, int yearOfAdmission, String major, double gpa) {
        // Định dạng MSSV thành 8 chữ số, có số 0 ở đầu nếu cần
        this.id = String.format("%08d", nextId++);
        this.fullName = fullName;
        this.yearOfAdmission = yearOfAdmission;
        this.major = major;
        this.gpa = gpa;
    }

    // Getters
    public String getId() {
        return id;
    }

    public String getFullName() {
        return fullName;
    }

    public int getYearOfAdmission() {
        return yearOfAdmission;
    }

    public String getMajor() {
        return major;
    }

    public double getGpa() {
        return gpa;
    }

    // Setters (nếu cần thay đổi thông tin sau này)
    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    public void setYearOfAdmission(int yearOfAdmission) {
        this.yearOfAdmission = yearOfAdmission;
    }

    public void setMajor(String major) {
        this.major = major;
    }

    public void setGpa(double gpa) {
        this.gpa = gpa;
    }

    // Ghi đè phương thức toString() để hiển thị thông tin rõ ràng
    @Override
    public String toString() {
        return "Student Info {\n" +
                "  MSSV            : " + id + "\n" +
                "  Full Name       : " + fullName + "\n" +
                "  Year of Admission: " + yearOfAdmission + "\n" +
                "  Major           : " + major + "\n" +
                "  GPA             : " + String.format("%.2f", gpa) + "\n" +
                "}";
    }
}