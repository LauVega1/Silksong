package decorator;

import static org.junit.Assert.*;
import org.junit.Before;
import org.junit.Test;
import entidades.Hornet;

public class DadosMagnetitaTests {
    
    private Hornet hornet;
    private DadosMagnetita hornetConDados;
    
    @Before
    public void setUp() {
        hornet = new Hornet("Hornet", 100, 15);
        hornetConDados = new DadosMagnetita(hornet);
    }
    
    @Test
    public void testRecibirDanoConEsquiva() {
        double vidaInicial = hornetConDados.getVidaActual();
        
        // Ejecutar múltiples veces para probar la probabilidad
        for (int i = 0; i < 100; i++) {
            hornetConDados.recibirDano(10);
        }
        
        // La vida final debería ser mayor que si hubiera recibido todo el daño
        assertTrue(hornetConDados.getVidaActual() > vidaInicial - 1000);
    }
    
    @Test
    public void testMetodosDelegados() {
        // Verificar que los métodos se delegan correctamente
        assertEquals("Hornet", hornetConDados.getNombre());
        assertEquals(15, hornetConDados.getDanoBase(), 0.01);
        assertTrue(hornetConDados.estaViva());
    }
}