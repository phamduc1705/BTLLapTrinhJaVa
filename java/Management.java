import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Scanner;
import java.util.Set;

public class Management implements IManagement {
    private final List<KySu> danhSachKySu;
    private final Scanner scanner;

    public Management() {
        this(new Scanner(System.in));
    }

    public Management(Scanner scanner) {
        if (scanner == null) {
            throw new IllegalArgumentException("Scanner khong duoc null.");
        }
        this.danhSachKySu = new ArrayList<>();
        this.scanner = scanner;
    }

    private static boolean tonTaiMa(List<KySu> danhSach, String maKySu) {
        for (KySu ks : danhSach) {
            if (ks.getMaKySu().equalsIgnoreCase(maKySu)) {
                return true;
            }
        }
        return false;
    }

    private int nhapSoLuongHopLe() {
        while (true) {
            System.out.print("Nhap so luong ky su: ");
            if (!scanner.hasNextLine()) {
                throw new IllegalStateException("Khong doc duoc du lieu tu ban phim.");
            }
            String line = scanner.nextLine().trim();
            try {
                int soLuong = Integer.parseInt(line);
                if (soLuong < 0) {
                    System.err.println("So luong khong duoc am. Vui long nhap lai!");
                    continue;
                }
                return soLuong;
            } catch (NumberFormatException e) {
                System.err.println("Vui long nhap mot so nguyen hop le!");
            }
        }
    }

    private KySu nhapMotKySu(List<KySu> danhSachKiemTraTrung) {
        KySu kySu = chonLoaiKySu();
        kySu.nhapThongTin(scanner);
        while (tonTaiMa(danhSachKiemTraTrung, kySu.getMaKySu())) {
            System.err.println("Ma ky su '" + kySu.getMaKySu() + "' da ton tai trong danh sach.");
            KySu.nhapTruong(scanner, "Nhap lai ma ky su khac: ", kySu::setMaKySu);
        }
        return kySu;
    }

    private KySu chonLoaiKySu() {
        while (true) {
            System.out.println("Chon loai ky su:");
            System.out.println("  1. Ky su phan mem");
            System.out.println("  2. Ky su xay dung");
            System.out.print("Lua chon (1/2): ");
            if (!scanner.hasNextLine()) {
                throw new IllegalStateException("Khong doc duoc du lieu tu ban phim.");
            }
            String choice = scanner.nextLine().trim();
            if ("1".equals(choice)) {
                return new KySuPhanMem();
            }
            if ("2".equals(choice)) {
                return new KySuXayDung();
            }
            System.err.println("Lua chon khong hop le. Vui long chon 1 hoac 2!");
        }
    }

    private static Path chuanHoaDuongDanGhi(String duongDan) throws IOException {
        String trimmed = KySu.validateNonBlank(duongDan, "Duong dan file");
        Path path = Paths.get(trimmed);
        Path parent = path.getParent();
        if (parent != null && !Files.exists(parent)) {
            Files.createDirectories(parent);
        }
        return path;
    }

    private static Path chuanHoaDuongDanDoc(String duongDan) throws IOException {
        String trimmed = KySu.validateNonBlank(duongDan, "Duong dan file");
        Path path = Paths.get(trimmed);
        if (!Files.exists(path)) {
            throw new FileNotFoundException("Khong tim thay file: " + path.toAbsolutePath());
        }
        if (!Files.isRegularFile(path)) {
            throw new IOException("Duong dan khong phai la tep tin hop le: " + path.toAbsolutePath());
        }
        return path;
    }

    private static void kiemTraDanhSachHopLe(List<KySu> danhSach) {
        Set<String> maDaGap = new HashSet<>();
        for (KySu ks : danhSach) {
            if (ks == null) {
                throw new IllegalArgumentException("Danh sach chua phan tu null.");
            }
            ks.validateHopLe();
            String maKey = ks.getMaKySu().toLowerCase();
            if (!maDaGap.add(maKey)) {
                throw new IllegalArgumentException("Trung ma ky su trong du lieu: " + ks.getMaKySu());
            }
        }
    }

    @Override
    public void nhapMoiDanhSach() {
        int soLuong = nhapSoLuongHopLe();
        List<KySu> danhSachMoi = new ArrayList<>();
        for (int i = 0; i < soLuong; i++) {
            System.out.println("\n--- Nhap thong tin ky su thu " + (i + 1) + "/" + soLuong + " ---");
            danhSachMoi.add(nhapMotKySu(danhSachMoi));
        }
        danhSachKySu.clear();
        danhSachKySu.addAll(danhSachMoi);
        System.out.println("Da nhap moi danh sach gom " + danhSachKySu.size() + " ky su.");
    }

    @Override
    public void themPhanTu() {
        System.out.println("\n--- Them ky su moi ---");
        KySu kySuMoi = nhapMotKySu(danhSachKySu);
        danhSachKySu.add(kySuMoi);
        System.out.println("Da them ky su '" + kySuMoi.getMaKySu() + "' vao danh sach.");
    }

    @Override
    public void themPhanTu(KySu kySu) {
        if (kySu == null) {
            throw new IllegalArgumentException("Doi tuong ky su khong duoc null.");
        }
        kySu.validateHopLe();
        if (tonTaiMa(danhSachKySu, kySu.getMaKySu())) {
            throw new IllegalArgumentException("Ma ky su da ton tai: " + kySu.getMaKySu());
        }
        danhSachKySu.add(kySu);
    }

    @Override
    public boolean xoaPhanTu(String maKySu) {
        String trimmed = KySu.validateNonBlank(maKySu, "Ma ky su");
        Iterator<KySu> iterator = danhSachKySu.iterator();
        while (iterator.hasNext()) {
            KySu ks = iterator.next();
            if (ks.getMaKySu().equalsIgnoreCase(trimmed)) {
                iterator.remove();
                return true;
            }
        }
        return false;
    }

    @Override
    public KySu timKiemTheoMa(String maKySu) {
        if (maKySu == null || maKySu.trim().isEmpty()) {
            return null;
        }
        String trimmed = maKySu.trim();
        for (KySu ks : danhSachKySu) {
            if (ks.getMaKySu().equalsIgnoreCase(trimmed)) {
                return ks;
            }
        }
        return null;
    }

    @Override
    public void inDanhSach() {
        if (danhSachKySu.isEmpty()) {
            System.out.println("Danh sach ky su dang trong.");
            return;
        }
        System.out.println("\n=== DANH SACH KY SU (" + danhSachKySu.size() + " nguoi) ===");
        double tongLuong = 0;
        for (int i = 0; i < danhSachKySu.size(); i++) {
            KySu ks = danhSachKySu.get(i);
            System.out.println("\n[" + (i + 1) + "]");
            ks.hienThiThongTin();
            tongLuong += ks.tinhLuong();
        }
        System.out.printf("%nTong quy luong: %,.0f%n", tongLuong);
    }

    @Override
    public void thucHienCongViec() {
        if (danhSachKySu.isEmpty()) {
            System.out.println("Danh sach ky su dang trong.");
            return;
        }
        System.out.println("\n=== THUC HIEN CONG VIEC ===");
        for (KySu ks : danhSachKySu) {
            ks.lamViec();
            System.out.println();
        }
    }

    @Override
    public void ghiDanhSachRaFileVanBan(String duongDan) throws IOException {
        Path path = chuanHoaDuongDanGhi(duongDan);
        List<String> lines = new ArrayList<>(danhSachKySu.size());
        for (KySu ks : danhSachKySu) {
            lines.add(ks.toTextRecord());
        }
        try (BufferedWriter writer = Files.newBufferedWriter(path, StandardCharsets.UTF_8)) {
            for (String line : lines) {
                writer.write(line);
                writer.newLine();
            }
        }
    }

    @Override
    public void taiDanhSachTuFileVanBan(String duongDan) throws IOException {
        Path path = chuanHoaDuongDanDoc(duongDan);
        List<KySu> loaded = new ArrayList<>();
        try (BufferedReader reader = Files.newBufferedReader(path, StandardCharsets.UTF_8)) {
            String line;
            int lineNumber = 0;
            while ((line = reader.readLine()) != null) {
                lineNumber++;
                if (line.trim().isEmpty()) {
                    continue;
                }
                try {
                    loaded.add(KySu.fromTextRecord(line));
                } catch (IllegalArgumentException | IllegalStateException e) {
                    throw new IOException("Loi doc file van ban o dong " + lineNumber + ": " + e.getMessage(), e);
                }
            }
        }
        try {
            kiemTraDanhSachHopLe(loaded);
        } catch (IllegalArgumentException | IllegalStateException e) {
            throw new IOException("Du lieu trong file van ban khong hop le: " + e.getMessage(), e);
        }
        danhSachKySu.clear();
        danhSachKySu.addAll(loaded);
    }

    @Override
    public void ghiDanhSachRaFileNhiPhan(String duongDan) throws IOException {
        Path path = chuanHoaDuongDanGhi(duongDan);
        kiemTraDanhSachHopLe(danhSachKySu);
        try (ObjectOutputStream oos = new ObjectOutputStream(
                new BufferedOutputStream(Files.newOutputStream(path)))) {
            oos.writeObject(new ArrayList<>(danhSachKySu));
        }
    }

    @Override
    public void taiDanhSachTuFileNhiPhan(String duongDan) throws IOException {
        Path path = chuanHoaDuongDanDoc(duongDan);
        Object obj;
        try (ObjectInputStream ois = new ObjectInputStream(
                new BufferedInputStream(Files.newInputStream(path)))) {
            obj = ois.readObject();
        } catch (ClassNotFoundException | ClassCastException e) {
            throw new IOException("Du lieu lop trong file nhi phan khong tuong thich.", e);
        }

        if (!(obj instanceof List<?> rawList)) {
            throw new IOException("Dinh dang du lieu trong file nhi phan khong phai danh sach.");
        }

        List<KySu> loaded = new ArrayList<>(rawList.size());
        for (Object item : rawList) {
            if (!(item instanceof KySu ks)) {
                throw new IOException("File nhi phan chua phan tu khong phai doi tuong KySu.");
            }
            loaded.add(ks);
        }

        try {
            kiemTraDanhSachHopLe(loaded);
        } catch (IllegalArgumentException | IllegalStateException e) {
            throw new IOException("Du lieu trong file nhi phan khong hop le: " + e.getMessage(), e);
        }

        danhSachKySu.clear();
        danhSachKySu.addAll(loaded);
    }

    @Override
    public List<KySu> getDanhSach() {
        return Collections.unmodifiableList(danhSachKySu);
    }
}
