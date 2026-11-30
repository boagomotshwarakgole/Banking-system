// connects the Account model to the data access layer and defines methods for account management operations.//

import java.util.List;


// Describes the database operations available for accounts.
public interface AccountDAO extends GenericDao<Account> {

    List<Account> getAllAccountsByCustomerId(String customerId);

    boolean processTransaction(Transaction transaction, Account destinationAccount);

    void openAccount(
            Account account,
            String occupation);
}
