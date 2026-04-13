/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package App;

import Controlador.CuentaController;
import Modelo.CuentaAhorros;
import Modelo.CuentaCorriente;
import Vista.VistaCuenta;

public class Main {

    public static void main(String[] args) {

        //  Crear controlador
        CuentaController controller = new CuentaController();

        //  Crear cuentas de prueba
        CuentaAhorros c1 = new CuentaAhorros(
                "001",
                "Juan Pérez",
                10, 3, 2020,
                500
        );

        CuentaCorriente c2 = new CuentaCorriente(
                "002",
                "Ana Gómez",
                5, 6, 2021,
                200,
                300 // sobregiro
        );

        //  Polimorfismo: agregar al controlador
        controller.agregarCuenta(c1);
        controller.agregarCuenta(c2);

        //  Crear vista
        VistaCuenta vista = new VistaCuenta(controller);

        //  Mostrar ventana
        vista.setVisible(true);
    }
}