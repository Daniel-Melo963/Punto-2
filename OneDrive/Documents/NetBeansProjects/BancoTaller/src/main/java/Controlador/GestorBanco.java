/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Controlador;

/**
 *
 * @author pc
 */
import Modelo.*;
import javax.swing.JOptionPane;

public class GestorBanco {
    private final Banco banco;

    public GestorBanco() {
        this.banco = new Banco();
    }

    public void crearCuentaAhorros() {
        int numero = Integer.parseInt(JOptionPane.showInputDialog("Número de cuenta:"));
        String nombre = JOptionPane.showInputDialog("Nombre del dueño:");
        double saldo = Double.parseDouble(JOptionPane.showInputDialog("Saldo inicial:"));
        int dia = Integer.parseInt(JOptionPane.showInputDialog("Día de apertura:"));
        int mes = Integer.parseInt(JOptionPane.showInputDialog("Mes de apertura:"));
        int anio = Integer.parseInt(JOptionPane.showInputDialog("Año de apertura:"));

        CuentaAhorros ca = new CuentaAhorros(numero, nombre, saldo, dia, mes, anio);
        banco.agregarCuenta(ca);
        JOptionPane.showMessageDialog(null, "Cuenta de ahorros creada exitosamente.");
    }

    public void crearCuentaCorriente() {
        int numero = Integer.parseInt(JOptionPane.showInputDialog("Número de cuenta:"));
        String nombre = JOptionPane.showInputDialog("Nombre del dueño:");
        double saldo = Double.parseDouble(JOptionPane.showInputDialog("Saldo inicial:"));
        double sobregiro = Double.parseDouble(JOptionPane.showInputDialog("Cupo de sobregiro:"));
        int dia = Integer.parseInt(JOptionPane.showInputDialog("Día de apertura:"));
        int mes = Integer.parseInt(JOptionPane.showInputDialog("Mes de apertura:"));
        int anio = Integer.parseInt(JOptionPane.showInputDialog("Año de apertura:"));

        CuentaCorriente cc = new CuentaCorriente(numero, nombre, saldo, sobregiro, dia, mes, anio);
        banco.agregarCuenta(cc);
        JOptionPane.showMessageDialog(null, "Cuenta corriente creada exitosamente.");
    }

    public Banco getBanco() {
        return banco;
    }
}

