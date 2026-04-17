package poly.quanlyquanao.util;

import java.sql.*;

public class XJdbc {
    private static final String DRIVER = "com.microsoft.sqlserver.jdbc.SQLServerDriver";
    private static final String DB_URL = "jdbc:sqlserver://localhost;database=QUANLYCUAHANG;encrypt=true;trustServerCertificate=true;";
    private static final String USERNAME = "sa";
    private static final String PASSWORD = "Minh112233@";

    static {
        try {
            Class.forName(DRIVER);
        } catch (ClassNotFoundException e) {
            throw new RuntimeException("Không tìm thấy driver SQL Server!", e);
        }
    }

    // Mở kết nối mới mỗi lần gọi
    public static Connection openConnection() throws SQLException {
        return DriverManager.getConnection(DB_URL, USERNAME, PASSWORD);
    }

    // Thực thi INSERT, UPDATE, DELETE
    public static int executeUpdate(String sql, Object... args) {
        try (
            Connection conn = openConnection();
            PreparedStatement stmt = prepareStatement(conn, sql, args)
        ) {
            return stmt.executeUpdate();
        } catch (SQLException e) {
            System.err.println("Lỗi thực thi câu lệnh: " + sql);
            System.err.println("Chi tiết lỗi: " + e.getMessage());
            e.printStackTrace(); // GỢI Ý: xóa sau khi debug xong
            throw new RuntimeException("Lỗi thực thi câu lệnh: " + sql, e);
        }
    }

    // Truy vấn SELECT trả về ResultSet
    public static ResultSet executeQuery(String sql, Object... args) {
        try {
            Connection conn = openConnection(); // Phải giữ kết nối mở để dùng ResultSet
            PreparedStatement stmt = prepareStatement(conn, sql, args);
            return stmt.executeQuery();
        } catch (SQLException e) {
            throw new RuntimeException("Lỗi truy vấn: " + sql, e);
        }
    }

    // Lấy giá trị đơn
    @SuppressWarnings("unchecked")
    public static <T> T getValue(String sql, Object... args) {
        try (
            Connection conn = openConnection();
            PreparedStatement stmt = prepareStatement(conn, sql, args);
            ResultSet rs = stmt.executeQuery()
        ) {
            if (rs.next()) {
                return (T) rs.getObject(1);
            }
            return null;
        } catch (SQLException e) {
            throw new RuntimeException("Lỗi truy vấn đơn giá trị: " + sql, e);
        }
    }

    // Chuẩn bị PreparedStatement
    private static PreparedStatement prepareStatement(Connection conn, String sql, Object... args) throws SQLException {
        PreparedStatement stmt = sql.trim().startsWith("{")
                ? conn.prepareCall(sql)
                : conn.prepareStatement(sql);
        for (int i = 0; i < args.length; i++) {
            stmt.setObject(i + 1, args[i]);
        }
        return stmt;
    }

    // Trường hợp bạn muốn lấy sẵn PreparedStatement (ít dùng)
    public static PreparedStatement prepareStatement(String sql, Object... args) {
        try {
            Connection conn = openConnection();
            return prepareStatement(conn, sql, args);
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
    
}

