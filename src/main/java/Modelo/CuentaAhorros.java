/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modelo;

/**
 *
 * @author campo
 */
public class CuentaAhorros extends Cuenta {

    //  Constructor
    public CuentaAhorros(String numero, String nombreTitular,
                         int dia, int mes, int anio, double saldo) {

        super(numero, nombreTitular, dia, mes, anio, saldo);
    }

    //  Sobreescritura
    @Override
    public String toString() {
        return super.toString() + " | Tipo: Cuenta de Ahorros";
    }
}