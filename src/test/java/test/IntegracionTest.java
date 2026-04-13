/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package test;

import Controlador.CuentaController;
import Modelo.CuentaAhorros;
import Modelo.CuentaCorriente;
import static org.junit.Assert.assertTrue;
import org.junit.Test;

public class IntegracionTest {

    @Test
    public void testOperacionesCuentas() {

        CuentaController controller = new CuentaController();

        CuentaAhorros c1 = new CuentaAhorros(
                "001", "Juan",
                1, 1, 2020,
                100
        );

        CuentaCorriente c2 = new CuentaCorriente(
                "002", "Ana",
                1, 1, 2020,
                50,
                100
        );

        controller.agregarCuenta(c1);
        controller.agregarCuenta(c2);

        // Operaciones
        controller.consignar("001", 50);
        controller.retirar("002", 120); // usa sobregiro

        String resultado = controller.mostrarCuentas();

        // Verificar que los datos están en la salida
        assertTrue(resultado.contains("Juan"));
        assertTrue(resultado.contains("Ana"));
    }
}
