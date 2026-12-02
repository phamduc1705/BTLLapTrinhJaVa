import java.time.LocalDate;

public class Main {
    public static void main(String[] args) {
        KySuPhanMem ksPhanMem = new KySuPhanMem(
                "KS01",
                "Nguyen Van An",
                LocalDate.of(1998, 5, 12),
                "Nam",
                "0901234567",
                "an.nguyen@company.vn",
                4,
                18_000_000,
                "Java",
                "Spring Boot",
                "Senior"
        );

        KySuXayDung ksXayDung = new KySuXayDung(
                "KS02",
                "Tran Thi Binh",
                LocalDate.of(1995, 9, 20),
                "Nu",
                "0912345678",
                "binh.tran@company.vn",
                6,
                16_000_000,
                "Hang I",
                "Dan dung & Cong nghiep",
                "Toa nha Van phong A"
        );

        IAction[] danhSachKySu = {ksPhanMem, ksXayDung};

        for (IAction action : danhSachKySu) {
            try {
                action.hienThiThongTin();
                action.lamViec();
                System.out.println();
            } catch (Exception e) {
                System.err.println("Loi xu ly ky su: " + e.getMessage());
            }
        }

        System.out.println("=== KIEM TRA XU LY NGOAI LE ===");
        try {
            new KySuPhanMem(
                    "KS03",
                    "Le Van Loi",
                    LocalDate.of(1999, 1, 1),
                    "Nam",
                    "0901234567",
                    "email-khong-hop-le",
                    2,
                    -5_000_000,
                    "Python",
                    "Django",
                    "Junior"
            );
        } catch (IllegalArgumentException e) {
            System.out.println("Da bat ngoai le khoi tao: " + e.getMessage());
        }

        try {
            ksPhanMem.setSoDienThoai("12345");
        } catch (IllegalArgumentException e) {
            System.out.println("Da bat ngoai le cap nhat SDT: " + e.getMessage());
        }

        KySuPhanMem ksPmChuaKhoiTao = new KySuPhanMem();
        try {
            ksPmChuaKhoiTao.thietKeHeThong();
        } catch (IllegalStateException e) {
            System.out.println("Da bat ngoai le thietKeHeThong(): " + e.getMessage());
        }
        try {
            ksPmChuaKhoiTao.vietMaNguon();
        } catch (IllegalStateException e) {
            System.out.println("Da bat ngoai le vietMaNguon(): " + e.getMessage());
        }

        KySuXayDung ksChuaKhoiTao = new KySuXayDung();
        try {
            ksChuaKhoiTao.thietKeKetCau();
        } catch (IllegalStateException e) {
            System.out.println("Da bat ngoai le thietKeKetCau(): " + e.getMessage());
        }
        try {
            ksChuaKhoiTao.giamSatThiCong();
        } catch (IllegalStateException e) {
            System.out.println("Da bat ngoai le giamSatThiCong(): " + e.getMessage());
        }
        try {
            ksChuaKhoiTao.tinhLuong();
        } catch (IllegalStateException e) {
            System.out.println("Da bat ngoai le tinh luong khi thieu du lieu: " + e.getMessage());
        }
        ksChuaKhoiTao.hienThiThongTin();
        ksChuaKhoiTao.lamViec();
    }
}
