
package Demo_App;

import java.util.Date;


public class QuanLyPhieuXuat {
    public String MaPhieuXuat;
    public String MaSP;
    public Date NgayXuatHang;
    public String ThongTinNguoiXuat;
    public int TongGiaTri;
    public String MaChiTietPhieuMua;
    public String MaNV;

    public QuanLyPhieuXuat() {
    }

    public QuanLyPhieuXuat(String MaPhieuXuat, String MaSP, Date NgayXuatHang, String ThongTinNguoiXuat, int TongGiaTri, String MaChiTietPhieuMua, String MaNV) {
        this.MaPhieuXuat = MaPhieuXuat;
        this.MaSP = MaSP;
        this.NgayXuatHang = NgayXuatHang;
        this.ThongTinNguoiXuat = ThongTinNguoiXuat;
        this.TongGiaTri = TongGiaTri;
        this.MaChiTietPhieuMua = MaChiTietPhieuMua;
        this.MaNV = MaNV;
    }

    public String getMaPhieuXuat() {
        return MaPhieuXuat;
    }

    public void setMaPhieuXuat(String MaPhieuXuat) {
        this.MaPhieuXuat = MaPhieuXuat;
    }

    public String getMaSP() {
        return MaSP;
    }

    public void setMaSP(String MaSP) {
        this.MaSP = MaSP;
    }

    public Date getNgayXuatHang() {
        return NgayXuatHang;
    }

    public void setNgayXuatHang(Date NgayXuatHang) {
        this.NgayXuatHang = NgayXuatHang;
    }

    public String getThongTinNguoiXuat() {
        return ThongTinNguoiXuat;
    }

    public void setThongTinNguoiXuat(String ThongTinNguoiXuat) {
        this.ThongTinNguoiXuat = ThongTinNguoiXuat;
    }

    public int getTongGiaTri() {
        return TongGiaTri;
    }

    public void setTongGiaTri(int TongGiaTri) {
        this.TongGiaTri = TongGiaTri;
    }

    public String getMaChiTietPhieuMua() {
        return MaChiTietPhieuMua;
    }

    public void setMaChiTietPhieuMua(String MaChiTietPhieuMua) {
        this.MaChiTietPhieuMua = MaChiTietPhieuMua;
    }

    public String getMaNV() {
        return MaNV;
    }

    public void setMaNV(String MaNV) {
        this.MaNV = MaNV;
    }
    
    
}
