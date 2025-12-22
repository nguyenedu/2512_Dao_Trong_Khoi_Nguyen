import java.util.Scanner;

public class Employee {
    String name;

    public Employee(String name){
        this.name = name;
    }

    public void calculateNetSalary(double grossSalary){
        if (grossSalary < 0) {
            System.out.println("Luong phai lon hon 0");
            return;
        }

        double taxRate;

        if(grossSalary > 20000000){
            taxRate = 0.2;
        }else if(grossSalary >= 10000000 && grossSalary <= 20000000) {
            taxRate = 0.1;
        }else {
            taxRate = 0;
        }

        double taxAmount;
        taxAmount = taxRate * grossSalary;

        double netSalary = grossSalary;
        netSalary -= taxAmount;
        System.out.println("=====Bang luong nhan vien=====");
        System.out.println("Luong nhan vien: " + name);
        System.out.println("Luong gop: " + grossSalary);
        System.out.println("Thue phai dong: " + taxAmount);
        System.out.println("Luong thuc nhan: " + netSalary);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Nhap ten nhan vien: ");
        String name = sc.nextLine();

        System.out.println("Nhap luong gop");
        double grossSalary = sc.nextDouble();

        Employee emp = new Employee(name);
        emp.calculateNetSalary(grossSalary);
    }
}
