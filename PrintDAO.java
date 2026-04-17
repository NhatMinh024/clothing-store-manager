package poly.quanlyquanao.dao;

import java.util.List;
import poly.quanlyquanao.entity.Print;

public interface PrintDAO {
    void insert(Print entity);
    List<Print> findAll();
    List<Print> findByMaHD(String maHD);
}