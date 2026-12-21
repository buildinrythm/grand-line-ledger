import java.math.BigDecimal;

public class MoneyExperiment {
    public static void main(String[] args) {
        BigDecimal payment1 = new BigDecimal("0.1");

        BigDecimal originalPayment = payment1;

        payment1 = payment1.add(new BigDecimal("0.2"));

        System.out.println(payment1);
        System.out.println(originalPayment);
    }
}