/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit5TestClass.java to edit this template
 */

import static com.mycompany.prueba3.Prueba3.dia_laboral;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 *
 * @author tarde
 */
public class Pruebas_de_codigo {
    
    public Pruebas_de_codigo() {
    }
    
    @BeforeEach
    public void setUp() {
    }
    
    @AfterEach
    public void tearDown() {
    }
    @Test
    public void pruebaLunes() {
        assertEquals(dia_laboral("Lunes"), true);
    }
    
    @Test
    public void pruebaluNes() {
        assertEquals(dia_laboral("luNes"), false);
    }
    
    @Test
    public void pruebamartes() {
        assertEquals(dia_laboral("martes"), false);
    }
    
    @Test
    public void pruebaMartes() {
        assertEquals(dia_laboral("Martes"), true);
    }
    
    @Test
    public void pruebaMiercoles() {
        assertEquals(dia_laboral("Miercoles"), true);
    }
    
    @Test
    public void pruebaMierjueves() {
        assertEquals(dia_laboral("Mierjueves"), false);
    }
    
    @Test
    public void pruebaJueves() {
        assertEquals(dia_laboral("Jueves"), true);
    }
    
    @Test
    public void pruebaJUeves() {
        assertEquals(dia_laboral("JUeves"), false);
    }
    
    @Test
    public void pruebaViernes() {
        assertEquals(dia_laboral("Viernes"), true);
    }
    
    @Test
    public void pruebaViErNeS() {
        assertEquals(dia_laboral("ViErNeS"), false);
    }
    
    @Test
    public void pruebaSabado() {
        assertEquals(dia_laboral("Sabado"), false);
    }
    
    @Test
    public void pruebaSaBaDo() {
        assertEquals(dia_laboral("SaBaDo"), false);
    }
    
    @Test
    public void pruebaDomingo() {
        assertEquals(dia_laboral("Domingo"), false);
    }
    
    @Test
    public void pruebadomingo() {
        assertEquals(dia_laboral("domingo"), false);
    }
    
    @Test
    public void pruebadiarandom() {
        assertEquals(dia_laboral("diarandom"), false);
    }
}
