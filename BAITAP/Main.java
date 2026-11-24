import java.util.ArrayList;
import java.util.Scanner;

//Sach
class Sach {
    protected String maSach;
    protected String ngayNhap;
    protected double donGia;
    protected int soLuong;
    protected String nhaXuatBan;

    public Sach() {}

    public Sach(String maSach, String ngayNhap, double donGia, int soLuong, String nhaXuatBan) {
        this.maSach = maSach;
        this.ngayNhap = ngayNhap;
        this.donGia = donGia;
        this.soLuong = soLuong;
        this.nhaXuatBan = nhaXuatBan;
    }

    public String getNhaXuatBan() {
        return nhaXuatBan;
    }

    public double getDonGia() {
        return donGia;
    }

    public void nhap(Scanner sc) {
        System.out.print("Nhap ma sach: ");
        maSach = sc.nextLine();
        System.out.print("Nhap ngay nhap (dd/mm/yyyy): ");
        ngayNhap = sc.nextLine();
        System.out.print("Nhap don gia: ");
        donGia = Double.parseDouble(sc.nextLine());
        System.out.print("Nhap so luong: ");
        soLuong = Integer.parseInt(sc.nextLine());
        System.out.print("Nhap nha xuat ban: ");
        nhaXuatBan = sc.nextLine();
    }

    public void xuat() {
        System.out.printf("Ma: %-8s | Ngay: %-12s | Don gia: %-10.1f | SL: %-5d | NXB: %-15s",
                maSach, ngayNhap, donGia, soLuong, nhaXuatBan);
    }

    public double tinhThanhTien() {
        return 0;
    }
}

//SachGiaoKhoa
class SachGiaoKhoa extends Sach {
    private String tinhTrang;

    public SachGiaoKhoa() {
        super();
    }

    @Override
    public void nhap(Scanner sc) {
        super.nhap(sc);
        System.out.print("Nhap tinh trang (moi/cu): ");
        tinhTrang = sc.nextLine();
    }

    @Override
    public double tinhThanhTien() {
        if (tinhTrang.equalsIgnoreCase("moi")) {
            return soLuong * donGia;
        } else {
            return soLuong * donGia * 0.5;
        }
    }

    @Override
    public void xuat() {
        super.xuat();
        System.out.printf(" | Tinh trang: %-6s | Thanh tien: %.1f\n", tinhTrang, tinhThanhTien());
    }
}

//SachThamKhao
class SachThamKhao extends Sach {
    private double thue;

    public SachThamKhao() {
        super();
    }

    @Override
    public void nhap(Scanner sc) {
        super.nhap(sc);
        System.out.print("Nhap thue: ");
        thue = Double.parseDouble(sc.nextLine());
    }

    @Override
    public double tinhThanhTien() {
        return soLuong * donGia + thue;
    }

    @Override
    public void xuat() {
        super.xuat();
        System.out.printf(" | Thue: %-10.1f | Thanh tien: %.1f\n", thue, tinhThanhTien());
    }
}

//Main
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<Sach> dsSach = new ArrayList<>();

        System.out.print("Nhap so luong sach muon them: ");
        int n = Integer.parseInt(sc.nextLine());

        for (int i = 0; i < n; i++) {
            System.out.println("\n--- Nhap thong tin sach thu " + (i + 1) + " ---");
            System.out.print("Chon loai sach (1 - Sach giao khoa, 2 - Sach tham khao): ");
            int loai = Integer.parseInt(sc.nextLine());

            Sach s = (loai == 1) ? new SachGiaoKhoa() : new SachThamKhao();
            s.nhap(sc);
            dsSach.add(s);
        }

        System.out.println("\n================ DANH SACH SACH ================");
        for (Sach s : dsSach) {
            s.xuat();
        }

        double tongTienSGK = 0, tongTienSTK = 0, tongDonGiaSTK = 0;
        int demSTK = 0;

        for (Sach s : dsSach) {
            if (s instanceof SachGiaoKhoa) {
                tongTienSGK += s.tinhThanhTien();
            } else if (s instanceof SachThamKhao) {
                tongTienSTK += s.tinhThanhTien();
                tongDonGiaSTK += s.getDonGia();
                demSTK++;
            }
        }

        System.out.println("\n================ THONG KE ================");
        System.out.printf("Tong thanh tien Sach giao khoa: %.1f\n", tongTienSGK);
        System.out.printf("Tong thanh tien Sach tham khao: %.1f\n", tongTienSTK);
        if (demSTK > 0) {
            System.out.printf("Trung binh cong don gia Sach tham khao: %.1f\n", (tongDonGiaSTK / demSTK));
        }

        System.out.print("\nNhap ten nha xuat ban can tim (SGK): ");
        String nxbCanTim = sc.nextLine();
        System.out.println("--- Danh sach SGK cua NXB " + nxbCanTim + " ---");
        for (Sach s : dsSach) {
            if (s instanceof SachGiaoKhoa && s.getNhaXuatBan().equalsIgnoreCase(nxbCanTim)) {
                s.xuat();
            }
        }

        sc.close();
    }
}