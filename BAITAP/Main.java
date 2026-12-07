import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        DSSach ds = new DSSach();

        // Dữ liệu mẫu
        ds.them(new SachGiaoKhoa("GK01", "01/09/2026", 20000, 10, "Giao Duc", true));
        ds.them(new SachGiaoKhoa("GK02", "05/09/2026", 15000, 8, "Giao Duc", false));
        ds.them(new SachThamKhao("TK01", "10/09/2026", 50000, 5, "Tre", 10000));

        int chon;
        do {
            System.out.println("\n===== QUAN LY SACH =====");
            System.out.println("1. Them sach giao khoa");
            System.out.println("2. Them sach tham khao");
            System.out.println("3. Xoa sach");
            System.out.println("4. Cap nhat sach");
            System.out.println("5. Hien thi danh sach");
            System.out.println("6. Thong ke theo loai sach");
            System.out.println("0. Thoat");
            System.out.print("Chon: ");
            try {
                chon = Integer.parseInt(sc.nextLine());
            } catch (NumberFormatException e) {
                chon = -1;
            }

            switch (chon) {
                case 1:
                case 2: {
                    Sach s = (chon == 1) ? new SachGiaoKhoa() : new SachThamKhao();
                    s.nhap(sc);
                    System.out.println(ds.them(s) ? "Them thanh cong!" : "Ma sach da ton tai!");
                    break;
                }
                case 3: {
                    System.out.print("Nhap ma sach can xoa: ");
                    System.out.println(ds.xoa(sc.nextLine()) ? "Da xoa!" : "Khong tim thay!");
                    break;
                }
                case 4: {
                    System.out.print("Nhap ma sach can cap nhat: ");
                    System.out.println(ds.capNhat(sc.nextLine(), sc) ? "Da cap nhat!" : "Khong tim thay!");
                    break;
                }
                case 5:
                    ds.hienThi();
                    break;
                case 6:
                    ds.thongKe();
                    break;
                case 0:
                    System.out.println("Tam biet!");
                    break;
                default:
                    System.out.println("Lua chon khong hop le!");
            }
        } while (chon != 0);
        sc.close();
    }
}
