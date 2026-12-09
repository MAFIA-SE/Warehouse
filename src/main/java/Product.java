import java.time.ZoneId;
import java.time.ZonedDateTime;

public abstract class Product {
    private final int id;
    private String name;
    private String description;
    private double price;
    private final ZonedDateTime createAt = ZonedDateTime.now(ZoneId.systemDefault());

    public Product(String name, String description, double price) {
        this.id = GeneratorId.generator();
        this.name = name;
        this.description = description;
        this.price = price;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public ZonedDateTime getCreateAt() {
        return createAt;
    }


    @Override
    public String toString() {
        return "Product{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", description='" + description + '\'' +
                ", price=" + price +
                ", createAt=" + createAt +
                '}';
    }
}
