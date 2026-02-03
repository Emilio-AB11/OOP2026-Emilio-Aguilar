package edu.emilio.aguilar.actividad.actividad3.process.test;

import edu.emilio.aguilar.actividad.actividad3.process.metodos.*;
import org.junit.jupiter.api.DisplayName;

import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class Pruebas {

    // =========================================================
    // Helpers (Reflection para clases internas no públicas)
    // =========================================================

    private Object newEmpleado3(String fqn, String nombre, double salario, int edad) {
        try {
            Class<?> c = Class.forName(fqn);
            Constructor<?> ctor = c.getDeclaredConstructor(String.class, double.class, int.class);
            ctor.setAccessible(true);
            return ctor.newInstance(nombre, salario, edad);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    private Object newEmpleado2(String fqn, String nombre, double salario) {
        try {
            Class<?> c = Class.forName(fqn);
            Constructor<?> ctor = c.getDeclaredConstructor(String.class, double.class);
            ctor.setAccessible(true);
            return ctor.newInstance(nombre, salario);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    private Object newEmpleado4(String fqn, String nombre, double salario, int edad, String depto) {
        try {
            Class<?> c = Class.forName(fqn);
            Constructor<?> ctor = c.getDeclaredConstructor(String.class, double.class, int.class, String.class);
            ctor.setAccessible(true);
            return ctor.newInstance(nombre, salario, edad, depto);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    private String getString(Object o, String m) throws Exception {
        Method mm = o.getClass().getDeclaredMethod(m);
        mm.setAccessible(true);
        return (String) mm.invoke(o);
    }

    private double getDouble(Object o, String m) throws Exception {
        Method mm = o.getClass().getDeclaredMethod(m);
        mm.setAccessible(true);
        return (double) mm.invoke(o);
    }

    private int getInt(Object o, String m) throws Exception {
        Method mm = o.getClass().getDeclaredMethod(m);
        mm.setAccessible(true);
        return (int) mm.invoke(o);
    }

    // =========================================================
    // MÉTODO 1: AgeAvarage.promedioEdad
    // =========================================================

    @org.junit.jupiter.api.Test
    @DisplayName("M1 promedioEdad")
    void testPromedioEdad() {
        List<AgeAvarage.Empleado> l = new ArrayList<>();
        l.add(new AgeAvarage.Empleado("A", 1, 25));
        l.add(new AgeAvarage.Empleado("B", 1, 30));
        l.add(new AgeAvarage.Empleado("C", 1, 25));
        assertEquals(80.0 / 3.0, AgeAvarage.promedioEdad(l), 1e-9);
    }

    // =========================================================
    // MÉTODO 2: AgeListeEmployees.edadMasComun
    // =========================================================

    @org.junit.jupiter.api.Test
    @DisplayName("M2 edadMasComun")
    void testEdadMasComun() {
        String fqn = "edu.emilio.aguilar.actividad.actividad3.process.metodos.AgeListeEmployees$Empleado";
        List<Object> l = List.of(
                newEmpleado3(fqn, "A", 1, 25),
                newEmpleado3(fqn, "B", 1, 30),
                newEmpleado3(fqn, "C", 1, 25)
        );
        assertEquals(25, AgeListeEmployees.edadMasComun((List) l));
    }

    // =========================================================
    // MÉTODO 3: AverageAgeOfEmployeesEarningOver25
    // =========================================================

    @org.junit.jupiter.api.Test
    @DisplayName("M3 promedioEdadSalarioMayor25K")
    void testPromedioEdadMayor25K() {
        String fqn = "edu.emilio.aguilar.actividad.actividad3.process.metodos.AverageAgeOfEmployeesEarningOver25$Empleado";
        List<Object> l = List.of(
                newEmpleado3(fqn, "A", 30000, 30),
                newEmpleado3(fqn, "B", 28000, 40)
        );
        assertEquals(35.0, AverageAgeOfEmployeesEarningOver25.promedioEdadSalarioMayor25K((List) l), 1e-9);
    }

    // =========================================================
    // MÉTODO 4: EvenNumbers.contarPares
    // =========================================================

    @org.junit.jupiter.api.Test
    @DisplayName("M4 contarPares")
    void testContarPares() {
        assertEquals(2, EvenNumbers.contarPares(List.of(3, 4, 6)));
    }

    // =========================================================
    // MÉTODO 5: FilterIUnder25.filtrarMenores25
    // =========================================================

    @org.junit.jupiter.api.Test
    @DisplayName("M5 filtrarMenores25")
    void testFiltrarMenores25() throws Exception {
        String fqn = "edu.emilio.aguilar.actividad.actividad3.process.metodos.FilterIUnder25$Empleado";
        List<Object> l = List.of(
                newEmpleado3(fqn, "Ana", 1, 22),
                newEmpleado3(fqn, "Luis", 1, 30)
        );
        List<?> r = FilterIUnder25.filtrarMenores25((List) l);
        assertEquals(1, r.size());
        assertEquals("Ana", getString(r.get(0), "getNombre"));
    }

    // =========================================================
    // MÉTODO 6: HigherSalaryOver30Years.mayorSalarioMayor30
    // =========================================================

    @org.junit.jupiter.api.Test
    @DisplayName("M6 mayorSalarioMayor30")
    void testMayorSalarioMayor30() throws Exception {
        String fqn = "edu.emilio.aguilar.actividad.actividad3.process.metodos.HigherSalaryOver30Years$Empleado";
        List<Object> l = List.of(
                newEmpleado3(fqn, "A", 30000, 35),
                newEmpleado3(fqn, "B", 28000, 40)
        );
        Object r = HigherSalaryOver30Years.mayorSalarioMayor30((List) l);
        assertEquals("A", getString(r, "getNombre"));
    }

    // =========================================================
    // MÉTODO 7: InvesteString.invertirCadena
    // =========================================================

    @org.junit.jupiter.api.Test
    @DisplayName("M7 invertirCadena")
    void testInvertirCadena() {
        assertEquals("aloh", InvesteString.invertirCadena("hola"));
    }

    // =========================================================
    // MÉTODO 8: ListEmployees.empleadoConMayorSalario
    // =========================================================

    @org.junit.jupiter.api.Test
    @DisplayName("M8 empleadoConMayorSalario")
    void testEmpleadoMayorSalario() throws Exception {
        String fqn = "edu.emilio.aguilar.actividad.actividad3.process.metodos.ListEmployees$Empleado";
        List<Object> l = List.of(
                newEmpleado2(fqn, "A", 12000),
                newEmpleado2(fqn, "B", 18000)
        );
        Object r = ListEmployees.empleadoConMayorSalario((List) l);
        assertEquals("B", getString(r, "getNombre"));
    }

    // =========================================================
    // MÉTODO 9: ListMoveZeros.moverCeros
    // =========================================================

    @org.junit.jupiter.api.Test
    @DisplayName("M9 moverCeros")
    void testMoverCeros() {
        assertEquals(List.of(1, 2, 0, 0),
                ListMoveZeros.moverCeros(List.of(0, 1, 0, 2)));
    }

    // =========================================================
    // MÉTODO 10: LowerSalaryAndLessCommonAge
    // =========================================================

    @org.junit.jupiter.api.Test
    @DisplayName("M10 menorSalarioEdadMenosComun")
    void testMenorSalarioEdadMenosComun() throws Exception {
        String fqn = "edu.emilio.aguilar.actividad.actividad3.process.metodos.LowerSalaryAndLessCommonAge$Empleado";
        List<Object> l = List.of(
                newEmpleado3(fqn, "A", 10000, 50),
                newEmpleado3(fqn, "B", 20000, 30),
                newEmpleado3(fqn, "C", 30000, 30)
        );
        Object r = LowerSalaryAndLessCommonAge.menorSalarioEdadMenosComun((List) l);
        assertEquals(50, getInt(r, "getEdad"));
    }

    // =========================================================
    // MÉTODO 11: SalaryAvarage.promedioSalario
    // =========================================================

    @org.junit.jupiter.api.Test
    @DisplayName("M11 promedioSalario")
    void testPromedioSalario() {
        String fqn = "edu.emilio.aguilar.actividad.actividad3.process.metodos.SalaryAvarage$Empleado";
        List<Object> l = List.of(
                newEmpleado3(fqn, "A", 12000, 1),
                newEmpleado3(fqn, "B", 18000, 1)
        );
        assertEquals(15000.0, SalaryAvarage.promedioSalario((List) l), 1e-9);
    }

    // =========================================================
    // MÉTODO 12: SearchCaracter.primeraUbicacion
    // =========================================================

    @org.junit.jupiter.api.Test
    @DisplayName("M12 primeraUbicacion")
    void testPrimeraUbicacion() {
        assertEquals(1, SearchCaracter.primeraUbicacion("hola", 'o'));
        assertEquals(-1, SearchCaracter.primeraUbicacion("hola", 'x'));
    }

    // =========================================================
    // MÉTODO 13: SystemsDepartment.contarEmpleadosSistemas
    // =========================================================

    @org.junit.jupiter.api.Test
    @DisplayName("M13 contarEmpleadosSistemas")
    void testContarEmpleadosSistemas() {
        String fqn = "edu.emilio.aguilar.actividad.actividad3.process.metodos.SystemsDepartment$Empleado";
        List<Object> l = List.of(
                newEmpleado4(fqn, "A", 1, 1, "Sistemas"),
                newEmpleado4(fqn, "B", 1, 1, "Ventas")
        );
        assertEquals(1, SystemsDepartment.contarEmpleadosSistemas((List) l));
    }

    // =========================================================
    // MÉTODO 14: ValidatePalindromo.esPalindromo
    // =========================================================

    @org.junit.jupiter.api.Test
    @DisplayName("M14 esPalindromo")
    void testEsPalindromo() {
        assertTrue(ValidatePalindromo.esPalindromo("ana"));
        assertFalse(ValidatePalindromo.esPalindromo("hola"));
    }

    // =========================================================
    // MÉTODO 15: VowelCounter.contarVocales
    // =========================================================

    @org.junit.jupiter.api.Test
    @DisplayName("M15 contarVocales")
    void testContarVocales() {
        assertEquals(2, VowelCounter.contarVocales("hola"));
        assertEquals(0, VowelCounter.contarVocales("bcdf"));
    }
}
