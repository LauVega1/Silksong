package strategy;

import static org.junit.Assert.*;
import org.junit.Before;
import org.junit.Test;
import entidades.Enemigo;
import entidades.Hornet;
import entidades.TipoEstado;

public class AtaquePolipoTests {
    
    private AtaquePolipo polipo;
    private Hornet hornet;
    private Enemigo enemigo;
    
    @Before
    public void setUp() {
        polipo = new AtaquePolipo();
        hornet = new Hornet("Hornet", 100, 15);
        enemigo = new Enemigo("Enemigo", 50, 10, null);
    }
    
    @Test
    public void testCalcularAtaque() {
        double dano = polipo.calcularAtaque(16);
        assertEquals(16, dano, 0.01);
    }
    
    @Test
    public void testRealizarDanoAEnemigo() {
        double vidaInicial = enemigo.getVidaActual();
        polipo.realizarDano(14, enemigo, hornet);
        assertEquals(vidaInicial - 14, enemigo.getVidaActual(), 0.01);
    }
    
    @Test
    public void testEfectoAtaqueVeneno() {
        polipo.efectoDeEstadoAtaque(enemigo, hornet);
        assertEquals(TipoEstado.ENVENENADO, enemigo.getEstado());
    }
}