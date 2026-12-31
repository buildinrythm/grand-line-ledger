import java.math.BigDecimal;




public class Main {
    public static void main(String[] args) {
        Transaction franky = new Transaction("TXN001", "FRANKY001", TransactionType.SELL, new BigDecimal("150000"),"BERRY","WATER_7");
        Transaction luffy = new Transaction("TXN001", "luffy001", TransactionType.SELL, new BigDecimal("-500"),"BERRY","WATER_7");
        Transaction zoro = new Transaction("TXN001", "zoro001", TransactionType.SELL, new BigDecimal("0"),"BERRY","WATER_7");
        String retrievedTransactionId = franky.getTransactionId();
        String retrievedCustomerId = franky.getCustomerId();
        TransactionType retrievedType = franky.getType();
        BigDecimal retrievedAmount = franky.getAmount();
        String retrievedCurrency = franky.getCurrency();
        String retrievedOrigin = franky.getOrigin();
        TransactionValidator validator = new TransactionValidator();

        System.out.println(retrievedTransactionId);
        System.out.println(retrievedCustomerId);
        System.out.println(retrievedType);
        System.out.println(retrievedAmount);
        System.out.println(retrievedCurrency);
        System.out.println(retrievedOrigin);
        System.out.println(validator.validate(franky));
        System.out.println(validator.validate(luffy));
        System.out.println(validator.validate(zoro));

    }
}