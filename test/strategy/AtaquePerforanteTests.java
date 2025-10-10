package strategy;

import static org.junit.Assert.*;
import org.junit.Before;
import org.junit.Test;
import entidades.Enemigo;
import entidades.Hornet;
import entidades.TipoEstado;

public class AtaquePerforanteTests {
    
    private AtaquePerforante perforante;
    private Hornet hornet;
    private Enemigo enemigo;
    
    @Before
    public void setUp() {
        perforante = new AtaquePerforante();
        hornet = new Hornet("Hornet", 100, 15);
        enemigo = new Enemigo("Enemigo", 50, 10, null);
    }
    
    @Test
    public void testCalcularAtaque() {
        double dano = perforante.calcularAtaque(18);
        assertEquals(18, dano, 0.01);
    }
    
    @Test
    public void testRealizarDano() {
        double vidaInicial = hornet.getVidaActual();
        perforante.realizarDano(12, hornet, enemigo);
        assertEquals(vidaInicial - 12, hornet.getVidaActual(), 0.01);
    }
    
    @Test
    public void testEfectoAtaqueSinEfecto() {
        perforante.efectoDeEstadoAtaque(enemigo, hornet);
        assertEquals(TipoEstado.NORMAL, enemigo.getEstado());
    }
}