public class Computer {

    public static String BRAND;

    private String name;
    private int ram;

    public static int totalComputersCreated = 0;

    Computer() {
        this.name = "Default Computer";
        this.ram = 8;
        totalComputersCreated++;
    }

    public static void changeDeviceName(Computer computer, String newName) {
        System.out.println("Ten truoc khi doi: " + computer.name);
        computer.name = newName;
        System.out.println("Ten sau khi doi: " + computer.name);
    }

    public static void main(String[] args) {

        Computer computer1 = new Computer();
        computer1.exampleMethod();;
        Computer computer2 = new Computer();
        Computer.BRAND = "A";;
        System.out.println("=========================================================");
        changeDeviceName(computer1, "My Computer");
        System.out.println("Tong so may tinh da tao: " + Computer.totalComputersCreated);
    }

    public void exampleMethod() {
        int localVariable = 10;
        System.out.println("Giá trị của biến local: " + localVariable);
        System.out.println(this.name);
    }
}
/*
Tên của computer có thay đổi vì khi truyền đối tượng computer1 vào phương thức
changeDeviceName, cả computer1 và và tham số computer trong phương thức đều
chiếu đến cùng 1 điạ chỉ và nó làm thay đổi thuộc tính name của computer1
 */