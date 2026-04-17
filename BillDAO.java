package poly.quanlyquanao.dao;

import java.util.List;
import poly.quanlyquanao.entity.Bill;

public interface BillDAO {
    int insert(Bill bill);
    int update(Bill bill);
    int delete(String sohd);
    Bill selectById(String sohd);
    List<Bill> selectAll();
}
