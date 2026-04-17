package poly.quanlyquanao.entity;

import java.util.Date;

public class Product {
    private String productId;
    private String productName;
    private int categoryId;
    private double importPrice;
    private double exportPrice;
    private String description;
    private String size;
    private Date productionDate;
    private int quantity;
    private String image;


    public Product() {}

    public Product(String productId, String productName, int categoryId, double importPrice, double exportPrice, String description, String size, Date productionDate, int quantity, String image) {
        this.productId = productId;
        this.productName = productName;
        this.categoryId = categoryId;
        this.importPrice = importPrice;
        this.exportPrice = exportPrice;
        this.description = description;
        this.size = size;
        this.productionDate = productionDate;
        this.quantity = quantity;
        this.image = image;
    }

    public String getProductId() { return productId; }
    public void setProductId(String productId) { this.productId = productId; }

    public String getProductName() { return productName; }
    public void setProductName(String productName) { this.productName = productName; }

    public int getCategoryId() { return categoryId; }
    public void setCategoryId(int categoryId) { this.categoryId = categoryId; }

    public double getImportPrice() { return importPrice; }
    public void setImportPrice(double importPrice) { this.importPrice = importPrice; }

    public double getExportPrice() { return exportPrice; }
    public void setExportPrice(double exportPrice) { this.exportPrice = exportPrice; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public String getSize() { return size; }
    public void setSize(String size) { this.size = size; }

    public Date getProductionDate() { return productionDate; }
    public void setProductionDate(Date productionDate) { this.productionDate = productionDate; }

    public int getQuantity() { return quantity; }
    public void setQuantity(int quantity) { this.quantity = quantity; }

    public String getImage() {
    return image;
}

public void setImage(String image) {
    this.image = image;
}
}
