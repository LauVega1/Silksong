package decorator;

import static org.junit.Assert.*;
import org.junit.Before;
import org.junit.Test;
import entidades.Enemigo;
import entidades.Hornet;
import entidades.TipoEstado;
import strategy.AtaquePerforante;

public class EntidadItemDecoratorTests {
    
    private Hornet hornet;
    private TestDecorator decorator;
    
    // Decorador de prueba para testing
    private static class TestDecorator extends EntidadItemDecorator {
        public TestDecorator(Hornet hornet) {
            super(hornet);
        }
    }
    
    @Before
    public void setUp() {
        hornet = new Hornet("Hornet", 100, 15);
        decorator = new TestDecorator(hornet);
    }
    
    @Test
    public void testDelegacionAtacar() {
        Enemigo enemigo = new Enemigo("Test", 50, 5, new AtaquePerforante());
        decorator.equiparAtaque(new AtaquePerforante());
        
        // No debería lanzar excepción
        decorator.atacar(enemigo);
    }
    
    @Test
    public void testDelegacionCambiarEstado() {
        // No debería lanzar excepción
        decorator.cambiarEstado(TipoEstado.ATURDIDO);
    }
    
    @Test
    public void testDelegacionRecibirDano() {
        double vidaInicial = decorator.getVidaActual();
        decorator.recibirDano(20);
        assertEquals(vidaInicial - 20, decorator.getVidaActual(), 0.01);
    }
    
    @Test
    public void testDelegacionGetters() {
        assertEquals("Hornet", decorator.getNombre());
        assertEquals(15, decorator.getDanoBase(), 0.01);
        assertEquals(100, decorator.getVidaActual(), 0.01);
        assertEquals(100, decorator.getVidaMaxima(), 0.01);
        assertTrue(decorator.estaViva());
    }
    
    @Test
    public void testDelegacionEquiparAtaque() {
        decorator.equiparAtaque(new AtaquePerforante());
        // No debería lanzar excepción al atacar
        decorator.atacar(new Enemigo("Test", 50, 5, null));
    }
    
    @Test
    public void testDelegacionRecuperarVida() {
        decorator.recibirDano(40);
        decorator.recuperarVida(20);
        assertEquals(80, decorator.getVidaActual(), 0.01);
    }
}