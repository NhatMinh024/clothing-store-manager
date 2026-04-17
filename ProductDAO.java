package poly.quanlyquanao.dao;

import java.util.List;
import poly.quanlyquanao.entity.Product;

public interface ProductDAO {
    void insert(Product product);

    void update(Product product);

    void delete(String productId);

    Product findById(String productId);

    List<Product> findAll();

    List<Product> findByKeyword(String keyword);
}
