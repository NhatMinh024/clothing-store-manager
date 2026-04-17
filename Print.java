package poly.quanlyquanao.entity;

import java.util.Date;

public class Print {
    private Integer id;
    private String maHD;
    private Date ngayIn;
    private String nguoiIn;
    private String noiDung;

    public Print() {
    }

    public Print(Integer id, String maHD, Date ngayIn, String nguoiIn, String noiDung) {
        this.id = id;
        this.maHD = maHD;
        this.ngayIn = ngayIn;
        this.nguoiIn = nguoiIn;
        this.noiDung = noiDung;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getMaHD() {
        return maHD;
    }

    public void setMaHD(String maHD) {
        this.maHD = maHD;
    }

    public Date getNgayIn() {
        return ngayIn;
    }

    public void setNgayIn(Date ngayIn) {
        this.ngayIn = ngayIn;
    }

    public String getNguoiIn() {
        return nguoiIn;
    }

    public void setNguoiIn(String nguoiIn) {
        this.nguoiIn = nguoiIn;
    }

    public String getNoiDung() {
        return noiDung;
    }

    public void setNoiDung(String noiDung) {
        this.noiDung = noiDung;
    }
}