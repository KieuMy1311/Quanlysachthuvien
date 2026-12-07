import java.util.Scanner;

// Yêu cầu 2: Sách giáo khoa kế thừa Sach
public class SachGiaoKhoa extends Sach {
    private boolean moi; // true: mới, false: cũ

    public SachGiaoKhoa() {
    }

    public SachGiaoKhoa(String maSach, String ngayNhap, double donGia, int soLuong,
                        String nhaXuatBan, boolean moi) {
        super(maSach, ngayNhap, donGia, soLuong, nhaXuatBan);
        this.moi = moi;
    }

    @Override
    public void nhapThongTinChung(Scanner sc) {
        super.nhapThongTinChung(sc);
        System.out.print("Tinh trang (1: moi, 0: cu): ");
        moi = sc.nextLine().trim().equals("1");
    }

    // Mới: SL * đơn giá ; Cũ: SL * đơn giá * 50%
    @Override
    public double tinhThanhTien() {
        if (moi) {
            return soLuong * donGia;
        }
        return soLuong * donGia * 0.5;
    }

    @Override
    public String getLoaiSach() {
        return "Giao khoa";
    }

    public boolean isMoi() { return moi; }
    public void setMoi(boolean moi) { this.moi = moi; }

    @Override
    public String toString() {
        return super.toString() + String.format(" | Tinh trang: %s | Thanh tien: %.0f",
                moi ? "Moi" : "Cu", tinhThanhTien());
    }
}
