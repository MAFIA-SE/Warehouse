import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        User[] users = new User[0];
        boolean running = true;

        while (running) {
            printAuthMenu();
            String choice = scanner.nextLine().trim().toLowerCase();

            switch (choice) {
                case "1", "register" -> {
                    try {
                        System.out.print("First name: ");
                        String firstName = scanner.nextLine().trim();

                        System.out.print("Last name: ");
                        String lastName = scanner.nextLine().trim();

                        System.out.print("Email (@gmail.com): ");
                        String email = scanner.nextLine().trim();

                        String gender;
                        while (true) {
                            System.out.print("Gender (Male/Female): ");
                            String input = scanner.nextLine().trim();
                            if (input.equalsIgnoreCase("male") || input.equalsIgnoreCase("female")) {
                                gender = input;
                                break;
                            }
                            System.out.println("Invalid gender. Enter Male or Female.");
                        }

                        System.out.print("Password: ");
                        String password = scanner.nextLine();

                        users = AuthManager.register(users, firstName, lastName, email, gender, password);
                        System.out.println("Registered successfully.");
                    } catch (IllegalArgumentException e) {
                        System.out.println("Error: " + e.getMessage());
                    }
                }
                case "2", "login" -> {
                    try {
                        System.out.print("Email: ");
                        String email = scanner.nextLine().trim();

                        System.out.print("Password: ");
                        String password = scanner.nextLine();

                        User currentUser = AuthManager.login(users, email, password);
                        System.out.println("Logged in as: " + currentUser.getFirstName()
                                + " " + currentUser.getLastName()
                                + " (" + currentUser.getEmail() + ")");

                        runUserSession(scanner, currentUser);
                    } catch (IllegalArgumentException e) {
                        System.out.println("Login failed: " + e.getMessage());
                    }
                }
                case "3", "exit" -> running = false;
                default -> System.out.println("Choose 1, 2, or 3.");
            }
        }

        scanner.close();
        System.out.println("Program finished.");
    }

    private static void runUserSession(Scanner scanner, User currentUser) {
        boolean loggedIn = true;

        while (loggedIn) {
            printUserMenu(currentUser);
            String action = scanner.nextLine().trim().toLowerCase();

            switch (action) {
                case "0", "logout" -> {
                    loggedIn = false;
                    System.out.println("Logged out.");
                }
                case "1", "add" -> {
                    try {
                        Product created = readNewProduct(scanner);
                        Product[] updated = StoreManager.addProduct(currentUser.getProducts(), created);
                        currentUser.setProducts(updated);
                        System.out.println("Product added (ID: " + created.getId() + ").");
                    } catch (IllegalArgumentException e) {
                        System.out.println("Error: " + e.getMessage());
                    }
                }
                case "2", "all" -> StoreManager.printAllProducts(currentUser.getProducts());
                case "3", "books" -> StoreManager.printAllBooks(currentUser.getProducts());
                case "4", "devices" -> StoreManager.printAllDevices(currentUser.getProducts());
                case "5", "delete" -> {
                    try {
                        System.out.print("Enter product ID to delete: ");
                        int id = readInt(scanner);
                        Product[] updated = StoreManager.deleteProductById(currentUser.getProducts(), id);
                        currentUser.setProducts(updated);
                        System.out.println("Deleted product with ID " + id + ".");
                    } catch (IllegalArgumentException e) {
                        System.out.println("Error: " + e.getMessage());
                    }
                }
                case "6", "delete many" -> {
                    try {
                        System.out.print("How many IDs to delete: ");
                        int count = readInt(scanner);
                        if (count < 0) {
                            throw new IllegalArgumentException("Count cannot be negative.");
                        }
                        int[] ids = new int[count];
                        for (int i = 0; i < count; i++) {
                            System.out.print("Enter ID #" + (i + 1) + ": ");
                            ids[i] = readInt(scanner);
                        }
                        Product[] updated = StoreManager.deleteProductsByIds(currentUser.getProducts(), ids);
                        currentUser.setProducts(updated);
                        System.out.println("Deleted matching products.");
                    } catch (IllegalArgumentException e) {
                        System.out.println("Error: " + e.getMessage());
                    }
                }
                default -> System.out.println("Choose an option from 0 to 6.");
            }
        }
    }

    private static Product readNewProduct(Scanner scanner) {
        System.out.println("Choose category: 1 - Book, 2 - Device");
        System.out.print("Type: ");
        String type = scanner.nextLine().trim();

        System.out.print("Name: ");
        String name = scanner.nextLine().trim();

        System.out.print("Description: ");
        String description = scanner.nextLine().trim();

        System.out.print("Price: ");
        double price = readDouble(scanner);

        if ("1".equals(type) || "book".equalsIgnoreCase(type)) {
            System.out.print("Author full name: ");
            String author = scanner.nextLine().trim();
            return new Book(name, description, price, author);
        } else if ("2".equals(type) || "device".equalsIgnoreCase(type)) {
            System.out.print("Brand: ");
            String brand = scanner.nextLine().trim();

            System.out.print("Memory (GB): ");
            int memory = readInt(scanner);

            System.out.print("Color: ");
            String color = scanner.nextLine().trim();

            System.out.print("Is new (true/false): ");
            boolean isNew = Boolean.parseBoolean(scanner.nextLine().trim());

            return new Device(name, description, price, brand, memory, color, isNew);
        } else {
            throw new IllegalArgumentException("Unknown product category.");
        }
    }

    private static int readInt(Scanner scanner) {
        try {
            return Integer.parseInt(scanner.nextLine().trim());
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("Expected a whole number.");
        }
    }

    private static double readDouble(Scanner scanner) {
        try {
            return Double.parseDouble(scanner.nextLine().trim());
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("Expected a valid number.");
        }
    }

    private static void printAuthMenu() {
        System.out.println();
        System.out.println("1. Register");
        System.out.println("2. Login");
        System.out.println("3. Exit");
        System.out.print("Choice: ");
    }

    private static void printUserMenu(User currentUser) {
        System.out.println();
        System.out.println("User: " + currentUser.getFirstName() + " " + currentUser.getLastName()
                + " | " + currentUser.getEmail());
        System.out.println("0. logout");
        System.out.println("1. Add new Product");
        System.out.println("2. Get all Products");
        System.out.println("3. Get all Book");
        System.out.println("4. Get all Device");
        System.out.println("5. Delete product by ID");
        System.out.println("6. Delete products by IDs");
        System.out.print("Choice: ");
    }
}