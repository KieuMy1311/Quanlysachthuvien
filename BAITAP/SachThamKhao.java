import java.util.Scanner;

// Yêu cầu 2: Sách tham khảo kế thừa Sach
public class SachThamKhao extends Sach {
    private double thue;

    public SachThamKhao() {
    }

    public SachThamKhao(String maSach, String ngayNhap, double donGia, int soLuong,
                        String nhaXuatBan, double thue) {
        super(maSach, ngayNhap, donGia, soLuong, nhaXuatBan);
        this.thue = thue;
    }

    @Override
    public void nhapThongTinChung(Scanner sc) {
        super.nhapThongTinChung(sc);
        System.out.print("Thue: ");
        thue = Double.parseDouble(sc.nextLine());
    }

    // SL * đơn giá + thuế
    @Override
    public double tinhThanhTien() {
        return soLuong * donGia + thue;
    }

    @Override
    public String getLoaiSach() {
        return "Tham khao";
    }

    public double getThue() { return thue; }
    public void setThue(double thue) { this.thue = thue; }

    @Override
    public String toString() {
        return super.toString() + String.format(" | Thue: %.0f | Thanh tien: %.0f",
                thue, tinhThanhTien());
    }
}
