package Class;

import java.util.Scanner;

public class CBGV extends Nguoi {
    private double luongCung241;
    private double thuong241;
    private double phat241;
    private double luongThucLinh241;

    public CBGV() {
        super();
    }

    public void nhap(Scanner sc) {
        super.nhap(sc);
        System.out.print("Nhap luong cung: ");
        luongCung241 = Double.parseDouble(sc.nextLine());

        System.out.print("Nhap thuong: ");
        thuong241 = Double.parseDouble(sc.nextLine());

        System.out.print("Nhap phat: ");
        phat241 = Double.parseDouble(sc.nextLine());

        tinhLuong();
    }

    public void hienThi() {
        super.hienThi();
        System.out.println("Luong cung: " + luongCung241);
        System.out.println("Thuong: " + thuong241);
        System.out.println("Phat: " + phat241);
        System.out.println("Luong thuc linh: " + luongThucLinh241);
    }

    public void tinhLuong() {
        luongThucLinh241 = luongCung241 + thuong241 - phat241;
        
    }

    public double getLuongThucLinh() {
        return luongThucLinh241;
    }
}
