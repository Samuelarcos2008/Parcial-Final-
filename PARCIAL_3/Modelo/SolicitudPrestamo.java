// Modelo: calcula el promedio y guarda en los 4 vectores
package Modelo;

public class SolicitudPrestamo {
// 4 vectores para guardar la informacion
public static String[] nombres = new String[50];
public static String[] fechasNacimiento = new String[50];
public static String[] profesiones = new String[50];
public static double[] promedios = new double[50];
public static int pos = 0;

// Promedio de los 3 salarios en pesos colombianos
public double promedioSalarios(double s1, double s2, double s3) {
return (s1 + s2 + s3) / 3.0;
}

// Guarda en los 4 vectores
public void guardar(String nombre, String fecha, String profesion, double promedio) {
if (pos < 50) {
nombres[pos] = nombre;
fechasNacimiento[pos] = fecha;
profesiones[pos] = profesion;
promedios[pos] = promedio;
pos++;
}
}
}