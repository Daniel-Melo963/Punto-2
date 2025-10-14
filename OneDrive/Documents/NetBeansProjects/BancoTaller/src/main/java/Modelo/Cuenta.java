/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modelo;

/**
 *
 * @author pc
 */
public abstract class Cuenta {
    protected int numero;
    protected String nombreDueno;
    protected double saldo;
    protected int dia, mes, anio;

    public Cuenta(int numero, String nombreDueno, double saldo, int dia, int mes, int anio) {
        this.numero = numero;
        this.nombreDueno = nombreDueno;
        this.saldo = saldo;
        this.dia = dia;
        this.mes = mes;
        this.anio = anio;
    }

    public void consignar(double valor) {
        saldo += valor;
    }

    public abstract void retirar(double valor);

    public double getSaldo() {
        return saldo;
    }

    public String mostrarDatos() {
        return "Número de cuenta: " + numero +
               "\nDueño: " + nombreDueno +
               "\nSaldo: $" + saldo +
               "\nFecha de apertura: " + dia + "/" + mes + "/" + anio;
    }
}
