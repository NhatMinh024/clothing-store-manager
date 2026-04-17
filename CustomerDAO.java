package poly.quanlyquanao.dao;

import java.util.List;
import poly.quanlyquanao.entity.Customer;

public interface CustomerDAO {
    void insert(Customer customer);

    void update(Customer customer);

    void delete(String customerId);

    List<Customer> selectAll();

    Customer selectById(String customerId);

    String getCustomerNameById(String customerId);
}
