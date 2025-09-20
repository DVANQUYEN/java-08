package Class;

import java.util.*;

public class QuanLyCBGV {
    private ArrayList<CBGV> dsCBGV;

    public QuanLyCBGV() {
        dsCBGV = new ArrayList<>();
    }

    public void nhapDS(Scanner sc) {
        System.out.print("Nhap so luong can bo giao vien: ");
        int n = Integer.parseInt(sc.nextLine());
        for (int i = 0; i < n; i++) {
            System.out.println("Nhap thong tin can bo giao vien thu " + (i + 1));
            CBGV cb = new CBGV();
            cb.nhap(sc);
            dsCBGV.add(cb);
        }
    }

    public void hienThiDS() {
        System.out.println(" Danh sach CBGV ");
        for (CBGV cb : dsCBGV) {
            cb.hienThi();
        }
    }

    public void hienThiLuongTren8Trieu() {
        for (CBGV cb : dsCBGV) {
            if (cb.getLuongThucLinh() >= 8000000) {
                cb.hienThi();
            }
        }
    }
}
