import java.math.BigDecimal;

public class Transaction {

    private final String transactionId;
    private final String customerId;
    private final TransactionType type;
    private final BigDecimal amount;
    private final String currency;
    private final String origin;

    public Transaction(String transactionId, String customerId, TransactionType type, BigDecimal amount, String currency, String origin) {
        this.transactionId = transactionId;
        this.customerId = customerId;
        this.type = type;
        this.amount = amount;
        this.currency = currency;
        this.origin = origin;
    }

    public String getTransactionId(){
        return this.transactionId;
    }
    public String getCustomerId(){
        return this.customerId;
    }
    public TransactionType getType(){
        return this.type;
    }
    public BigDecimal getAmount(){
        return this.amount;
    }
    public String getCurrency(){
        return this.currency;
    }
    public String getOrigin(){
        return this.origin;
    }
}