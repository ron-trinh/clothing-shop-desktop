
package Demo_App;


public class QuanLyTaiKhoanNhanVien {
    String MaTaiKhoanNhanVien;
    String TenDangNhapNhanVien;
    String MatKhauNhanVien;
    String MaNV;

    public QuanLyTaiKhoanNhanVien() {
    }

    public QuanLyTaiKhoanNhanVien(String MaTaiKhoanNhanVien, String TenDangNhapNhanVien, String MatKhauNhanVien, String MaNV) {
        this.MaTaiKhoanNhanVien = MaTaiKhoanNhanVien;
        this.TenDangNhapNhanVien = TenDangNhapNhanVien;
        this.MatKhauNhanVien = MatKhauNhanVien;
        this.MaNV = MaNV;
    }

    public String getMaTaiKhoanNhanVien() {
        return MaTaiKhoanNhanVien;
    }

    public void setMaTaiKhoanNhanVien(String MaTaiKhoanNhanVien) {
        this.MaTaiKhoanNhanVien = MaTaiKhoanNhanVien;
    }

    public String getTenDangNhapNhanVien() {
        return TenDangNhapNhanVien;
    }

    public void setTenDangNhapNhanVien(String TenDangNhapNhanVien) {
        this.TenDangNhapNhanVien = TenDangNhapNhanVien;
    }

    public String getMatKhauNhanVien() {
        return MatKhauNhanVien;
    }

    public void setMatKhauNhanVien(String MatKhauNhanVien) {
        this.MatKhauNhanVien = MatKhauNhanVien;
    }

    public String getMaNV() {
        return MaNV;
    }

    public void setMaNV(String MaNV) {
        this.MaNV = MaNV;
    }
    
}
