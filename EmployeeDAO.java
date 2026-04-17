
package poly.quanlyquanao.dao;

import java.util.List;
import poly.quanlyquanao.entity.Employee;

public interface EmployeeDAO {
    void insert(Employee emp);
    void update(Employee emp);
    void delete(String empId);
    List<Employee> selectAll();
    Employee selectById(String empId);
}
