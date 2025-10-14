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

public class CuentaAhorros extends Cuenta {

    public CuentaAhorros(int numero, String nombreDueno, double saldo, int dia, int mes, int anio) {
        super(numero, nombreDueno, saldo, dia, mes, anio);
    }

    @Override
    public void retirar(double valor) {
        if (valor > saldo) {
            JOptionPane.showMessageDialog(null, "Fondos insuficientes.");
        } else {
            saldo -= valor;
        }
    }
}

