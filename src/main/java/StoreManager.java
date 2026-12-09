import java.util.Arrays;

public class StoreManager {

    // 1. Add new Product
    public static Product[] addProduct(Product[] products, Product newProduct) {
        if (newProduct == null) {
            throw new IllegalArgumentException("Product cannot be null.");
        }
        Product[] base = (products == null) ? new Product[0] : products;
        Product[] updated = Arrays.copyOf(base, base.length + 1);
        updated[updated.length - 1] = newProduct;
        return updated;
    }

    // 2. Get all Products
    public static void printAllProducts(Product[] products) {
        if (products == null || products.length == 0) {
            System.out.println("No products found.");
            return;
        }
        for (Product product : products) {
            if (product != null) {
                System.out.println(product);
            }
        }
    }

    // 3. Get all Book
    public static void printAllBooks(Product[] products) {
        if (products == null || products.length == 0) {
            System.out.println("No books found.");
            return;
        }
        boolean found = false;
        for (Product product : products) {
            if (product instanceof Book) {
                System.out.println(product);
                found = true;
            }
        }
        if (!found) {
            System.out.println("No books found.");
        }
    }

    // 4. Get all Device
    public static void printAllDevices(Product[] products) {
        if (products == null || products.length == 0) {
            System.out.println("No devices found.");
            return;
        }
        boolean found = false;
        for (Product product : products) {
            if (product instanceof Device) {
                System.out.println(product);
                found = true;
            }
        }
        if (!found) {
            System.out.println("No devices found.");
        }
    }

    // 5. Delete product by ID
    public static Product[] deleteProductById(Product[] products, int targetId) {
        if (products == null || products.length == 0) {
            return new Product[0];
        }

        int matchCount = 0;
        for (Product product : products) {
            if (product != null && product.getId() == targetId) {
                matchCount++;
            }
        }

        if (matchCount == 0) {
            throw new IllegalArgumentException("Product with ID " + targetId + " not found.");
        }

        Product[] updated = new Product[products.length - matchCount];
        int index = 0;
        for (Product product : products) {
            if (product != null && product.getId() != targetId) {
                updated[index++] = product;
            }
        }
        return updated;
    }

    // 6. Delete products by IDs
    public static Product[] deleteProductsByIds(Product[] products, int[] targetIds) {
        if (products == null || products.length == 0) {
            return new Product[0];
        }
        if (targetIds == null || targetIds.length == 0) {
            return Arrays.copyOf(products, products.length);
        }

        int keptCount = 0;
        for (Product product : products) {
            if (product != null && !containsId(targetIds, product.getId())) {
                keptCount++;
            }
        }

        Product[] updated = new Product[keptCount];
        int index = 0;
        for (Product product : products) {
            if (product != null && !containsId(targetIds, product.getId())) {
                updated[index++] = product;
            }
        }
        return updated;
    }

    private static boolean containsId(int[] ids, int id) {
        for (int targetId : ids) {
            if (targetId == id) {
                return true;
            }
        }
        return false;
    }
}