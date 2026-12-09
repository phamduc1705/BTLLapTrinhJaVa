import java.time.LocalDate;
import java.util.List;
import java.util.Scanner;

public class KySuXayDung extends KySu {
    private static final long serialVersionUID = 1L;
    private String chungChiHanhNghe;
    private String linhVucCongTrinh;
    private String duAnPhuTrach;

    public KySuXayDung() {
    }

    public KySuXayDung(String maKySu, String hoTen, LocalDate ngaySinh, String gioiTinh,
                       String soDienThoai, String email, int soNamKinhNghiem, double luongCoBan,
                       String chungChiHanhNghe, String linhVucCongTrinh, String duAnPhuTrach) {
        super(maKySu, hoTen, ngaySinh, gioiTinh, soDienThoai, email, soNamKinhNghiem, luongCoBan);
        setChungChiHanhNghe(chungChiHanhNghe);
        setLinhVucCongTrinh(linhVucCongTrinh);
        setDuAnPhuTrach(duAnPhuTrach);
    }

    private void validateThongTinChuyenMon() {
        if (chungChiHanhNghe == null || linhVucCongTrinh == null || duAnPhuTrach == null) {
            throw new IllegalStateException("Thong tin chuyen mon ky su xay dung chua day du.");
        }
    }

    @Override
    public void validateHopLe() {
        super.validateHopLe();
        validateThongTinChuyenMon();
        setChungChiHanhNghe(chungChiHanhNghe);
        setLinhVucCongTrinh(linhVucCongTrinh);
        setDuAnPhuTrach(duAnPhuTrach);
    }

    @Override
    public String toTextRecord() {
        validateHopLe();
        return String.join("|",
                "XAY_DUNG",
                toCommonTextFields(),
                escapeField(chungChiHanhNghe),
                escapeField(linhVucCongTrinh),
                escapeField(duAnPhuTrach));
    }

    public static KySuXayDung fromFields(List<String> fields) {
        if (fields == null || fields.size() != 12) {
            throw new IllegalArgumentException("Dong du lieu KySuXayDung phai co dung 12 truong.");
        }
        KySuXayDung ks = new KySuXayDung();
        ks.applyCommonFields(fields);
        ks.setChungChiHanhNghe(fields.get(9));
        ks.setLinhVucCongTrinh(fields.get(10));
        ks.setDuAnPhuTrach(fields.get(11));
        return ks;
    }

    public String getChungChiHanhNghe() {
        return chungChiHanhNghe;
    }

    public void setChungChiHanhNghe(String chungChiHanhNghe) {
        this.chungChiHanhNghe = validateNonBlank(chungChiHanhNghe, "Chung chi hanh nghe");
    }

    public String getLinhVucCongTrinh() {
        return linhVucCongTrinh;
    }

    public void setLinhVucCongTrinh(String linhVucCongTrinh) {
        this.linhVucCongTrinh = validateNonBlank(linhVucCongTrinh, "Linh vuc cong trinh");
    }

    public String getDuAnPhuTrach() {
        return duAnPhuTrach;
    }

    public void setDuAnPhuTrach(String duAnPhuTrach) {
        this.duAnPhuTrach = validateNonBlank(duAnPhuTrach, "Du an phu trach");
    }

    public void thietKeKetCau() throws IllegalStateException {
        validateTrangThaiCoBan();
        if (linhVucCongTrinh == null || linhVucCongTrinh.trim().isEmpty()) {
            throw new IllegalStateException("Chua co thong tin linh vuc cong trinh de thiet ke ket cau.");
        }
        System.out.println(getHoTen() + " dang thiet ke ket cau cho " + linhVucCongTrinh + ".");
    }

    public void giamSatThiCong() throws IllegalStateException {
        validateTrangThaiCoBan();
        if (duAnPhuTrach == null || duAnPhuTrach.trim().isEmpty()) {
            throw new IllegalStateException("Chua co thong tin du an phu trach de giam sat thi cong.");
        }
        System.out.println(getHoTen() + " dang giam sat thi cong du an " + duAnPhuTrach + ".");
    }

    @Override
    public void nhapThongTin() {
        nhapThongTin(new Scanner(System.in));
    }

    @Override
    protected void nhapThongTin(Scanner sc) {
        try {
            super.nhapThongTin(sc);
            nhapTruong(sc, "Chung chi hanh nghe: ", this::setChungChiHanhNghe);
            nhapTruong(sc, "Linh vuc cong trinh: ", this::setLinhVucCongTrinh);
            nhapTruong(sc, "Du an phu trach: ", this::setDuAnPhuTrach);
        } catch (IllegalArgumentException | IllegalStateException e) {
            System.err.println("Loi nhap thong tin ky su xay dung: " + e.getMessage());
            throw e;
        }
    }

    @Override
    public double tinhLuong() {
        validateThongTinChuyenMon();
        return tinhLuongNenTang() + 4_500_000;
    }

    @Override
    public void lamViec() {
        try {
            validateTrangThaiCoBan();
            validateThongTinChuyenMon();
            System.out.println(getHoTen() + " (Ky su xay dung - " + chungChiHanhNghe + ") dang trien khai cong trinh.");
            thietKeKetCau();
            giamSatThiCong();
        } catch (IllegalStateException e) {
            System.err.println("Loi thuc hien cong viec ky su xay dung: " + e.getMessage());
        }
    }

    @Override
    public void hienThiThongTin() {
        try {
            validateTrangThaiCoBan();
            validateThongTinChuyenMon();
            System.out.println("=== KY SU XAY DUNG ===");
            super.hienThiThongTin();
            System.out.println("Chung chi hanh nghe: " + chungChiHanhNghe);
            System.out.println("Linh vuc cong trinh: " + linhVucCongTrinh);
            System.out.println("Du an phu trach: " + duAnPhuTrach);
            System.out.printf("Tong luong: %,.0f%n", tinhLuong());
        } catch (IllegalStateException e) {
            System.err.println("Loi hien thi thong tin ky su xay dung: " + e.getMessage());
        }
    }
}
