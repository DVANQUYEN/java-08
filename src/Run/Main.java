package Run;

import java.util.Scanner;
import Class.QuanLyCBGV;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        QuanLyCBGV ql = new QuanLyCBGV();

        while (true) {
            System.out.println("\n--- MENU ---");
            System.out.println("1. Nhap danh sach CBGV");
            System.out.println("2. Hien thi danh sach CBGV");
            System.out.println("3. Hien thi CBGV co luong >= 8,000,000");
            System.out.println("0. Thoat");
            System.out.print("Chon: ");
            int chon = Integer.parseInt(sc.nextLine());

            switch (chon) {
                case 1:
                    ql.nhapDS(sc);
                    break;
                case 2:
                    ql.hienThiDS();
                    
                    break;
                case 3:
                    ql.hienThiLuongTren8Trieu();
                    break;
                case 0:
                    System.out.println("Thoat chuong trinh.");
                    sc.close();
                    return;
                default:
                    System.out.println("Lua chon khong hop le!");
            }
        }
    }
}
