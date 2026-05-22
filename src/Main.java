import java.util.List;

public class Main {

    public static void main(String[] args) {
        PaymentProcessor paymentProcessor = new PaymentProcessor();

        List.of(
                new Payment("payment1", 10, "USD", Status.SUCCESS),
                new Payment("payment2", 2, "USD", Status.SUCCESS),
                new Payment("payment3", 2, "USD", Status.PENDING),
                new Payment("payment4", 20, "USD", Status.FAILED)
        )
        .parallelStream()
        .forEach(paymentProcessor::addPayment);

        System.out.println("Count: " + paymentProcessor.getPaymentsCount());
        System.out.println("Total: " + paymentProcessor.getTotalAmountOfSuccessfulPayments());
        System.out.println("Average: " + paymentProcessor.getAverageAmountOfSuccessfulPayments());

        System.out.println("getPayments: " + paymentProcessor.getPayments());
        System.out.println("getPaymentsByAmountDescending: " + paymentProcessor.getPaymentsByAmountDescending());
    }
}
