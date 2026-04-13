/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit4TestClass.java to edit this template
 */
package test;

import Modelo.CuentaAhorros;
import static org.junit.Assert.assertEquals;
import org.junit.Test;

public class CuentaTest {

    @Test
    public void testConsignar() {

        CuentaAhorros c = new CuentaAhorros(
                "001",
                "Juan",
                1, 1, 2020,
                100
        );

        c.consignar(50);

        assertEquals(150, c.getSaldo(), 0.01);
    }

    @Test
    public void testRetirar() {

        CuentaAhorros c = new CuentaAhorros(
                "002",
                "Ana",
                1, 1, 2020,
                100
        );

        c.retirar(40);

        assertEquals(60, c.getSaldo(), 0.01);
    }
}