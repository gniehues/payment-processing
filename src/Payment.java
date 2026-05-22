import lombok.AllArgsConstructor;

@AllArgsConstructor
public class Payment {
    private String id;
    private double amount;
    private String currency;
    private Status status;

    public Payment() {
    }

    public String getId() {
        return this.id;
    }

    public double getAmount() {
        return this.amount;
    }

    public String getCurrency() {
        return this.currency;
    }

    public Status getStatus() {
        return this.status;
    }

    public void setId(String id) {
        this.id = id;
    }

    public void setAmount(double amount) {
        this.amount = amount;
    }

    public void setCurrency(String currency) {
        this.currency = currency;
    }

    public void setStatus(Status status) {
        this.status = status;
    }

    public String toString() {
        return "Payment(id=" + this.getId() + ", amount=" + this.getAmount() + ", currency=" + this.getCurrency() + ", status=" + this.getStatus() + ")";
    }
}
