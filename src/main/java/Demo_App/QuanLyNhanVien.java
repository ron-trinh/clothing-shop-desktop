
package Demo_App;
import java.util.Date;

public class QuanLyNhanVien {
    public String MaNV;
    public String HoTen;
    public String ChucVu;
    public String SoDT;
    public String Email;
    public String DiaChi;
    public Date NgayBatDauLamViec;
    public int Luong;

    public QuanLyNhanVien() {
    }

    public QuanLyNhanVien(String MaNV, String HoTen, String ChucVu, String SoDT, String Email, String DiaChi, Date NgayBatDauLamViec, int Luong) {
        this.MaNV = MaNV;
        this.HoTen = HoTen;
        this.ChucVu = ChucVu;
        this.SoDT = SoDT;
        this.Email = Email;
        this.DiaChi = DiaChi;
        this.NgayBatDauLamViec = NgayBatDauLamViec;
        this.Luong = Luong;
    }

    public String getMaNV() {
        return MaNV;
    }

    public void setMaNV(String MaNV) {
        this.MaNV = MaNV;
    }

    public String getHoTen() {
        return HoTen;
    }

    public void setHoTen(String HoTen) {
        this.HoTen = HoTen;
    }

    public String getChucVu() {
        return ChucVu;
    }

    public void setChucVu(String ChucVu) {
        this.ChucVu = ChucVu;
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

    public Date getNgayBatDauLamViec() {
        return NgayBatDauLamViec;
    }

    public void setNgayBatDauLamViec(Date NgayBatDauLamViec) {
        this.NgayBatDauLamViec = NgayBatDauLamViec;
    }

    public int getLuong() {
        return Luong;
    }

    public void setLuong(int Luong) {
        this.Luong = Luong;
    }

    

    
    
}
