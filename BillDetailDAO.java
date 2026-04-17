package poly.quanlyquanao.dao;

import java.util.List;
import poly.quanlyquanao.entity.BillDetail;

public interface BillDetailDAO {
    void insert(BillDetail bd);
    void update(BillDetail bd);
    void delete(String sohd, String masanpham);
    List<BillDetail> selectAll();
    List<BillDetail> selectBySoHD(String sohd);}
