/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Vista;

/**
 *
 * @author pc
 */
import Controlador.GestorBanco;
import Modelo.Cuenta;
import javax.swing.JOptionPane;

public class InterfazBanco {
    private final GestorBanco gestor;

    public InterfazBanco() {
        this.gestor = new GestorBanco();
    }

    public void iniciar() {
        int opcion;
        do {
            opcion = Integer.parseInt(JOptionPane.showInputDialog("""
                    --- BANCO TALLER ---
                    1. Crear cuenta de ahorros
                    2. Crear cuenta corriente
                    3. Mostrar todas las cuentas
                    4. Salir
                    Seleccione una opción:
                    """));

            switch (opcion) {
                case 1 -> gestor.crearCuentaAhorros();
                case 2 -> gestor.crearCuentaCorriente();
                case 3 -> mostrarCuentas();
                case 4 -> JOptionPane.showMessageDialog(null, "Gracias por usar el sistema.");
                default -> JOptionPane.showMessageDialog(null, "Opción no válida.");
            }
        } while (opcion != 4);
    }

    private void mostrarCuentas() {
        StringBuilder sb = new StringBuilder();
        for (Cuenta c : gestor.getBanco().getCuentas()) {
            sb.append(c.mostrarDatos()).append("\n--------------------\n");
        }
        JOptionPane.showMessageDialog(null, sb.length() == 0 ? "No hay cuentas registradas." : sb.toString());
    }
}

