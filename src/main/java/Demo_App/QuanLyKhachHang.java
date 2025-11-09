
package Demo_App;


import java.util.Date;


public class QuanLyKhachHang {
    public String MaKH;
    public String HoTen;
    public Date Ngsinh;
    
    
    public String SoDT;
    public String Email;
    public String DiaChi;
    public Date NgayDangKy;

    public QuanLyKhachHang() {
    }

    public QuanLyKhachHang(String MaKH, String HoTen, Date Ngsinh, String SoDT, String Email, String DiaChi, Date NgayDangKy) {
        this.MaKH = MaKH;
        this.HoTen = HoTen;
        this.Ngsinh = Ngsinh;
        this.SoDT = SoDT;
        this.Email = Email;
        this.DiaChi = DiaChi;
        this.NgayDangKy = NgayDangKy;
    }

    public String getMaKH() {
        return MaKH;
    }

    public void setMaKH(String MaKH) {
        this.MaKH = MaKH;
    }

    public String getHoTen() {
        return HoTen;
    }

    public void setHoTen(String HoTen) {
        this.HoTen = HoTen;
    }

    public Date getNgsinh() {
        return Ngsinh;
    }

    public void setNgsinh(Date Ngsinh) {
        this.Ngsinh = Ngsinh;
    }

    public String getSoDT() {
        return SoDT;
    }

    public void setSoDT(String SoDT) {
        this.SoDT = SoDT;
    }

    public String getEmail() {
        return Email;
    }

    public void setEmail(String Email) {
        this.Email = Email;
    }

    public String getDiaChi() {
        return DiaChi;
    }

    public void setDiaChi(String DiaChi) {
        this.DiaChi = DiaChi;
    }

    public Date getNgayDangKy() {
        return NgayDangKy;
    }

    public void setNgayDangKy(Date NgayDangKy) {
        this.NgayDangKy = NgayDangKy;
    }
    

}
