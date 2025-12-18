import java.util.Scanner;

public class Account {
    String name;
    String accountNumber;
    int balance;

    public Account(String name, String accountNumber) {
        this.name = name;
        this.accountNumber = accountNumber;
        this.balance = 0;
    }

    public Account (String name, String accountNumber, int balance) {
        this.name = name;
        this.accountNumber = accountNumber;
        this.balance = balance;
    }

    public Account() {
    }
    public void deposit(int amount) {
        if (amount < 0) {
            System.out.println("So tien nap phai > 0");
            return;
        }
        balance += amount;
        System.out.println("Nap thanh cong. So du moi: " + balance);
    }


    public void withdraw(int amount) {
        if (amount < 0) {
            System.out.println("So tien rut phai > 0");
            return;
        }
        if (amount > balance) {
            System.out.println("So du khong du");
        } else if (amount < balance) {
            balance -= amount;
            System.out.println("So du moi la " + balance);
        }
    }

    public void displayInfo() {
        System.out.println("Name: " + name);
        System.out.println("Account Number: " + accountNumber);
        System.out.println("Balance: " + balance);
    }

    public void nhapThongTinKhachHang() {
        Scanner sc = new Scanner(System.in);
        System.out.println("Nhap ten cua khach hang: ");
        this.name = sc.nextLine();
        System.out.println("Nhap so tai khoan cua khach hang: ");
        this.accountNumber = sc.nextLine();
        System.out.println("Nhap so du: ");
        this.balance = sc.nextInt();
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        Account ac = new Account();

        System.out.println("====================================");
        System.out.println("Nhap thong tin cua khach hang");
        ac.nhapThongTinKhachHang();

        int choice;
        System.out.println("======MENU======");
        System.out.println("1. Nap tien");
        System.out.println("2. Rut tien");
        System.out.println("3. Hien thi thong tin");
        System.out.println("4. Thoat ");
        System.out.println("Lua chon: ");

        choice = sc.nextInt();

        switch (choice) {
            case 1:
                System.out.println("Nhap so tien can nap: ");
                int amountDeposit = sc.nextInt();
                ac.deposit(amountDeposit);
                break;
            case 2:
                System.out.println("Nhap so tien can rut: ");
                int amountWithdraw = sc.nextInt();
                ac.withdraw(amountWithdraw);
                break;
            case 3:
                System.out.println("Thong tin cua khach hang: ");
                ac.displayInfo();
                break;
            case 4:
                System.out.println("Exit");
                break;
            default:
                System.out.println("Lua chon cua ban khong hop le");
                break;
        }
    }
}