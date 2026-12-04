// Vista del Login: usuario y clave 
package Vista;
import java.awt.*;
import javax.swing.*;

public class LoginView extends JFrame {

public JTextField txtUsuario;
public JPasswordField txtClave;
public JButton btnIngresar;

public LoginView() {
Color vinotinto = new Color(115, 0, 0);
Color rojo = new Color(190, 20, 30);
Color fondo = new Color(255, 244, 214);

setTitle("ARC CAPITAL - Login");
setSize(370, 290);
setLocationRelativeTo(null);
setDefaultCloseOperation(EXIT_ON_CLOSE);
setLayout(null);
getContentPane().setBackground(fondo);

// Logo de la empresa
JLabel lblLogo = new JLabel("ARC CAPITAL", SwingConstants.CENTER);
lblLogo.setFont(new Font("Arial", Font.BOLD, 18));
lblLogo.setForeground(vinotinto);
lblLogo.setBounds(50, 20, 260, 30);
add(lblLogo);

JLabel lblUsuario = new JLabel("Usuario:");
lblUsuario.setFont(new Font("Arial", Font.BOLD, 12));
lblUsuario.setBounds(45, 75, 90, 25);
add(lblUsuario);

txtUsuario = new JTextField();
txtUsuario.setBounds(140, 75, 170, 25);
add(txtUsuario);

JLabel lblClave = new JLabel("Contraseña:");
lblClave.setFont(new Font("Arial", Font.BOLD, 12));
lblClave.setBounds(45, 115, 90, 25);
add(lblClave);

txtClave = new JPasswordField();
txtClave.setBounds(140, 115, 170, 25);
add(txtClave);

btnIngresar = new JButton("Ingresar");
btnIngresar.setFont(new Font("Arial", Font.BOLD, 12));
btnIngresar.setBackground(rojo);
btnIngresar.setForeground(Color.WHITE);
btnIngresar.setBounds(125, 165, 110, 32);
add(btnIngresar);
}
}