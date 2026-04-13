/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modelo;

public class CuentaCorriente extends Cuenta {

    //  Atributo extra
    private double cupoSobregiro;

    //  Constructor
    public CuentaCorriente(String numero, String nombreTitular,
                           int dia, int mes, int anio,
                           double saldo, double cupoSobregiro) {

        super(numero, nombreTitular, dia, mes, anio, saldo);
        this.cupoSobregiro = cupoSobregiro;
    }

    //  Getter y Setter
    public double getCupoSobregiro() {
        return cupoSobregiro;
    }

    public void setCupoSobregiro(double cupoSobregiro) {
        this.cupoSobregiro = cupoSobregiro;
    }

    //  OVERRIDE del método retirar
    @Override
    public void retirar(double monto) {

        if (monto > 0) {

            //  Caso 1: hay saldo suficiente
            if (saldo >= monto) {
                saldo -= monto;
            }

            //  Caso 2: usar sobregiro
            else if (saldo + cupoSobregiro >= monto) {
                double restante = monto - saldo;
                saldo = 0;
                cupoSobregiro -= restante;
            }

            //  Caso 3: no alcanza ni con sobregiro
            else {
                System.out.println("No tiene suficiente saldo ni sobregiro");
            }
        }
    }

    //  Sobreescritura toString
    @Override
    public String toString() {
        return super.toString()
                + " | Tipo: Cuenta Corriente"
                + " | Cupo sobregiro: " + cupoSobregiro;
    }
}