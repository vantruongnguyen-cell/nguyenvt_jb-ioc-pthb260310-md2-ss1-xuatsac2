package BaiTapVeNhaSession1;

import java.util.Scanner;

public class BaiXuatSac2 {
    static void main() {
        float v, t;
        Scanner sc = new Scanner(System.in);
        System.out.println("Vận tốc(km/h) = ");
        v = Float.parseFloat(sc.nextLine());
        System.out.println("Thời gian(giờ) = ");
        t = Float.parseFloat(sc.nextLine());
        float s=v*t;
        System.out.println("Quãng đường = "+s+"km");
    }
}
