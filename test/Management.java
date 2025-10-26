public class Management {

    /**
     * Hiển thị thông tin của tất cả sinh viên trong một mảng.
     * @param students Mảng các đối tượng Student.
     */
    public static void displayAllStudents(Student[] students) {
        for (Student stu : students) {
            if (stu != null) {
                System.out.println(stu.toString());
                System.out.println("------------------------------------");
            }
        }
    }

    /**
     * Tính GPA trung bình của một số lượng sinh viên bất kỳ.
     * @param students Danh sách các đối tượng Student (sử dụng varargs).
     * @return GPA trung bình.
     */
    public static double calculateAverageGpa(Student... students) {
        if (students == null || students.length == 0) {
            return 0.0;
        }

        double totalGpa = 0;
        for (Student stu : students) {
            totalGpa += stu.getGpa();
        }

        return totalGpa / students.length;
    }

    /**
     * Sắp xếp một mảng sinh viên theo GPA tăng dần bằng thuật toán Bubble Sort.
     * @param students Mảng sinh viên cần sắp xếp.
     */
    public static void bubbleSortByGpa(Student[] students) {
        int n = students.length;
        for (int i = 0; i < n - 1; i++) {
            for (int j = 0; j < n - i - 1; j++) {
                if (students[j].getGpa() > students[j + 1].getGpa()) {
                    // Đây là cách swap ĐÚNG
                    swap(students, j, j + 1);
                }
            }
        }
    }

    /**
     * Phương thức swap KHÔNG hoạt động như mong đợi.
     * Nó chỉ hoán đổi các bản sao của tham chiếu, không phải các đối tượng trong mảng gốc.
     * @param s1 Sinh viên thứ nhất.
     * @param s2 Sinh viên thứ hai.
     */
    public static void attemptToSwapObjects(Student s1, Student s2) {
        Student temp = s1;
        s1 = s2;
        s2 = temp;
    }

    /**
     * Phương thức swap hoạt động ĐÚNG bằng cách thao tác trực tiếp trên mảng.
     * Nó hoán đổi vị trí của các phần tử tại hai chỉ số cho trước.
     * @param students Mảng chứa các sinh viên.
     * @param index1 Chỉ số của phần tử thứ nhất.
     * @param index2 Chỉ số của phần tử thứ hai.
     */
    private static void swap(Student[] students, int index1, int index2) {
        Student temp = students[index1];
        students[index1] = students[index2];
        students[index2] = temp;
    }
}