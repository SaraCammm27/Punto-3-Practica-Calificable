/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package Controlador;

import java.util.ArrayList;
import Modelo.Cuenta;

public class CuentaController {

    //  Lista de cuentas (POLIMORFISMO)
    private ArrayList<Cuenta> listaCuentas;

    //  Constructor
    public CuentaController() {
        listaCuentas = new ArrayList<>();
    }

    //  Agregar cuenta
    public void agregarCuenta(Cuenta c) {
        listaCuentas.add(c);
    }

    //  Buscar cuenta por número
    public Cuenta buscarCuenta(String numero) {

        for (Cuenta c : listaCuentas) {
            if (c.getNumero().equals(numero)) {
                return c;
            }
        }

        return null;
    }

    //  Consignar dinero
    public void consignar(String numero, double monto) {

        Cuenta c = buscarCuenta(numero);

        if (c != null) {
            c.consignar(monto);
        } else {
            System.out.println("Cuenta no encontrada");
        }
    }

    // Retirar dinero
    public void retirar(String numero, double monto) {

        Cuenta c = buscarCuenta(numero);

        if (c != null) {
            c.retirar(monto);
        } else {
            System.out.println("Cuenta no encontrada");
        }
    }

    //  Mostrar todas las cuentas
    public String mostrarCuentas() {

        String resultado = "";

        for (Cuenta c : listaCuentas) {
            resultado += c.toString() + "\n";
        }

        return resultado;
    }
}
