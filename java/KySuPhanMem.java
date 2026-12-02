import java.time.LocalDate;
import java.util.Scanner;

public class KySuPhanMem extends KySu {
    private String ngonNguLapTrinh;
    private String framework;
    private String capBac;

    public KySuPhanMem() {
    }

    public KySuPhanMem(String maKySu, String hoTen, LocalDate ngaySinh, String gioiTinh,
                       String soDienThoai, String email, int soNamKinhNghiem, double luongCoBan,
                       String ngonNguLapTrinh, String framework, String capBac) {
        super(maKySu, hoTen, ngaySinh, gioiTinh, soDienThoai, email, soNamKinhNghiem, luongCoBan);
        setNgonNguLapTrinh(ngonNguLapTrinh);
        setFramework(framework);
        setCapBac(capBac);
    }

    private void validateThongTinChuyenMon() {
        if (ngonNguLapTrinh == null || framework == null || capBac == null) {
            throw new IllegalStateException("Thong tin chuyen mon ky su phan mem chua day du.");
        }
    }

    public String getNgonNguLapTrinh() {
        return ngonNguLapTrinh;
    }

    public void setNgonNguLapTrinh(String ngonNguLapTrinh) {
        this.ngonNguLapTrinh = validateNonBlank(ngonNguLapTrinh, "Ngon ngu lap trinh");
    }

    public String getFramework() {
        return framework;
    }

    public void setFramework(String framework) {
        this.framework = validateNonBlank(framework, "Framework");
    }

    public String getCapBac() {
        return capBac;
    }

    public void setCapBac(String capBac) {
        this.capBac = validateNonBlank(capBac, "Cap bac");
    }

    public void thietKeHeThong() throws IllegalStateException {
        validateTrangThaiCoBan();
        if (framework == null || framework.trim().isEmpty()) {
            throw new IllegalStateException("Chua co thong tin framework de thiet ke he thong.");
        }
        System.out.println(getHoTen() + " dang thiet ke kien truc he thong voi " + framework + ".");
    }

    public void vietMaNguon() throws IllegalStateException {
        validateTrangThaiCoBan();
        if (ngonNguLapTrinh == null || ngonNguLapTrinh.trim().isEmpty()) {
            throw new IllegalStateException("Chua co thong tin ngon ngu lap trinh de viet ma nguon.");
        }
        System.out.println(getHoTen() + " dang viet ma nguon bang " + ngonNguLapTrinh + ".");
    }

    @Override
    public void nhapThongTin() {
        nhapThongTin(new Scanner(System.in));
    }

    @Override
    protected void nhapThongTin(Scanner sc) {
        try {
            super.nhapThongTin(sc);
            nhapTruong(sc, "Ngon ngu lap trinh: ", this::setNgonNguLapTrinh);
            nhapTruong(sc, "Framework: ", this::setFramework);
            nhapTruong(sc, "Cap bac: ", this::setCapBac);
        } catch (IllegalArgumentException | IllegalStateException e) {
            System.err.println("Loi nhap thong tin ky su phan mem: " + e.getMessage());
            throw e;
        }
    }

    @Override
    public double tinhLuong() {
        validateThongTinChuyenMon();
        return tinhLuongNenTang() + 5_000_000;
    }

    @Override
    public void lamViec() {
        try {
            validateTrangThaiCoBan();
            validateThongTinChuyenMon();
            System.out.println(getHoTen() + " (Ky su phan mem - " + capBac + ") dang phat trien phan mem.");
            thietKeHeThong();
            vietMaNguon();
        } catch (IllegalStateException e) {
            System.err.println("Loi thuc hien cong viec ky su phan mem: " + e.getMessage());
        }
    }

    @Override
    public void hienThiThongTin() {
        try {
            validateTrangThaiCoBan();
            validateThongTinChuyenMon();
            System.out.println("=== KY SU PHAN MEM ===");
            super.hienThiThongTin();
            System.out.println("Ngon ngu lap trinh: " + ngonNguLapTrinh);
            System.out.println("Framework: " + framework);
            System.out.println("Cap bac: " + capBac);
            System.out.printf("Tong luong: %,.0f%n", tinhLuong());
        } catch (IllegalStateException e) {
            System.err.println("Loi hien thi thong tin ky su phan mem: " + e.getMessage());
        }
    }
}
