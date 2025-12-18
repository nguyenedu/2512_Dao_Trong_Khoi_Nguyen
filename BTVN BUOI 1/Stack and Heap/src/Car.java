public class Car {
    String model;
    double price;

    public Car(String model, double price) {
        this.model = model;
        this.price = price;
    }

    public void hienThiThongTin() {
        System.out.println(model + " " + price);
    }

    public static void main(String[] args) {
        Car car1 = new Car("VinFast VF8", 1000000000);
        Car car2 = new Car("Toyota Vios", 500000000);
        car1 = car2;
        car1.model = "Mazda 3";

        car2.hienThiThongTin();

    }
}
/*
1. Sau lệnh "car1 = car2" thì car1 không trỏ đến object vinfast nữa mà car1 và car2 cùng trỏ đến 1 object là Toyota Vios
trong Heap khi "car1.model = "Mazda 3" thif thực chất đang thay đổi object mà cả car1 và cả car2 đều đang hướng đến là
trở đến "Mazda 3" do đó mà lúc này model của car2 cũng sẽ là Mazda 3
2.Ban đầu (sau khi tạo car1 và car2):
Stack: Biến car1 lưu tại địa chỉ x, biến car2 lưu tại địa chỉ y
Heap: Có 2 object độc lập - object VinFast tại x và object Toyota tại y

Sau khi thực hiện car1 = car2:
Stack: Biến car1 thay đổi, giờ cũng lưu địa chỉ y (giống car2)
Heap: Object VinFast tại x không còn biến nào tham chiếu. Object Toyota tại y có 2 tham chiếu từ car1 và car2

Kết quả:
car1 và car2 cùng trỏ đến một object duy nhất trong Heap
Thay đổi thuộc tính qua car1 sẽ ảnh hưởng đến car2 vì chúng cùng tham chiếu đến object Toyota
Do đó khi car1.model = "Mazda 3", thì car2.model cũng thành "Mazda 3"

3.ban đầu đối tượng "Vinfast " được tạo ở trong Heap và tham chiếu bởi car1
sau lệnh car1 = car2 thì car1 không còn tham chiếu đến Vinfast nữa mà về cùng 1 địa chỉ tham chiếu với car2
lúc này Vinfast không được biến nào tham chiếu đến nên sẽ được giải phóng khỏi bộ nhớ
 */
