public class Customer {
    private long customerId;
    private String name;
    private static long totalCustomers;

    Customer(long customerId, String name) {
        this.customerId = customerId;
        this.name = name;
        totalCustomers++;
    }

    public long getCustomerId() {
        return customerId;
    }

    public String getName() {
        return name;
    }

    public static long getTotalCustomers() {
        return totalCustomers;
    }
}