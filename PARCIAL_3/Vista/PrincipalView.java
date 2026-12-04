// Segunda ventana con 3 pestanas arriba: Quienes somos, Formulario y Cerrar sesion
package Vista;

import java.awt.*;
import javax.swing.*;

public class PrincipalView extends JFrame {

public JTabbedPane pestanas;
public JButton btnYoutube;
public JTextField txtNombre;
public JTextField txtFecha;
public JTextField txtProfesion;
public JTextField txtS1;
public JTextField txtS2;
public JTextField txtS3;
public JButton btnGuardar;
public JLabel lblEstado;

public PrincipalView() {
Color vinotinto = new Color(115, 0, 0);
Color rojo = new Color(190, 20, 30);
Color fondo = new Color(255, 244, 214);

setTitle("ARC CAPITAL - Préstamos");
setSize(520, 440);
setLocationRelativeTo(null);
setDefaultCloseOperation(EXIT_ON_CLOSE);
setLayout(null);
getContentPane().setBackground(fondo);

// Encabezado con logo
JLabel lblLogo = new JLabel("   ARC CAPITAL | Sin sucursal física");
lblLogo.setOpaque(true);
lblLogo.setBackground(vinotinto);
lblLogo.setForeground(Color.WHITE);
lblLogo.setFont(new Font("Arial", Font.BOLD, 14));
lblLogo.setBounds(0, 0, 520, 38);
add(lblLogo);

pestanas = new JTabbedPane(JTabbedPane.TOP);
pestanas.setBounds(12, 46, 480, 340);

// 1. Pestana Quienes somos
JPanel p1 = new JPanel();
p1.setLayout(null);
p1.setBackground(fondo);

JLabel lblMision = new JLabel("Misión:");
lblMision.setFont(new Font("Arial", Font.BOLD, 13));
lblMision.setBounds(20, 15, 100, 20);
p1.add(lblMision);

JTextArea areaMision = new JTextArea("Prestar dinero de forma rápida y digital sin necesidad de sucursal física.");
areaMision.setLineWrap(true);
areaMision.setWrapStyleWord(true);
areaMision.setEditable(false);
areaMision.setBounds(20, 38, 430, 50);
p1.add(areaMision);

JLabel lblVision = new JLabel("Visión:");
lblVision.setFont(new Font("Arial", Font.BOLD, 13));
lblVision.setBounds(20, 100, 100, 20);
p1.add(lblVision);

JTextArea areaVision = new JTextArea("Ser una empresa de préstamos en línea confiable y ágil para nuestros clientes.");
areaMision.setLineWrap(true);
areaVision.setLineWrap(true);
areaVision.setWrapStyleWord(true);
areaVision.setEditable(false);
areaVision.setBounds(20, 123, 430, 50);
p1.add(areaVision);

btnYoutube = new JButton("Ver video en YouTube");
btnYoutube.setBackground(vinotinto);
btnYoutube.setForeground(Color.WHITE);
btnYoutube.setBounds(135, 200, 190, 32);
p1.add(btnYoutube);

// 2. Pestana Formulario
JPanel p2 = new JPanel();
p2.setLayout(null);
p2.setBackground(fondo);

JLabel l1 = new JLabel("Primer nombre:");
l1.setBounds(20, 15, 130, 22);
p2.add(l1);
txtNombre = new JTextField();
txtNombre.setBounds(160, 15, 260, 22);
p2.add(txtNombre);

JLabel l2 = new JLabel("Fecha nacimiento:");
l2.setBounds(20, 45, 130, 22);
p2.add(l2);
txtFecha = new JTextField();
txtFecha.setBounds(160, 45, 260, 22);
p2.add(txtFecha);

JLabel l3 = new JLabel("Profesión:");
l3.setBounds(20, 75, 130, 22);
p2.add(l3);
txtProfesion = new JTextField();
txtProfesion.setBounds(160, 75, 260, 22);
p2.add(txtProfesion);

JLabel l4 = new JLabel("Salario 1 (COP):");
l4.setBounds(20, 105, 130, 22);
p2.add(l4);
txtS1 = new JTextField();
txtS1.setBounds(160, 105, 260, 22);
p2.add(txtS1);

JLabel l5 = new JLabel("Salario 2 (COP):");
l5.setBounds(20, 135, 130, 22);
p2.add(l5);
txtS2 = new JTextField();
txtS2.setBounds(160, 135, 260, 22);
p2.add(txtS2);

JLabel l6 = new JLabel("Salario 3 (COP):");
l6.setBounds(20, 165, 130, 22);
p2.add(l6);
txtS3 = new JTextField();
txtS3.setBounds(160, 165, 260, 22);
p2.add(txtS3);

btnGuardar = new JButton("Guardar");
btnGuardar.setBackground(rojo);
btnGuardar.setForeground(Color.WHITE);
btnGuardar.setBounds(175, 202, 120, 30);
p2.add(btnGuardar);

lblEstado = new JLabel("Estado: ...", SwingConstants.CENTER);
lblEstado.setFont(new Font("Arial", Font.BOLD, 12));
lblEstado.setBounds(20, 242, 430, 25);
p2.add(lblEstado);

// 3. Pestana Cerrar sesion
JPanel p3 = new JPanel();
p3.setLayout(null);
p3.setBackground(fondo);

pestanas.addTab("Quienes somos", p1);
pestanas.addTab("Préstamo", p2);
pestanas.addTab("Cerrar sesión", p3);

add(pestanas);
}
}