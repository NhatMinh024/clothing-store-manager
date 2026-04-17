
package poly.quanlyquanao.entity;

public class ReportProduct {
     private String maSanPham;
    private String tenSanPham;
    private String chiTietSanPham;
    private String size;
    private int tongSanPham;
    private int soLuongBan;
    private int soLuongCon;

    public ReportProduct() {
    }

    public ReportProduct(String maSanPham, String tenSanPham, String chiTietSanPham, String size, int tongSanPham, int soLuongBan, int soLuongCon) {
        this.maSanPham = maSanPham;
        this.tenSanPham = tenSanPham;
        this.chiTietSanPham = chiTietSanPham;
        this.size = size;
        this.tongSanPham = tongSanPham;
        this.soLuongBan = soLuongBan;
        this.soLuongCon = soLuongCon;
    }

    public String getMaSanPham() {
        return maSanPham;
    }

    public void setMaSanPham(String maSanPham) {
        this.maSanPham = maSanPham;
    }

    public String getTenSanPham() {
        return tenSanPham;
    }

    public void setTenSanPham(String tenSanPham) {
        this.tenSanPham = tenSanPham;
    }

    public String getChiTietSanPham() {
        return chiTietSanPham;
    }

    public void setChiTietSanPham(String chiTietSanPham) {
        this.chiTietSanPham = chiTietSanPham;
    }

    public String getSize() {
        return size;
    }

    public void setSize(String size) {
        this.size = size;
    }

    public int getTongSanPham() {
        return tongSanPham;
    }

    public void setTongSanPham(int tongSanPham) {
        this.tongSanPham = tongSanPham;
    }

    public int getSoLuongBan() {
        return soLuongBan;
    }

    public void setSoLuongBan(int soLuongBan) {
        this.soLuongBan = soLuongBan;
    }

    public int getSoLuongCon() {
        return soLuongCon;
    }

    public void setSoLuongCon(int soLuongCon) {
        this.soLuongCon = soLuongCon;
    }
}
