package bai_tap;
import java.util.Scanner;
public class bai_tap_buoi1 {
    public static void main(String[] args) {
         //bài 1: tính điểm trung bình của học sinh, cho phép nhập vào họ tên
        //điểm toán, lý, hóa. Sau đó in ra thông tin của học sinh đó
        //sử dụng scanner, tính toán, system.ọut.println để in thông tin
//        Scanner sc = new Scanner(System.in);
//        System.out.println("Nhập họ và tên: ");
//        String studentName = sc.nextLine();
//        System.out.println("Họ và tên: " + studentName);
//        System.out.println("Nhập điểm toán: ");
//        int diemToan  = sc.nextInt();
//        sc.nextLine();
//        System.out.println("Nhập điểm Lý: ");
//        int diemLy = sc.nextInt();
//        System.out.println("Nhập điểm Hóa: ");
//        int diemHoa = sc.nextInt();
//        double diemTrungbinh = (diemToan + diemLy + diemHoa) / 3;
//        System.out.println("Họ và tên học sinh: " + studentName);
//        System.out.println("Nhập điểm toán: " + diemToan);
//        System.out.println("Nhập điểm lý: " + diemLy);
//        System.out.println("Nhập điểm Hóa: " + diemHoa);
//        System.out.println("Nhập điểm trung bình: " + diemTrungbinh);

         //bài 2: tính lương nhân viên, cho phép nhập họ vào họ tên, lương cơ bản, số ngày làm việc.
        //Sau đó in ra thông tin của nhân viên đó
//        Scanner scanner = new Scanner(System.in);
//        System.out.print("Nhập họ tên nhân viên: ");
//        String hoTen = scanner.nextLine();
//        System.out.print("Nhập lương cơ bản (1 ngày): ");
//        double luongCoBan = scanner.nextDouble();
//        System.out.print("Nhập số ngày làm việc: ");
//        int soNgayLam = scanner.nextInt();
//        double tongLuong = luongCoBan * soNgayLam;
//        System.out.println("===== THÔNG TIN NHÂN VIÊN =====");
//        System.out.println("Họ tên: " + hoTen);
//        System.out.println("Lương 1 ngày: " + luongCoBan);
//        System.out.println("Số ngày làm việc: " + soNgayLam);
//        System.out.println("Tổng lương: " + tongLuong);

        // sử dụng mô hình IPO (Input: dữ liệu đầu vào - Process: sử lý logic để đạt được out put
        //                                   - Output: kết quả mong muốn)

        //bài 1:
        // input: họ tên, điểm toán, lý, hóa
        Scanner sc = new Scanner(System.in);
        System.out.println("Nhập họ tên học sinh");
        String hoTen = sc.nextLine(); // Lưu Thị Hoàng Yến,...
        System.out.println("Nhập điểm toán: "); // 8.5, 9.
        float diemToan = sc.nextFloat();
        System.out.println("Nhập điểm Lý: "); // 7.5, 8.0
        float diemLy = sc.nextFloat();
        System.out.println("Nhập điểm Hóa: "); // 6.5, 7.0
        float diemHoa = sc.nextFloat();

        //process: tính điểm trung bình
        float diemTrungBinh = (diemToan + diemLy + diemHoa) / 3;


        //output: in ra những thông tin của học sinh: tên, toán, lý, hóa, điểm trung bình(*)
        System.out.println("Họ tên học sinh: " + hoTen);
        System.out.println("Điểm toán: " + diemToan);
        System.out.println("Điểm lý: " + diemLy);
        System.out.println("Điểm hóa: " + diemHoa);
        System.out.println("Điểm trung bình: " + diemTrungBinh);

        //bài2 sửa:
        //input: họ tên, lương cơ bản, số ngày làm việc
        System.out.println("Nhập họ tên nhân viên: ");
        String fullName = sc.nextLine(); // xóa dòng
        sc.nextLine();
        System.out.println("Nhập lương cơ bản: ");
        float luongCoBan = sc.nextFloat();
        System.out.println("Nhập số ngày làm việc: ");
        double soNgayLamViec = sc.nextInt();
        //process: tính lương thực nhận của nhân viên
        double luongThucNhan = luongCoBan + soNgayLamViec;

        //output: in ra những thông tin của nhân viên: tên, lương cơ bản, số ngày làm việc, lương thực nhận(*)
        System.out.println("Họ tên nhân viên: " + fullName);
        System.out.println("Lương cơ bản: " + luongCoBan);
        System.out.println("Số ngày làm việc: " + soNgayLamViec);
        System.out.println("Lương thực nhận: " + luongThucNhan);

    }
}
