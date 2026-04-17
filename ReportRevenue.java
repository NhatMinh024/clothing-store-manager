
package poly.quanlyquanao.entity;

import java.util.Date;


public class ReportRevenue {
    private Date ngayLap;
    private int tongSanPham;
    private double tongTien;
    private String maNhanVien;
    private String tenNhanVien;

    public ReportRevenue() {
    }

    public ReportRevenue(Date ngayLap, int tongSanPham, double tongTien, String maNhanVien, String tenNhanVien) {
        this.ngayLap = ngayLap;
        this.tongSanPham = tongSanPham;
        this.tongTien = tongTien;
        this.maNhanVien = maNhanVien;
        this.tenNhanVien = tenNhanVien;
    }

    public Date getNgayLap() {
        return ngayLap;
    }

    public void setNgayLap(Date ngayLap) {
        this.ngayLap = ngayLap;
    }

    public int getTongSanPham() {
        return tongSanPham;
    }

    public void setTongSanPham(int tongSanPham) {
        this.tongSanPham = tongSanPham;
    }

    public double getTongTien() {
        return tongTien;
    }

    public void setTongTien(double tongTien) {
        this.tongTien = tongTien;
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
}
