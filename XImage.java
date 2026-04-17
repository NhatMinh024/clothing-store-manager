package poly.quanlyquanao.util;

import java.io.File;
import java.io.IOException;
import javax.imageio.ImageIO;
import javax.swing.ImageIcon;

public class XImage {
    public static final String LOGO_DIR = "logos";

    public static void save(File src) {
        File dir = new File(LOGO_DIR);
        if (!dir.exists()) {
            dir.mkdirs();
        }
        File dest = new File(dir, src.getName());
        try {
            ImageIO.write(ImageIO.read(src), "png", dest);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    public static ImageIcon read(String fileName) {
        File path = new File(LOGO_DIR, fileName);
        if (path.exists()) {
            return new ImageIcon(path.getAbsolutePath());
        }
        return null;
    }
}
