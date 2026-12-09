import java.io.IOException;
import java.util.List;

public interface IManagement {
    void nhapMoiDanhSach();

    void themPhanTu();

    void themPhanTu(KySu kySu);

    boolean xoaPhanTu(String maKySu);

    KySu timKiemTheoMa(String maKySu);

    void inDanhSach();

    void thucHienCongViec();

    void ghiDanhSachRaFileVanBan(String duongDan) throws IOException;

    void taiDanhSachTuFileVanBan(String duongDan) throws IOException;

    void ghiDanhSachRaFileNhiPhan(String duongDan) throws IOException;

    void taiDanhSachTuFileNhiPhan(String duongDan) throws IOException;

    List<KySu> getDanhSach();
}
