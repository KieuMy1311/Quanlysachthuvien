import java.util.Scanner;

public class SachGiaoKhoa extends Sach {
    private boolean tinhTrangMoiCu; // true: mới, false: cũ

    public SachGiaoKhoa() {
    }

    public SachGiaoKhoa(String maSach, String ngayNhap, double donGia, int soLuong,
                        String nhaXuatBan, boolean tinhTrangMoiCu) {
        super(maSach, ngayNhap, donGia, soLuong, nhaXuatBan);
        this.tinhTrangMoiCu = tinhTrangMoiCu;
    }

    @Override
    public void nhapThongTinChung(Scanner sc) {
        super.nhapThongTinChung(sc);
        System.out.print("Tinh trang (1: moi, 0: cu): ");
        tinhTrangMoiCu = sc.nextLine().trim().equals("1");
    }

    @Override
    public double tinhThanhTien() {
        if (tinhTrangMoiCu) {
            return soLuong * donGia;
        }
        return soLuong * donGia * 0.5;
    }

    @Override
    public String getLoaiSach() {
        return "Giao khoa";
    }

    public boolean isTinhTrangMoiCu() { return tinhTrangMoiCu; }
    public void setTinhTrangMoiCu(boolean tinhTrangMoiCu) { this.tinhTrangMoiCu = tinhTrangMoiCu; }

    @Override
    public String toString() {
        return super.toString() + String.format(" | Tinh trang: %s | Thanh tien: %.0f",
                tinhTrangMoiCu ? "Moi" : "Cu", tinhThanhTien());
    }
}
