import java.util.Scanner;

public class Student {
    String maSinhVien;
    String tenSinhVien;
    float diemToan;
    float diemVan;

    public void nhapThongTin (){
        Scanner sc = new Scanner(System.in);
        System.out.print("Nhap Ma Sinh Vien: ");
        this.maSinhVien = sc.nextLine();
        System.out.print("Nhap Ten Sinh Vien: ");
        this.tenSinhVien = sc.nextLine();
        System.out.print("Nhap Diem Toan: ");
        this.diemToan = sc.nextFloat();
        System.out.print("Nhap Diem Van: ");
        this.diemVan = sc.nextFloat();
    }

    public float tinhDiemTrungBinh(){
        return (diemToan + diemVan) / 2;
    }

    public void xepLoai(){
        float dtb = tinhDiemTrungBinh();
        String loai;
        if(dtb >= 8.0){
            loai = "Gioi";
        }else if(dtb >= 6.5) {
            loai = "Kha";
        }else{
            loai = "Trung Binh";
        }
        System.out.println("Xep loai: " + loai);
    }

    public void hienThiThongTin(){
        System.out.println("============================================");
        System.out.println("Ma Sinh Vien: " + maSinhVien);
        System.out.println("Ten Sinh Vien: " + tenSinhVien);
        System.out.println("Diem Toan: " + diemToan);
        System.out.println("Diem Van: " + diemVan);
        System.out.println("Diem Trung Binh: " + tinhDiemTrungBinh());
        xepLoai();
        System.out.println("=============================================");
    }


    public static void main(String[]args){
        Student sv1 = new Student();
        Student sv2 = new Student();
        System.out.println("Nhap thong tin sinh vien 1: ");
        sv1.nhapThongTin();
        System.out.println("Nhap thong tin sinh vien 2: ");
        sv2.nhapThongTin();

        System.out.println("Thong tin cua sinh vien co diem trung binh cao hon la: ");
        if(sv1.tinhDiemTrungBinh() > sv2.tinhDiemTrungBinh()){
            sv1.hienThiThongTin();
        } else if (sv1.tinhDiemTrungBinh() < sv1.tinhDiemTrungBinh()) {
            sv2.hienThiThongTin();
        }else {
            sv1.hienThiThongTin();
            sv2.hienThiThongTin();
        }
    }
}
