public class Main {
    public static void main(String[] args) {
        Customer c1 = new Customer(123, "Hrutik");
        Customer c2 = new Customer(456, "Shruti");
        Money m1 = new Money(1200, "INR");
        Money m2 = new Money(1000, "USD");
        Payment p1 = new Payment(123, c1, m1);
        Payment p2 = new Payment(456, c2, m2);

        System.out.println("PaymentId-1 - " + p1.getPaymentId());
        System.out.println("PaymentId-2 - " + p2.getPaymentId());
        System.out.println("CustomerId-1 - " + c1.getCustomerId()
                + " Name - " + c1.getName());
        System.out.println("CustomerId-2 - " + c2.getCustomerId()
                + " Name - " + c2.getName());
        System.out.println("Amount-1 - " + m1.getAmount()
                + " Currency - " + m1.getCurrency());
        System.out.println("Amount-2 - " + m2.getAmount()
                + " Currency - " + m2.getCurrency());
        System.out.println("Total Customers: "
                + Customer.getTotalCustomers());

        System.out.println("Combined Payment Details: ");
        printPayment(p1);
        printPayment(p2);
    }

    public static void printPayment(Payment payment) {
        System.out.println("PaymentId - " + payment.getPaymentId());
        System.out.println("CustomerId - "
                + payment.getCustomer().getCustomerId()
                + " Name - " + payment.getCustomer().getName());
        System.out.println("Amount - "
                + payment.getMoney().getAmount()
                + " Currency - " + payment.getMoney().getCurrency());
    }
}
