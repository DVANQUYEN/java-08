package Class;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.*;

public class Nguoi {
    private String hoTen241;
    private Date ngaySinh241;
    private String queQuan241;

    public Nguoi() {}

    public Nguoi(String hoTen241, Date ngaySinh241, String queQuan241) {
        this.hoTen241 = hoTen241;
        this.ngaySinh241 = ngaySinh241;
        this.queQuan241 = queQuan241;
    }

    public void nhap(Scanner sc) {
        System.out.print("Nhap ho ten: ");
        hoTen241 = sc.nextLine();

        System.out.print("Nhap ngay sinh (dd-MM-yyyy): ");
        String strDate = sc.nextLine();
        SimpleDateFormat sdf = new SimpleDateFormat("dd-MM-yyyy");
        try {
            ngaySinh241 = sdf.parse(strDate);
        } catch (ParseException e) {
            ngaySinh241 = new Date(); 
        }

        System.out.print("Nhap que quan: ");
        queQuan241 = sc.nextLine();
    }

    public void hienThi() {
        SimpleDateFormat sdf = new SimpleDateFormat("dd-MM-yyyy");
        System.out.println("Ho ten: " + hoTen241);
        System.out.println("Ngay sinh: " + sdf.format(ngaySinh241));
        System.out.println("Que quan: " + queQuan241);
    }
}
