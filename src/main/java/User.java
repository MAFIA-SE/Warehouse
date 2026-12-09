import java.util.Arrays;

public class User {
    private final int id;
    private String firstName;
    private String lastName;
    private String email;
    private String gender;
    private String password;
    private Product[] products = new Product[]{};

    public User(String firstName, String lastName, String email, String gender, String password) {
        this.id = GeneratorId.generateUserId();
        this.firstName = firstName;
        this.lastName = lastName;
        setEmail(email);
        this.gender = gender;
        setPassword(password);
    }

    public void addProduct(Product product) {
        if (product == null) {
            throw new IllegalArgumentException("Product cannot be null.");
        }
        Product[] updated = Arrays.copyOf(products, products.length + 1);
        updated[updated.length - 1] = product;
        this.products = updated;
    }

    public void showProducts() {
        if (products.length == 0) {
            System.out.println("No products in this account yet.");
            return;
        }
        for (Product product : products) {
            System.out.println(product);
        }
    }

    public int getId() {
        return id;
    }

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public String getGender() {
        return gender;
    }

    public void setGender(String gender) {
        this.gender = gender;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        CheckAccount.checkGmail(email);
        this.email = email;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        CheckAccount.checkPassword(password);
        this.password = password;
    }

    public Product[] getProducts() {
        return products;
    }

    public void setProducts(Product[] products) {
        if (products == null) {
            throw new IllegalArgumentException("Products array cannot be null.");
        }
        this.products = products;
    }

    @Override
    public String toString() {
        return "User{" +
                "id=" + id +
                ", firstName='" + firstName + '\'' +
                ", lastName='" + lastName + '\'' +
                ", email='" + email + '\'' +
                ", gender='" + gender + '\'' +
                ", productsCount=" + products.length +
                '}';
    }
}