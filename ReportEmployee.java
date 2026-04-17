
package poly.quanlyquanao.entity;

import java.util.Date;

public class ReportEmployee {
    private Date ngayLap;
    private String soHoaDon;
    private double tongHoaDon;
    private double tongTienBanRa;
    private double tongTienThuVe;
    private String maNhanVien;
    private String tenNhanVien;
    private String sanPham;
    private double giaNhap;
    private double giaBan;
    private int soLuong;

    public ReportEmployee() {
    }

    public ReportEmployee(Date ngayLap, String soHoaDon, double tongHoaDon, double tongTienBanRa, double tongTienThuVe,
                           String maNhanVien, String tenNhanVien, String sanPham, double giaNhap, double giaBan, int soLuong) {
        this.ngayLap = ngayLap;
        this.soHoaDon = soHoaDon;
        this.tongHoaDon = tongHoaDon;
        this.tongTienBanRa = tongTienBanRa;
        this.tongTienThuVe = tongTienThuVe;
        this.maNhanVien = maNhanVien;
        this.tenNhanVien = tenNhanVien;
        this.sanPham = sanPham;
        this.giaNhap = giaNhap;
        this.giaBan = giaBan;
        this.soLuong = soLuong;
    }

    public Date getNgayLap() {
        return ngayLap;
    }

    public void setNgayLap(Date ngayLap) {
        this.ngayLap = ngayLap;
    }

    public String getSoHoaDon() {
    return soHoaDon;
}

    public void setSoHoaDon(String soHoaDon) {
        this.soHoaDon = soHoaDon;
    }
    public double getTongHoaDon() {
        return tongHoaDon;
    }

    public void setTongHoaDon(double tongHoaDon) {
        this.tongHoaDon = tongHoaDon;
    }

    public double getTongTienBanRa() {
        return tongTienBanRa;
    }

    public void setTongTienBanRa(double tongTienBanRa) {
        this.tongTienBanRa = tongTienBanRa;
    }

    public double getTongTienThuVe() {
        return tongTienThuVe;
    }

    public void setTongTienThuVe(double tongTienThuVe) {
        this.tongTienThuVe = tongTienThuVe;
    }

    public String getMaNhanVien() {
        return maNhanVien;
    }

    public void setMaNhanVien(String maNhanVien) {
        this.maNhanVien = maNhanVien;
    }

    public String getTenNhanVien() {
        return tenNhanVien;
    }

    public void setTenNhanVien(String tenNhanVien) {
        this.tenNhanVien = tenNhanVien;
    }

    public String getSanPham() {
        return sanPham;
    }

    public void setSanPham(String sanPham) {
        this.sanPham = sanPham;
    }

    public double getGiaNhap() {
        return giaNhap;
    }

    public void setGiaNhap(double giaNhap) {
        this.giaNhap = giaNhap;
    }

    public double getGiaBan() {
        return giaBan;
    }

    public void setGiaBan(double giaBan) {
        this.giaBan = giaBan;
    }

    public int getSoLuong() {
        return soLuong;
    }

    public void setSoLuong(int soLuong) {
        this.soLuong = soLuong;
    }
}
