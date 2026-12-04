// Controlador del login
package Controlador;

import javax.swing.JOptionPane;
import Vista.LoginView;
import Vista.PrincipalView;

public class LoginController {
private LoginView vista;

public LoginController(LoginView vista) {
this.vista = vista;
this.vista.btnIngresar.addActionListener(e -> ingresar());
}

private void ingresar() {
String usuario = vista.txtUsuario.getText();
String clave = new String(vista.txtClave.getPassword());

if (usuario.equals("Admin1") && clave.equals("Empresa1")) {
PrincipalView principal = new PrincipalView();
new PrestamoController(principal);
principal.setVisible(true);
vista.dispose();
} else {
JOptionPane.showMessageDialog(vista, "Datos incorrectos");
}
}
}