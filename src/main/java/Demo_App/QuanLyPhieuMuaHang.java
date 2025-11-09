
package Demo_App;

import java.util.Date;


public class QuanLyPhieuMuaHang {
    
    public String MaPhieuMuaHang;
    public String MaChiTietPhieuMua;
    public String MaKH;
    public String MaSP;
    public String SanPhamMua;
    public int SoLuongMua;
    public String PhuongThucThanhToan;
    public int TongGiaTri;
    public Date NgayDatHang;
    public String TrangThaiDonHang;

    public QuanLyPhieuMuaHang() {
    }

    public QuanLyPhieuMuaHang(String MaPhieuMuaHang, String MaChiTietPhieuMua, String MaKH, String MaSP, String SanPhamMua, int SoLuongMua, String PhuongThucThanhToan, int TongGiaTri, Date NgayDatHang, String TrangThaiDonHang) {
        this.MaPhieuMuaHang = MaPhieuMuaHang;
        this.MaChiTietPhieuMua = MaChiTietPhieuMua;
        this.MaKH = MaKH;
        this.MaSP = MaSP;
        this.SanPhamMua = SanPhamMua;
        this.SoLuongMua = SoLuongMua;
        this.PhuongThucThanhToan = PhuongThucThanhToan;
        this.TongGiaTri = TongGiaTri;
        this.NgayDatHang = NgayDatHang;
        this.TrangThaiDonHang = TrangThaiDonHang;
    }

    public String getMaPhieuMuaHang() {
        return MaPhieuMuaHang;
    }

    public void setMaPhieuMuaHang(String MaPhieuMuaHang) {
        this.MaPhieuMuaHang = MaPhieuMuaHang;
    }

    public String getMaChiTietPhieuMua() {
        return MaChiTietPhieuMua;
    }

    public void setMaChiTietPhieuMua(String MaChiTietPhieuMua) {
        this.MaChiTietPhieuMua = MaChiTietPhieuMua;
    }

    public String getMaKH() {
        return MaKH;
    }

    public void setMaKH(String MaKH) {
        this.MaKH = MaKH;
    }

    public String getMaSP() {
        return MaSP;
    }

    public void setMaSP(String MaSP) {
        this.MaSP = MaSP;
    }

    public String getSanPhamMua() {
        return SanPhamMua;
    }

    public void setSanPhamMua(String SanPhamMua) {
        this.SanPhamMua = SanPhamMua;
    }

    public int getSoLuongMua() {
        return SoLuongMua;
    }

    public void setSoLuongMua(int SoLuongMua) {
        this.SoLuongMua = SoLuongMua;
    }

    public String getPhuongThucThanhToan() {
        return PhuongThucThanhToan;
    }

    public void setPhuongThucThanhToan(String PhuongThucThanhToan) {
        this.PhuongThucThanhToan = PhuongThucThanhToan;
    }

    public int getTongGiaTri() {
        return TongGiaTri;
    }

    public void setTongGiaTri(int TongGiaTri) {
        this.TongGiaTri = TongGiaTri;
    }

    public Date getNgayDatHang() {
        return NgayDatHang;
    }

    public void setNgayDatHang(Date NgayDatHang) {
        this.NgayDatHang = NgayDatHang;
    }

    public String getTrangThaiDonHang() {
        return TrangThaiDonHang;
    }

    public void setTrangThaiDonHang(String TrangThaiDonHang) {
        this.TrangThaiDonHang = TrangThaiDonHang;
    }
    
    
    
    
}
