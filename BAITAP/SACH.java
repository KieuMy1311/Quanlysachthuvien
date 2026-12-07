import java.util.Scanner;

// Yêu cầu 2: Lớp trừu tượng Sach hiện thực IThanhtien
public abstract class Sach implements IThanhtien {
    protected String maSach;
    protected String ngayNhap;
    protected double donGia;
    protected int soLuong;
    protected String nhaXuatBan;

    public Sach() {
    }

    public Sach(String maSach, String ngayNhap, double donGia, int soLuong, String nhaXuatBan) {
        this.maSach = maSach;
        this.ngayNhap = ngayNhap;
        this.donGia = donGia;
        this.soLuong = soLuong;
        this.nhaXuatBan = nhaXuatBan;
    }

    // Phương thức trừu tượng: mỗi loại sách tự mô tả loại của mình
    public abstract String getLoaiSach();

    // tinhThanhTien() không cài đặt ở đây -> để lớp con hiện thực

    public void nhap(Scanner sc) {
        System.out.print("Ma sach: ");
        maSach = sc.nextLine();
        nhapThongTinChung(sc);
    }

    // Dùng khi cập nhật (giữ nguyên mã sách)
    public void nhapThongTinChung(Scanner sc) {
        System.out.print("Ngay nhap (dd/mm/yyyy): ");
        ngayNhap = sc.nextLine();
        System.out.print("Don gia: ");
        donGia = Double.parseDouble(sc.nextLine());
        System.out.print("So luong: ");
        soLuong = Integer.parseInt(sc.nextLine());
        System.out.print("Nha xuat ban: ");
        nhaXuatBan = sc.nextLine();
    }

    public String getMaSach() { return maSach; }
    public void setMaSach(String maSach) { this.maSach = maSach; }
    public String getNgayNhap() { return ngayNhap; }
    public void setNgayNhap(String ngayNhap) { this.ngayNhap = ngayNhap; }
    public double getDonGia() { return donGia; }
    public void setDonGia(double donGia) { this.donGia = donGia; }
    public int getSoLuong() { return soLuong; }
    public void setSoLuong(int soLuong) { this.soLuong = soLuong; }
    public String getNhaXuatBan() { return nhaXuatBan; }
    public void setNhaXuatBan(String nhaXuatBan) { this.nhaXuatBan = nhaXuatBan; }

    @Override
    public String toString() {
        return String.format("[%s] Ma: %s | Ngay nhap: %s | Don gia: %.0f | SL: %d | NXB: %s",
                getLoaiSach(), maSach, ngayNhap, donGia, soLuong, nhaXuatBan);
    }
}
