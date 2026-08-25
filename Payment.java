public class Payment {
    private long paymentId;
    private Customer customer;
    private Money money;

    public Payment(long paymentId, Customer customer, Money money) {
        this.paymentId = paymentId;
        this.customer = customer;
        this.money = money;
    }

    public long getPaymentId() {
        return paymentId;
    }

    public Customer getCustomer() {
        return customer;
    }

    public Money getMoney() {
        return money;
    }
}