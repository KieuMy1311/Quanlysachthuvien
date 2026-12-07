import java.util.ArrayList;
import java.util.Scanner;

// Yêu cầu 3: Quản lý danh sách sách
public class DSSach {
    private ArrayList<Sach> ds = new ArrayList<>();

    public Sach timTheoMa(String ma) {
        for (Sach s : ds) {
            if (s.getMaSach().equalsIgnoreCase(ma)) {
                return s;
            }
        }
        return null;
    }

    // Thêm mới (không cho trùng mã)
    public boolean them(Sach s) {
        if (timTheoMa(s.getMaSach()) != null) {
            return false;
        }
        ds.add(s);
        return true;
    }

    // Xoá theo mã
    public boolean xoa(String ma) {
        Sach s = timTheoMa(ma);
        if (s == null) {
            return false;
        }
        ds.remove(s);
        return true;
    }

    // Cập nhật theo mã (nhập lại thông tin, giữ nguyên mã)
    public boolean capNhat(String ma, Scanner sc) {
        Sach s = timTheoMa(ma);
        if (s == null) {
            return false;
        }
        System.out.println("Nhap thong tin moi cho sach " + ma + ":");
        s.nhapThongTinChung(sc);
        return true;
    }

    public void hienThi() {
        if (ds.isEmpty()) {
            System.out.println("Danh sach rong.");
            return;
        }
        for (Sach s : ds) {
            System.out.println(s);
        }
    }

    // Thống kê theo loại sách
    public void thongKe() {
        int slGK = 0, slTK = 0;
        double tienGK = 0, tienTK = 0, tongDonGiaTK = 0;

        for (Sach s : ds) {
            if (s instanceof SachGiaoKhoa) {
                slGK++;
                tienGK += s.tinhThanhTien();
            } else if (s instanceof SachThamKhao) {
                slTK++;
                tienTK += s.tinhThanhTien();
                tongDonGiaTK += s.getDonGia();
            }
        }

        System.out.println("===== THONG KE =====");
        System.out.printf("Sach giao khoa : %d dau sach, tong thanh tien = %.0f%n", slGK, tienGK);
        System.out.printf("Sach tham khao : %d dau sach, tong thanh tien = %.0f%n", slTK, tienTK);
        if (slTK > 0) {
            System.out.printf("Trung binh don gia sach tham khao = %.0f%n", tongDonGiaTK / slTK);
        }
        System.out.printf("Tong thanh tien tat ca = %.0f%n", tienGK + tienTK);
    }
}
