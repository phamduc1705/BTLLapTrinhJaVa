import java.io.IOException;
import java.util.Scanner;

public class MainConsole {
    private static final String DEFAULT_TEXT_FILE = "danhsach_kysu.txt";
    private static final String DEFAULT_BINARY_FILE = "danhsach_kysu.dat";

    private final IManagement management;
    private final Scanner scanner;

    public MainConsole() {
        Scanner sc = new Scanner(System.in);
        this.management = new Management(sc);
        this.scanner = sc;
    }

    public MainConsole(IManagement management, Scanner scanner) {
        if (management == null) {
            throw new IllegalArgumentException("Management khong duoc null.");
        }
        if (scanner == null) {
            throw new IllegalArgumentException("Scanner khong duoc null.");
        }
        this.management = management;
        this.scanner = scanner;
    }

    public static void main(String[] args) {
        new MainConsole().chayChuongTrinh();
    }

    public void chayChuongTrinh() {
        boolean running = true;
        while (running) {
            hienThiMenu();
            System.out.print("Chon chuc nang: ");
            if (!scanner.hasNextLine()) {
                System.out.println("\nKet thuc phien lam viec.");
                break;
            }
            String choice = scanner.nextLine().trim();
            try {
                switch (choice) {
                    case "1" -> management.nhapMoiDanhSach();
                    case "2" -> management.themPhanTu();
                    case "3" -> xuLyXoaPhanTu();
                    case "4" -> xuLyTimKiem();
                    case "5" -> management.inDanhSach();
                    case "6" -> xuLyGhiFileVanBan();
                    case "7" -> xuLyTaiFileVanBan();
                    case "8" -> xuLyGhiFileNhiPhan();
                    case "9" -> xuLyTaiFileNhiPhan();
                    case "10" -> management.thucHienCongViec();
                    case "0" -> {
                        running = false;
                        System.out.println("Da thoat chuong trinh.");
                    }
                    default -> System.err.println("Lua chon khong hop le. Vui long chon tu 0 den 10!");
                }
            } catch (IOException | IllegalArgumentException | IllegalStateException e) {
                System.err.println("Loi: " + e.getMessage());
            }
        }
    }

    private void hienThiMenu() {
        System.out.println("\n================ QUAN LY KY SU ================");
        System.out.println("1.  Nhap moi danh sach ky su");
        System.out.println("2.  Them mot ky su vao danh sach");
        System.out.println("3.  Xoa ky su theo ma");
        System.out.println("4.  Tim kiem ky su theo ma");
        System.out.println("5.  In danh sach ky su ra man hinh");
        System.out.println("6.  Ghi danh sach ra file van ban");
        System.out.println("7.  Tai danh sach tu file van ban");
        System.out.println("8.  Ghi danh sach ra file nhi phan");
        System.out.println("9.  Tai danh sach tu file nhi phan");
        System.out.println("10. Thuc hien cong viec cua cac ky su");
        System.out.println("0.  Thoat");
        System.out.println("================================================");
    }

    private String docDuongDan(String loaiFile, String macDinh) {
        System.out.print("Nhap duong dan file " + loaiFile + " (Enter de dung '" + macDinh + "'): ");
        if (!scanner.hasNextLine()) {
            throw new IllegalStateException("Khong doc duoc du lieu tu ban phim.");
        }
        String input = scanner.nextLine().trim();
        return input.isEmpty() ? macDinh : input;
    }

    private String docMaKySu(String prompt) {
        System.out.print(prompt);
        if (!scanner.hasNextLine()) {
            throw new IllegalStateException("Khong doc duoc du lieu tu ban phim.");
        }
        return KySu.validateNonBlank(scanner.nextLine(), "Ma ky su");
    }

    private void xuLyXoaPhanTu() {
        String maKySu = docMaKySu("Nhap ma ky su can xoa: ");
        boolean daXoa = management.xoaPhanTu(maKySu);
        if (daXoa) {
            System.out.println("Da xoa ky su co ma '" + maKySu + "'.");
        } else {
            System.out.println("Khong tim thay ky su co ma '" + maKySu + "'.");
        }
    }

    private void xuLyTimKiem() {
        String maKySu = docMaKySu("Nhap ma ky su can tim: ");
        KySu kySu = management.timKiemTheoMa(maKySu);
        if (kySu != null) {
            System.out.println("Tim thay ky su:");
            kySu.hienThiThongTin();
        } else {
            System.out.println("Khong tim thay ky su co ma '" + maKySu + "'.");
        }
    }

    private void xuLyGhiFileVanBan() throws IOException {
        String path = docDuongDan("van ban", DEFAULT_TEXT_FILE);
        management.ghiDanhSachRaFileVanBan(path);
        System.out.println("Da ghi danh sach (" + management.getDanhSach().size()
                + " ky su) ra file van ban: " + path);
    }

    private void xuLyTaiFileVanBan() throws IOException {
        String path = docDuongDan("van ban", DEFAULT_TEXT_FILE);
        management.taiDanhSachTuFileVanBan(path);
        System.out.println("Da tai danh sach (" + management.getDanhSach().size()
                + " ky su) tu file van ban: " + path);
    }

    private void xuLyGhiFileNhiPhan() throws IOException {
        String path = docDuongDan("nhi phan", DEFAULT_BINARY_FILE);
        management.ghiDanhSachRaFileNhiPhan(path);
        System.out.println("Da ghi danh sach (" + management.getDanhSach().size()
                + " ky su) ra file nhi phan: " + path);
    }

    private void xuLyTaiFileNhiPhan() throws IOException {
        String path = docDuongDan("nhi phan", DEFAULT_BINARY_FILE);
        management.taiDanhSachTuFileNhiPhan(path);
        System.out.println("Da tai danh sach (" + management.getDanhSach().size()
                + " ky su) tu file nhi phan: " + path);
    }
}
