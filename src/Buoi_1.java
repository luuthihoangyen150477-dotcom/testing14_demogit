import java.util.Scanner;
public class Buoi_1 {

    //comment code: ctrl + /
    //snippet code: gõ code nhanh
    //main + tab/enter: tạo hàm main nhanh
    public static void main(String[] args){
        //1.lệnh xuất dữ liệu / in dữ liệu
        //print: in dữ liệu trên cùng một dòng
        //println: in dữ liệu trên một dòng, sau đó xuống dòng mới
        System.out.print("Hello testing 14");
        System.out.print("Hello Hoàng Yến");
System.out.println("Hello ne");
System.out.println("Hello Yen");
        //sout + tab/enter: tạo lệnh System.out.println nhanh
        System.out.println("lẹuleu");

        //2.biến: là một khu vực để lưu trữ dữ liệu trên bộ nhớ
        //cú pháp: <kiểu dữ liệu> <tên biến> = <giá trị>
        //chuỗi: String
        //số: int (số nguyên), float (số thập phân), double (số thập phân)
        //float: 7-8 số sau dấu phẩy, double: 15-16 số sau dấu phẩy
        //boolen: true/false

        //tạo ra biến tên là name
        String name = "Hoàng Yến";
        //tạo ra biến tên là họ tên
        String hoTen = "Hoàng Yến";
        String diaChi = "Hà Nội";
        int tuoi = 18;
        System.out.println(hoTen);
        System.out.println(hoTen);
        System.out.println(hoTen);

        Boolean isStudent = true;
        Boolean isLogin = false;
        System.out.println("Họ và tên: " + hoTen);

//        //3. scanner: dùng để nhận dữ liệu từ nguời dùng
//        Scanner sc = new Scanner(System.in);
//        System.out.println("Nhập họ và tên: ");
//        String fullName = sc.nextLine(); //nhận dữ liệu dạng chuỗi
//        System.out.println("Họ và tên: " + fullName);
//
//        //ví dụ: nhập và in thông tin học sinh bao gồm họ tên, tuổi, trường, lớp
//        System.out.println("Nhập họ tên học sinh: ");
//        String studentName = sc.nextLine();
//        System.out.println("Nhập tuổi học sinh: ");
//        int studentAge = sc.nextInt(); //kiểu dữ liệu là int (số)
//        sc.nextLine(); // xóa dòng dành cho trường hợp gọi khác kiểu dữ liệu
//        System.out.println("Nhập trường học sinh: ");
//        String studentSchool = sc.nextLine();
//        System.out.println("Lớp học sinh: ");
//        String studentClass = sc.nextLine();
//        System.out.println("Họ và tên học sinh" + studentName);
//        System.out.println("Tuổi của học sinh" + studentAge);
//        System.out.println("Trường của học sinh" + studentSchool);
//        System.out.println("Lớp của học sinh" + studentClass);
//        //họ và tên: hoTen, tuổi: age,..(ngắn gọn)
//        System.out.println("Họ và tên học sinh" + studentName + ", tuổi: " + studentAge);

        //4. toán tử
        //4. toán tử số hoc + - * / %
        int soA = 5;
        int soB = 10;
        int tinhTong = soA + soB;
        int tinhHieu = soB - soA;
        int tinhTich = soA * soB;
        int tinhThuong = soA / soB;
        // %: chia lấy dư
        int tinhDu = soA % soB;
        System.out.println("Tổng: " + tinhTong + ", Hiệu: " + tinhHieu + ", Tich: " + tinhTich + ", Tích: " + tinhThuong + ", Dư: " + tinhDu);
        //4.2 toán tử so sánh
        //so sanh ==
        Boolean kq1 = soA == soB; // true hoặc false
        System.out.println(kq1);
        // so sanh khac !=
        Boolean kq2 = soA != soB; // true
        System.out.println("kq2: " + kq2);

        // so sanh lớn hơn, bé hơn, lớn hơn bằng, bé hơn bằng
        Boolean kq3 = soA > soB;
        Boolean kq4 = soA >= soB;
        System.out.println("kqu3: " +  kq3 + ", kq4: " + kq4);

        String a ="Hello";
        String b ="Hello";
        System.out.println(System.identityHashCode(a));
        System.out.println(System.identityHashCode(b));
        String c = new String("Hello");
        System.out.println(System.identityHashCode(c));
        Boolean kq5 = a == b; // true
        Boolean kq6 = b.equals(c); //?? true
        Boolean kq7 = c == b; // false
        System.out.println(kq6);
        // để so sánh được string c với b thì không sử dụng ==, mà sử dụng equal: để so sánh giá trị nội dung






    }

}
