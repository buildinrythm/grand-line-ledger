import java.math.BigDecimal;

public class TransactionValidator {

    public boolean validate(Transaction transaction) {
        BigDecimal recAmount = transaction.getAmount();
        int isTrue = recAmount.compareTo(BigDecimal.ZERO);
        boolean result = isTrue > 0;
        return result;
    }
}


