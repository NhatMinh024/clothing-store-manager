package poly.quanlyquanao.entity;
    
import java.util.Date;


public class Bill {
    private String sohd;          // VARCHAR(20) - NOT NULL - PK
    private String manhanvien;    // VARCHAR(10) - NULL - FK
    private String nhanvienlap;   // NVARCHAR(50) - NULL
    private Date ngaylap;         // DATE - NULL
    private Integer makh;         // INT - NULL - FK

    public Bill() {
    }

    public Bill(String sohd, String manhanvien, String nhanvienlap, Date ngaylap, Integer makh) {
        this.sohd = sohd;
        this.manhanvien = manhanvien;
        this.nhanvienlap = nhanvienlap;
        this.ngaylap = ngaylap;
        this.makh = makh;
    }

    public String getSohd() {
        return sohd;
    }

    public void setSohd(String sohd) {
        this.sohd = sohd;
    }

    public String getManhanvien() {
        return manhanvien;
    }

    public void setManhanvien(String manhanvien) {
        this.manhanvien = manhanvien;
    }

    public String getNhanvienlap() {
        return nhanvienlap;
    }

    public void setNhanvienlap(String nhanvienlap) {
        this.nhanvienlap = nhanvienlap;
    }

    public Date getNgaylap() {
        return ngaylap;
    }

    public void setNgaylap(Date ngaylap) {
        this.ngaylap = ngaylap;
    }

    public Integer getMakh() {
        return makh;
    }

    public void setMakh(Integer makh) {
        this.makh = makh;
    }

    @Override
    public String toString() {
        return "Bill{" +
                "sohd='" + sohd + '\'' +
                ", manhanvien='" + manhanvien + '\'' +
                ", nhanvienlap='" + nhanvienlap + '\'' +
                ", ngaylap=" + ngaylap +
                ", makh=" + makh +
                '}';
    }
}
