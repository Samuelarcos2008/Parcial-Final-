# Sistema de Gestión de Préstamos en Línea (Patrón MVC) - Caso de Estudio A

Aplicación de escritorio desarrollada en **Java Swing** bajo el patrón arquitectónico **Modelo-Vista-Controlador (MVC)** para gestionar solicitudes de préstamos de dinero en una empresa 100% digital sin sucursales físicas.

---

## Características Principales

1. **Inicio de Sesión (Login):**
   - Validación de credenciales (`Usuario: Admin1` / `Contraseña: Empresa1`).
   - Despliegue automático de la ventana principal al autenticar correctamente.
2. **Ventana Principal con 3 Pestañas Superiores:**
   - **Quienes somos:** Presenta la Misión y Visión de la empresa junto con un botón que redirige al video corporativo en YouTube.
   - **Solicitud de Préstamo:** Formulario para registrar primer nombre, fecha de nacimiento, profesión y los últimos 3 salarios en pesos colombianos (COP). Calcula el promedio salarial: si es **mayor a $3.000.000 COP**, el préstamo es **aprobado**; si es **menor o igual**, es **rechazado**. Almacena cada registro en **4 vectores independientes**.
   - **Cerrar sesión:** Finaliza la sesión actual y retorna a la pantalla de Login.

---

## Arquitectura del Proyecto (MVC)

```text
PrestamosMVC/
 ├── Main.java                        # Punto de entrada de la aplicación
 ├── Modelo/
 │    └── SolicitudPrestamo.java      # Lógica de promedio salarial y almacenamiento en 4 vectores
 ├── Vista/
 │    ├── LoginView.java              # Interfaz gráfica de inicio de sesión
 │    └── PrincipalView.java          # Interfaz principal con las 3 pestañas superiores
 └── controlador/
      ├── LoginController.java        # Controlador de validación de acceso
      └── PrestamoController.java     # Controlador de eventos, YouTube, evaluación y cierre de sesión
