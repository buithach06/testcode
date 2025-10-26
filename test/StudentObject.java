public class StudentObject {
    public static void main(String[] args) {
        // 1. Tạo một mảng để quản lý sinh viên
        Student[] studentList = new Student[5];

        // 2. Tạo các đối tượng Student và thêm vào mảng
        // MSSV sẽ được tự động tạo từ "00000001"
        studentList[0] = new Student("Bui Thanh Thach", 2022, "An toan thong tin", 3.6);
        studentList[1] = new Student("Vu Minh Thang", 2021, "Cong nghe thong tin", 3.2);
        studentList[2] = new Student("Nguyen Van An", 2023, "Khoa hoc may tinh", 3.9);
        studentList[3] = new Student("Le Thi Binh", 2022, "Quan tri kinh doanh", 2.8);
        studentList[4] = new Student("Tran Hoai Nam", 2021, "Ky thuat phan mem", 3.5);

        // 3. Hiển thị thông tin tất cả sinh viên ban đầu
        System.out.println("============== DANH SACH SINH VIEN BAN DAU ==============");
        Management.displayAllStudents(studentList);

        // 4. Tính và hiển thị GPA trung bình
        System.out.println("============== TINH GPA TRUNG BINH ==============");
        double avgGpa = Management.calculateAverageGpa(studentList);
        System.out.printf("GPA Trung Binh cua tat ca sinh vien la: %.2f\n\n", avgGpa);

        // 5. Thử nghiệm phương thức swap() KHÔNG ĐÚNG
        System.out.println("============== THU NGHIEM SWAP SAI ==============");
        System.out.println("Truoc khi goi attemptToSwapObjects(): ");
        System.out.println("SV 1: " + studentList[0].getFullName());
        System.out.println("SV 2: " + studentList[1].getFullName());

        // Gọi phương thức swap sai
        Management.attemptToSwapObjects(studentList[0], studentList[1]);

        System.out.println("\nSau khi goi attemptToSwapObjects(): ");
        System.out.println("SV 1: " + studentList[0].getFullName());
        System.out.println("SV 2: " + studentList[1].getFullName());
        System.out.println("--> KET QUA: Khong co gi thay doi trong mang goc!\n");


        // 6. Sắp xếp danh sách theo GPA và hiển thị kết quả
        System.out.println("============== SAP XEP THEO GPA (Bubble Sort) ==============");
        Management.bubbleSortByGpa(studentList);
        System.out.println("Danh sach sinh vien sau khi sap xep theo GPA tang dan:");
        Management.displayAllStudents(studentList);
    }
}