import java.util.Scanner;

public class baitap {
    public static void main(String[] args) {
        System.out.println("Hello world");
        System.out.println("Tên tôi là Hậu , tôi 35 tuổi , hiện dang học It , Quê ở Đồng Nai ");
        Scanner scanner = new Scanner(System.in) ;
        System.out.print("Nhập bán kính hình tròn (r) : ");
        double r = scanner.nextDouble();
        double area = Math.PI * r * r ;
        System.out.println("Diện tích hình tròn là :" + area);

        System.out.print("Nhập số thứ 1  : ");
        int a = scanner.nextInt();
        System.out.print("Nhập số thứ 2  : ");
        int b = scanner.nextInt() ;
        System.out.println("Tổng " + (a + b));
        System.out.println("Hiệu " + (a - b));
        System.out.println("Tích " + (a * b));
        System.out.println("Thương " + (a / b));

        System.out.print("Nhập tử số 1 : ");
        int tuso1 = scanner.nextInt();
        System.out.print("Nhập mẫu số 1 : ");
        int mauso1 = scanner.nextInt();
        System.out.print("Nhập tử số 2 : ");
        int tuso2 = scanner.nextInt();
        System.out.print("Nhập mẫu số 2 : ");
        int mauso2 = scanner.nextInt();
        int kq1 = (tuso1*mauso2) + (tuso2*mauso1) ;
        int kq2 = mauso1 * mauso2 ;
        System.out.println("Kết quả " + kq1 + "/" + kq2);

        System.out.print("nhập chiều rộng : ");
        float width = scanner.nextFloat();
        System.out.print("nhập chiều dài : ");
        float height = scanner.nextFloat();
        float area1 = width * height ;
        float cir = (width + height) * 2 ;
        System.out.println("Diện tích hình chữ nhật là " + area1);
        System.out.println("Chu vi hình chữ nhật là " + cir);

    }

}
