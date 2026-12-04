// Controlador principal: YouTube, promedio, 4 vectores y cerrar sesion
package Controlador;

import java.awt.Color;
import java.awt.Desktop;
import java.net.URI;
import javax.swing.JOptionPane;
import Modelo.SolicitudPrestamo;
import Vista.LoginView;
import Vista.PrincipalView;

public class PrestamoController {
private PrincipalView vista;
private SolicitudPrestamo modelo;

public PrestamoController(PrincipalView vista) {
this.vista = vista;
this.modelo = new SolicitudPrestamo();

this.vista.btnYoutube.addActionListener(e -> abrirVideo());
this.vista.btnGuardar.addActionListener(e -> guardarSolicitud());

this.vista.pestanas.addChangeListener(e -> {
if (vista.pestanas.getSelectedIndex() == 2) {
cerrarSesion();
}
});
}

private void abrirVideo() {
try {
Desktop.getDesktop().browse(new URI("https://www.youtube.com"));
} catch (Exception ex) {
JOptionPane.showMessageDialog(vista, "No se pudo abrir el enlace");
}
}

private void guardarSolicitud() {
try {
String nombre = vista.txtNombre.getText().trim();
String fecha = vista.txtFecha.getText().trim();
String profesion = vista.txtProfesion.getText().trim();

double s1 = Double.parseDouble(vista.txtS1.getText().trim());
double s2 = Double.parseDouble(vista.txtS2.getText().trim());
double s3 = Double.parseDouble(vista.txtS3.getText().trim());

// Minimo de 50 pesos para no bloquear ingresos variables
if (s1 < 50 || s2 < 50 || s3 < 50) {
JOptionPane.showMessageDialog(vista, "El valor mínimo por salario es de 50 pesos");
return;
}

double prom = modelo.promedioSalarios(s1, s2, s3);
modelo.guardar(nombre, fecha, profesion, prom);

if (prom > 3000000) {
vista.lblEstado.setForeground(new Color(0, 130, 60));
vista.lblEstado.setText("Promedio: $" + String.format("%,.0f", prom) + " -> APROBADO");
JOptionPane.showMessageDialog(vista, "Préstamo aprobado");
} else {
vista.lblEstado.setForeground(new Color(190, 30, 45));
vista.lblEstado.setText("Promedio: $" + String.format("%,.0f", prom) + " -> RECHAZADO");
JOptionPane.showMessageDialog(vista, "Préstamo rechazado");
}

vista.txtNombre.setText("");
vista.txtFecha.setText("");
vista.txtProfesion.setText("");
vista.txtS1.setText("");
vista.txtS2.setText("");
vista.txtS3.setText("");

} catch (NumberFormatException ex) {
JOptionPane.showMessageDialog(vista, "Ingrese números válidos en los salarios");
}
}

private void cerrarSesion() {
LoginView login = new LoginView();
new LoginController(login);
login.setVisible(true);
vista.dispose();
}
}