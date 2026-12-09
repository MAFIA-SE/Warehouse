public class Device extends Product{
    private String brand;
    private int memory;
    private String color;
    private boolean isNew;

    public Device(String name, String description, double price, String brand, int memory, String color, boolean isNew) {
        super(name, description, price);
        this.brand = brand;
        this.memory = memory;
        this.color = color;
        this.isNew = isNew;
    }

    public String getBrand() {
        return brand;
    }

    public void setBrand(String brand) {
        this.brand = brand;
    }

    public int getMemory() {
        return memory;
    }

    public void setMemory(int memory) {
        this.memory = memory;
    }

    public String getColor() {
        return color;
    }

    public void setColor(String color) {
        this.color = color;
    }

    public boolean isNew() {
        return isNew;
    }

    public void setNew(boolean aNew) {
        isNew = aNew;
    }

    @Override
    public String toString() {
        return super.toString() + " -> Device{" +
                "brand='" + brand + '\'' +
                ", memory=" + memory +
                ", color='" + color + '\'' +
                ", isNew=" + isNew +
                '}';
    }

}
