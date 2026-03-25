package bt03;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Computer computer = new Computer();
        double basePrice1, tax1, discount1;
        System.out.print("Nhập basePrice: ");
        basePrice1 = Double.parseDouble(sc.nextLine());
        System.out.print("Nhập tax: ");
        tax1 = Double.parseDouble(sc.nextLine());
        System.out.print("Nhập discount: ");
        discount1 = Double.parseDouble(sc.nextLine());
        double res1 = computer.calculatePrice(basePrice1);
        System.out.printf("Gia ban (khong bao gom thue + giam gia): %,.0f VND\n", res1);
        double res2 = computer.calculateTax(basePrice1, tax1);
        System.out.printf("Gia ban (co thue, khong bao gom giam gia): %,.0f VND\n", res2);
        double res3 = computer.calculateDiscount(basePrice1, tax1, discount1);
        System.out.printf("Gia ban (co thue va giam gia): %,.0f VND\n", res3);
    }
}
