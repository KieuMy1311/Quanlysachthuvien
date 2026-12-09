import java.util.ArrayList;
import java.util.Scanner;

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

    public boolean themSach(Sach s) {
        if (s == null || timTheoMa(s.getMaSach()) != null) {
            return false;
        }
        ds.add(s);
        return true;
    }

    public boolean themSach(String maSach, String ngayNhap, double donGia,
                            int soLuong, String nhaXuatBan, double thue) {
        return themSach(new SachThamKhao(maSach, ngayNhap, donGia, soLuong, nhaXuatBan, thue));
    }

    public boolean themSach(String maSach, String ngayNhap, double donGia,
                            int soLuong, String nhaXuatBan, boolean tinhTrangMoiCu) {
        return themSach(new SachGiaoKhoa(maSach, ngayNhap, donGia, soLuong, nhaXuatBan, tinhTrangMoiCu));
    }

    public boolean xoa(String ma) {
        Sach s = timTheoMa(ma);
        if (s == null) {
            return false;
        }
        ds.remove(s);
        return true;
    }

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
    public double tinhTongTien() {
    double tong = 0;
    for (Sach s : ds) {
        tong += s.tinhThanhTien();
    }
    return tong;
    }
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
