package decorator;

import static org.junit.Assert.*;
import org.junit.Before;
import org.junit.Test;
import entidades.Hornet;

public class TobillerasDeVelocidadTests {
    
    private Hornet hornet;
    private TobillerasDeVelocidad hornetConTobilleras;
    
    @Before
    public void setUp() {
        hornet = new Hornet("Hornet", 100, 15);
        hornetConTobilleras = new TobillerasDeVelocidad(hornet);
    }
    
    @Test
    public void testModificarVelocidadDeMovimiento() {
        // No debería lanzar excepción
        hornetConTobilleras.modificarVelocidadDeMovimiento(1.5);
    }
    
    @Test
    public void testMetodosDelegados() {
        // Verificar que los métodos se delegan correctamente
        assertEquals("Hornet", hornetConTobilleras.getNombre());
        assertEquals(15, hornetConTobilleras.getDanoBase(), 0.01);
        assertEquals(100, hornetConTobilleras.getVidaActual(), 0.01);
        assertTrue(hornetConTobilleras.estaViva());
    }
}