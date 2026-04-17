
package poly.quanlyquanao.dao;

import java.util.List;
import poly.quanlyquanao.entity.ReportEmployee;
import poly.quanlyquanao.entity.ReportProduct;
import poly.quanlyquanao.entity.ReportRevenue;


public interface ReportDAO {
    List<ReportRevenue> getRevenue();
    List<ReportEmployee> getEmployeeReport();
    List<ReportProduct> getProductReport();
    List<String> getEmployeeNames();
    List<ReportEmployee> getEmployeeReportByName(String name);
    public List<ReportRevenue> getRevenueBetween(String fromDate, String toDate);
    public double getTotalRevenueBetween(String fromDate, String toDate);
}
