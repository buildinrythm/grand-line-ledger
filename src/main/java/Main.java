import java.math.BigDecimal;



public class Main {
    public static void main(String[] args) {
        BigDecimal amount = new BigDecimal("150000");
        Transaction franky = new Transaction("TXN001", "FRANKY001", TransactionType.SELL, amount,"BERRY","WATER_7");
        String retrievedTransactionId = franky.getTransactionId();
        String retrievedCustomerId = franky.getCustomerId();
        TransactionType retrievedType = franky.getType();
        BigDecimal retrievedAmount = franky.getAmount();
        String retrievedCurrency = franky.getCurrency();
        String retrievedOrigin = franky.getOrigin();

        System.out.println(retrievedTransactionId);
        System.out.println(retrievedCustomerId);
        System.out.println(retrievedType);
        System.out.println(retrievedAmount);
        System.out.println(retrievedCurrency);
        System.out.println(retrievedOrigin);
    }
}