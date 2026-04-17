package poly.quanlyquanao.entity;

public class BillDetail {
    private String sohd;
    private String masanpham;
    private String sanpham;
    private double dongia;
    private int soluong;
    private String size;
    private double tongtien;

    public BillDetail() {}

    public BillDetail(String sohd, String masanpham, String sanpham, double dongia, int soluong, String size, double tongtien) {
        this.sohd = sohd;
        this.masanpham = masanpham;
        this.sanpham = sanpham;
        this.dongia = dongia;
        this.soluong = soluong;
        this.size = size;
        this.tongtien = tongtien;
    }

    public String getSohd() {
        return sohd;
    }

    public void setSohd(String sohd) {
        this.sohd = sohd;
    }

    public String getMasanpham() {
        return masanpham;
    }

    public void setMasanpham(String masanpham) {
        this.masanpham = masanpham;
    }

    public String getSanpham() {
        return sanpham;
    }

    public void setSanpham(String sanpham) {
        this.sanpham = sanpham;
    }

    public double getDongia() {
        return dongia;
    }

    public void setDongia(double dongia) {
        this.dongia = dongia;
    }

    public int getSoluong() {
        return soluong;
    }

    public void setSoluong(int soluong) {
        this.soluong = soluong;
    }

    public String getSize() {
        return size;
    }

    public void setSize(String size) {
        this.size = size;
    }

    public double getTongtien() {
        return tongtien;
    }

    public void setTongtien(double tongtien) {
        this.tongtien = tongtien;
    }
}