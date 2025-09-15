package Assiggment10.code;

import java.util.Scanner;

public class Processor {
    public static void main(String[] args) {
        DanhsachSinhVien ds = new DanhsachSinhVien();
        Scanner sc = new Scanner(System.in);


        while (true) {
            System.out.println("\n=== MENU ===");
            System.out.println("1. Them SV Ke Toan");
            System.out.println("2. Them SV Luat");
            System.out.println("3. Xuat danh sach");
            System.out.println("4. In danh sach hoc bong");
            System.out.println("5. Tim SV theo ma");
            System.out.println("6. Cap nhat SV theo ma");
            System.out.println("7. Xoa SV theo ma");
            System.out.println("8. Xoa tat ca SV co diemTB < 5.5");
            System.out.println("9. Ghi ra file data_out.csv");
            System.out.println("0. Thoat");
            System.out.print("Chon: ");

            String ch = sc.nextLine();
            switch (ch) {
                case "1" -> {
                    Ketoan kt = new Ketoan();
                    kt.Import();
                    try {
                        ds.addSv(kt);
                        System.out.println(">> Da them SV Ke Toan.");
                    } catch (Exception e) {
                        System.out.println("Loi: " + e.getMessage());
                    }
                }
                case "2" -> {
                    Luat l = new Luat();
                    l.Import();
                    try {
                        ds.addSv(l);
                        System.out.println(">> Da them SV Luat.");
                    } catch (Exception e) {
                        System.out.println("Loi: " + e.getMessage());
                    }
                }
                case "3" -> ds.displayAll();
                case "4" -> ds.xuatHocBong();
                case "5" -> {
                    System.out.print("Nhap ma: ");
                    int id = readInt(sc);
                    Student s = ds.timSV(id);
                    if (s == null) System.out.println("Khong tim thay!");
                    else s.display();
                }
                case "6" -> {
                    System.out.print("Nhap ma: ");
                    int id = readInt(sc);
                    ds.capNhatTheoMa(id);
                }
                case "7" -> {
                    System.out.print("Nhap ma: ");
                    int id = readInt(sc);
                    ds.xoaTheoMa(id);
                }
                case "8" -> ds.xoaDiemThap55();
                case "9" -> {
                    try {
                        ds.ghiCSV("data_out.csv");
                        System.out.println(">> Da ghi ra data_out.csv");
                    } catch (Exception e) {
                        System.out.println("Loi ghi file: " + e.getMessage());
                    }
                }
                case "0" -> {
                    System.out.println("Bye!");
                    return;
                }
                default -> System.out.println("Lua chon khong hop le!");
            }
        }
    }

    private static int readInt(Scanner sc) {
        while (true) {
            try {
                return Integer.parseInt(sc.nextLine().trim());
            } catch (Exception e) {
                System.out.print("So khong hop le, nhap lai: ");
            }
        }
    }
}
