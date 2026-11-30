

import java.io.IOException;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;

// Loads and provides the account screen for the JavaFX application.
public class AccountView
{
    // Keep the loaded screen here so the rest of the app can use it as a view.
    private final Parent root;

    public AccountView(AuthenticationService authentication, Runnable logoutAction) throws IOException
    {
        // BankingView.fxml contains the account screen layout and widget names.
        FXMLLoader loader = new FXMLLoader(getClass().getResource("/BankingView.fxml"));

        // The controller needs the logged-in user and a way to send them back out.
        loader.setControllerFactory(type -> {
            if (type == AccountController.class)
            {
                return new AccountController(authentication, logoutAction);
            }
            throw new IllegalArgumentException("Unexpected FXML controller: " + type.getName());
        });
        root = loader.load();
    }

    public Parent getRoot()
    {
        return root;
    }
}
