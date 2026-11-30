import java.util.List;

// Describes the database operations available for transactions.
public interface TransactionDAO extends GenericDao<Transaction> {
    List<Transaction> getAllTransactionsByAccountId(String accountNumber);
}