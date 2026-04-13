/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modelo;

/**
 *
 * @author campo
 */
public class Cuenta {

    //  Atributos
    protected String numero;
    protected String nombreTitular;
    protected int dia;
    protected int mes;
    protected int anio;
    protected double saldo;

    //  Constructor
    public Cuenta(String numero, String nombreTitular,
                  int dia, int mes, int anio, double saldo) {

        this.numero = numero;
        this.nombreTitular = nombreTitular;
        this.dia = dia;
        this.mes = mes;
        this.anio = anio;
        this.saldo = saldo;
    }

    //  Getters y Setters

    public String getNumero() {
        return numero;
    }

    public void setNumero(String numero) {
        this.numero = numero;
    }

    public String getNombreTitular() {
        return nombreTitular;
    }

    public void setNombreTitular(String nombreTitular) {
        this.nombreTitular = nombreTitular;
    }

    public int getDia() {
        return dia;
    }

    public void setDia(int dia) {
        this.dia = dia;
    }

    public int getMes() {
        return mes;
    }

    public void setMes(int mes) {
        this.mes = mes;
    }

    public int getAnio() {
        return anio;
    }

    public void setAnio(int anio) {
        this.anio = anio;
    }

    public double getSaldo() {
        return saldo;
    }

    public void setSaldo(double saldo) {
        this.saldo = saldo;
    }

    //  Método consignar
    public void consignar(double monto) {
        if (monto > 0) {
            saldo += monto;
        }
    }

    //  Método retirar 
    public void retirar(double monto) {
        if (monto > 0 && monto <= saldo) {
            saldo -= monto;
        } else {
            System.out.println("Saldo insuficiente");
        }
    }

    //  Sobrecarga 
    public void retirar(double monto, boolean usarSobregiro) {

        if (usarSobregiro) {
            // comportamiento básico (será mejorado en CuentaCorriente)
            saldo -= monto;
        } else {
            retirar(monto);
        }
    }

    //  Consultar saldo
    public double consultarSaldo() {
        return saldo;
    }

    //  Mostrar datos
    @Override
    public String toString() {
        return "Número: " + numero
                + " | Titular: " + nombreTitular
                + " | Fecha: " + dia + "/" + mes + "/" + anio
                + " | Saldo: " + saldo;
    }
}
