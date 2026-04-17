package poly.quanlyquanao.util;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;

public class XDate {
    static SimpleDateFormat formatter = new SimpleDateFormat("dd/MM/yyyy");

    public static Date toDate(String date) throws ParseException {
        return formatter.parse(date);
    }

    public static String toString(Date date) {
        return formatter.format(date);
    }

    public static Date now() {
        return new Date();
    }
}


