// Punto de inicio: abre la ventana de login
import Vista.LoginView;
import Controlador.LoginController;

public class Main {
public static void main(String[] args) {
java.awt.EventQueue.invokeLater(() -> {
LoginView login = new LoginView();
new LoginController(login);
login.setVisible(true);
});
}
}