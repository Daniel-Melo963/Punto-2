/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modelo;

/**
 *
 * @author pc
 */
import javax.swing.JOptionPane;

public class CuentaCorriente extends Cuenta {
    private final double sobregiro;

    public CuentaCorriente(int numero, String nombreDueno, double saldo, double sobregiro, int dia, int mes, int anio) {
        super(numero, nombreDueno, saldo, dia, mes, anio);
        this.sobregiro = sobregiro;
    }

    @Override
    public void retirar(double valor) {
        if (valor <= saldo + sobregiro) {
            saldo -= valor;
        } else {
            JOptionPane.showMessageDialog(null, "Excede el límite de sobregiro permitido.");
        }
    }

    @Override
    public String mostrarDatos() {
        return super.mostrarDatos() + "\nCupo de sobregiro: $" + sobregiro;
    }
}
