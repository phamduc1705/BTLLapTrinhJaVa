import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.Scanner;

public abstract class KySu implements IAction {
    private String maKySu;
    private String hoTen;
    private LocalDate ngaySinh;
    private String gioiTinh;
    private String soDienThoai;
    private String email;
    private int soNamKinhNghiem;
    private double luongCoBan;

    @FunctionalInterface
    protected interface InputConsumer {
        void accept(String line);
    }

    public KySu() {
    }

    public KySu(String maKySu, String hoTen, LocalDate ngaySinh, String gioiTinh,
                String soDienThoai, String email, int soNamKinhNghiem, double luongCoBan) {
        setMaKySu(maKySu);
        setHoTen(hoTen);
        setNgaySinh(ngaySinh);
        setGioiTinh(gioiTinh);
        setSoDienThoai(soDienThoai);
        setEmail(email);
        setSoNamKinhNghiem(soNamKinhNghiem);
        setLuongCoBan(luongCoBan);
    }

    protected static String validateNonBlank(String value, String fieldName) {
        if (value == null || value.trim().isEmpty()) {
            throw new IllegalArgumentException(fieldName + " khong duoc de trong.");
        }
        return value.trim();
    }

    protected static void nhapTruong(Scanner sc, String prompt, InputConsumer setter) {
        while (true) {
            try {
                System.out.print(prompt);
                if (!sc.hasNextLine()) {
                    throw new IllegalStateException("Khong doc duoc du lieu tu ban phim.");
                }
                setter.accept(sc.nextLine());
                return;
            } catch (DateTimeParseException e) {
                System.err.println("Loi dinh dang ngay (can YYYY-MM-DD). Vui long nhap lai!");
            } catch (NumberFormatException e) {
                System.err.println("Loi dinh dang so. Vui long nhap lai!");
            } catch (IllegalArgumentException e) {
                System.err.println("Loi du lieu: " + e.getMessage() + " Vui long nhap lai!");
            }
        }
    }

    protected void validateTrangThaiCoBan() {
        if (maKySu == null || hoTen == null || ngaySinh == null || gioiTinh == null
                || soDienThoai == null || email == null || luongCoBan <= 0) {
            throw new IllegalStateException("Thong tin ky su chua duoc khoi tao day du.");
        }
    }

    protected double tinhLuongNenTang() {
        if (luongCoBan <= 0 || soNamKinhNghiem < 0) {
            throw new IllegalStateException("Du lieu luong co ban hoac so nam kinh nghiem khong hop le.");
        }
        return luongCoBan + soNamKinhNghiem * 1_000_000.0;
    }

    public String getMaKySu() {
        return maKySu;
    }

    public void setMaKySu(String maKySu) {
        this.maKySu = validateNonBlank(maKySu, "Ma ky su");
    }

    public String getHoTen() {
        return hoTen;
    }

    public void setHoTen(String hoTen) {
        this.hoTen = validateNonBlank(hoTen, "Ho ten");
    }

    public LocalDate getNgaySinh() {
        return ngaySinh;
    }

    public void setNgaySinh(LocalDate ngaySinh) {
        if (ngaySinh == null) {
            throw new IllegalArgumentException("Ngay sinh khong duoc de trong.");
        }
        if (ngaySinh.isAfter(LocalDate.now())) {
            throw new IllegalArgumentException("Ngay sinh khong duoc lon hon ngay hien tai.");
        }
        this.ngaySinh = ngaySinh;
    }

    public String getGioiTinh() {
        return gioiTinh;
    }

    public void setGioiTinh(String gioiTinh) {
        this.gioiTinh = validateNonBlank(gioiTinh, "Gioi tinh");
    }

    public String getSoDienThoai() {
        return soDienThoai;
    }

    public void setSoDienThoai(String soDienThoai) {
        String trimmed = validateNonBlank(soDienThoai, "So dien thoai");
        if (!trimmed.matches("^(0|\\+84)\\d{9,10}$")) {
            throw new IllegalArgumentException("So dien thoai khong hop le (phai bat dau bang 0 hoac +84 va co 10-11 chu so).");
        }
        this.soDienThoai = trimmed;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        String trimmed = validateNonBlank(email, "Email");
        if (!trimmed.matches("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$")) {
            throw new IllegalArgumentException("Email khong dung dinh dang.");
        }
        this.email = trimmed;
    }

    public int getSoNamKinhNghiem() {
        return soNamKinhNghiem;
    }

    public void setSoNamKinhNghiem(int soNamKinhNghiem) {
        if (soNamKinhNghiem < 0 || soNamKinhNghiem > 60) {
            throw new IllegalArgumentException("So nam kinh nghiem phai nam trong khoang 0 - 60.");
        }
        this.soNamKinhNghiem = soNamKinhNghiem;
    }

    public double getLuongCoBan() {
        return luongCoBan;
    }

    public void setLuongCoBan(double luongCoBan) {
        if (Double.isNaN(luongCoBan) || Double.isInfinite(luongCoBan) || luongCoBan <= 0) {
            throw new IllegalArgumentException("Luong co ban phai lon hon 0.");
        }
        this.luongCoBan = luongCoBan;
    }

    @Override
    public void nhapThongTin() {
        nhapThongTin(new Scanner(System.in));
    }

    protected void nhapThongTin(Scanner sc) {
        if (sc == null) {
            throw new IllegalArgumentException("Scanner khong duoc null.");
        }
        nhapTruong(sc, "Ma ky su: ", this::setMaKySu);
        nhapTruong(sc, "Ho ten: ", this::setHoTen);
        nhapTruong(sc, "Ngay sinh (YYYY-MM-DD): ", line -> setNgaySinh(LocalDate.parse(line.trim())));
        nhapTruong(sc, "Gioi tinh: ", this::setGioiTinh);
        nhapTruong(sc, "So dien thoai: ", this::setSoDienThoai);
        nhapTruong(sc, "Email: ", this::setEmail);
        nhapTruong(sc, "So nam kinh nghiem: ", line -> setSoNamKinhNghiem(Integer.parseInt(line.trim())));
        nhapTruong(sc, "Luong co ban: ", line -> setLuongCoBan(Double.parseDouble(line.trim())));
    }

    @Override
    public void hienThiThongTin() {
        try {
            validateTrangThaiCoBan();
            System.out.println("Ma ky su: " + maKySu);
            System.out.println("Ho ten: " + hoTen);
            System.out.println("Ngay sinh: " + ngaySinh);
            System.out.println("Gioi tinh: " + gioiTinh);
            System.out.println("So dien thoai: " + soDienThoai);
            System.out.println("Email: " + email);
            System.out.println("So nam kinh nghiem: " + soNamKinhNghiem);
            System.out.printf("Luong co ban: %,.0f%n", luongCoBan);
        } catch (IllegalStateException e) {
            System.err.println("Loi hien thi thong tin ky su: " + e.getMessage());
        }
    }

    @Override
    public abstract double tinhLuong();

    @Override
    public abstract void lamViec();
}
