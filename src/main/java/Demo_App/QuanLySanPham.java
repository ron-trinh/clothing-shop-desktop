
package Demo_App;

import java.util.Date;


public class QuanLySanPham {
    public String MaSP;
    public String TenSP;
    public int GiaBan;
    public String MoTaSP;
    public int SoLuongTonKho;
    public Date NgayNhapMoiNhat;
    public String MaLoai;
    public String TenLoai;
    public String MoTaLoaiHang;

    public QuanLySanPham() {
    }

    public QuanLySanPham(String MaSP, String TenSP, int GiaBan, String MoTaSP, int SoLuongTonKho, Date NgayNhapMoiNhat, String MaLoai, String TenLoai, String MoTaLoaiHang) {
        this.MaSP = MaSP;
        this.TenSP = TenSP;
        this.GiaBan = GiaBan;
        this.MoTaSP = MoTaSP;
        this.SoLuongTonKho = SoLuongTonKho;
        this.NgayNhapMoiNhat = NgayNhapMoiNhat;
        this.MaLoai = MaLoai;
        this.TenLoai = TenLoai;
        this.MoTaLoaiHang = MoTaLoaiHang;
    }

    public String getMaSP() {
        return MaSP;
    }

    public void setMaSP(String MaSP) {
        this.MaSP = MaSP;
    }

    public String getTenSP() {
        return TenSP;
    }

    public void setTenSP(String TenSP) {
        this.TenSP = TenSP;
    }

    public int getGiaBan() {
        return GiaBan;
    }

    public void setGiaBan(int GiaBan) {
        this.GiaBan = GiaBan;
    }

    public String getMoTaSP() {
        return MoTaSP;
    }

    public void setMoTaSP(String MoTaSP) {
        this.MoTaSP = MoTaSP;
    }

    public int getSoLuongTonKho() {
        return SoLuongTonKho;
    }

    public void setSoLuongTonKho(int SoLuongTonKho) {
        this.SoLuongTonKho = SoLuongTonKho;
    }

    public Date getNgayNhapMoiNhat() {
        return NgayNhapMoiNhat;
    }

    public void setNgayNhapMoiNhat(Date NgayNhapMoiNhat) {
        this.NgayNhapMoiNhat = NgayNhapMoiNhat;
    }

    public String getMaLoai() {
        return MaLoai;
    }

    public void setMaLoai(String MaLoai) {
        this.MaLoai = MaLoai;
    }

    public String getTenLoai() {
        return TenLoai;
    }

    public void setTenLoai(String TenLoai) {
        this.TenLoai = TenLoai;
    }

    public String getMoTaLoaiHang() {
        return MoTaLoaiHang;
    }

    public void setMoTaLoaiHang(String MoTaLoaiHang) {
        this.MoTaLoaiHang = MoTaLoaiHang;
    }
    
}
