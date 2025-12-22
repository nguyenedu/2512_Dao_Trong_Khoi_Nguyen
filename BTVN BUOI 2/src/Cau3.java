import java.util.Scanner;

public class Cau3 {
    int ram;
    boolean hasSSD;

    public Cau3() {}

    public void nhapCau3() {
        Scanner sc = new Scanner(System.in);
        System.out.println("Nhap ram");
        this.ram = sc.nextInt();
        System.out.println("Co SSD khong (true/false)");
        this.hasSSD = sc.nextBoolean();
    }


    public static void main(String[] args) {
        Cau3 cau3 = new Cau3();
        cau3.nhapCau3();
        System.out.println("Ram: " + cau3.ram);
        System.out.println("Co SSD: " + cau3.hasSSD);

        if (cau3.ram >=16 && cau3.hasSSD){
            System.out.println("Loai VIP");
        }else if (cau3.ram >= 8 && cau3.hasSSD){
            System.out.println("Loai Kha");
        }else if (cau3.ram >= 8 && !cau3.hasSSD){
            System.out.println("Loai TB");
        }else{
            System.out.println("Loai Yeu");
        }
    }
}
