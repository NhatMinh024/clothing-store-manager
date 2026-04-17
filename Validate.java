package poly.quanlyquanao.util;

public class Validate {
    public static boolean isPhoneNumber(String phone) {
        return phone != null && phone.matches("0\\d{9}");
    }

    public static boolean isEmail(String email) {
        return email != null && email.matches("^\\w+@\\w+(\\.\\w+){1,2}$");
    }

    public static boolean isEmpty(String text) {
        return text == null || text.trim().isEmpty();
    }
}


