package factoryMethod;

import static org.junit.Assert.*;
import org.junit.Before;
import org.junit.Test;
import entidades.*;

public class FactoryCloacasTests {
    private FactoryCloacas factory;

    @Before
    public void setUp() {
        factory = new FactoryCloacas();
    }

    @Test
    public void testCrearEnemigoTrivial() {
        Enemigo trivial = factory.crearEnemigo(TipoEnemigo.TRIVIAL);
        
        assertNotNull(trivial);
        assertEquals("Trivial Cloaca", trivial.getNombre());
        assertTrue(trivial.getVidaMaxima() > 0);
        assertTrue(trivial.getDano() > 0);
        assertTrue(trivial.estaVivo());
    }

    @Test
    public void testCrearEnemigoTanque() {
        Enemigo tanque = factory.crearEnemigo(TipoEnemigo.TANQUE);
        
        assertNotNull(tanque);
        assertEquals("Tanque Cloaca", tanque.getNombre());
        assertTrue(tanque.getVidaMaxima() > 0);
        assertTrue(tanque.getDano() > 0);
        assertTrue(tanque.estaVivo());
    }

    @Test
    public void testCrearEnemigoAereo() {
        Enemigo aereo = factory.crearEnemigo(TipoEnemigo.AEREO);
        
        assertNotNull(aereo);
        assertEquals("Aereo Cloaca", aereo.getNombre());
        assertTrue(aereo.getVidaMaxima() > 0);
        assertTrue(aereo.getDano() > 0);
        assertTrue(aereo.estaVivo());
    }

    @Test
    public void testCrearEnemigoBoss() {
        Enemigo boss = factory.crearEnemigo(TipoEnemigo.BOSS);
        
        assertNotNull(boss);
        assertEquals("Boss Cloaca", boss.getNombre());
        assertTrue(boss.getVidaMaxima() > 0);
        assertTrue(boss.getDano() > 0);
        assertTrue(boss.estaVivo());
    }

    @Test
    public void testCompararEnemigos() {
        Enemigo trivial = factory.crearEnemigo(TipoEnemigo.TRIVIAL);
        Enemigo tanque = factory.crearEnemigo(TipoEnemigo.TANQUE);
        
        // El tanque debería tener más vida que el trivial
        assertTrue(tanque.getVidaMaxima() > trivial.getVidaMaxima());
    }

    @Test
    public void testEnemigosConEstrategiasDiferentes() {
        Enemigo trivial = factory.crearEnemigo(TipoEnemigo.TRIVIAL);
        Enemigo tanque = factory.crearEnemigo(TipoEnemigo.TANQUE);
        Hornet hornet = new Hornet("Hornet", 100, 15);
        
        // Verificar que ambos pueden atacar (tienen estrategia asignada)
        double vidaAntes = hornet.getVidaActual();
        trivial.atacar(hornet);
        assertTrue(hornet.getVidaActual() < vidaAntes);
        
        // Reiniciar hornet para el segundo ataque
        hornet = new Hornet("Hornet", 100, 15);
        vidaAntes = hornet.getVidaActual();
        tanque.atacar(hornet);
        assertTrue(hornet.getVidaActual() < vidaAntes);
    }

    @Test
    public void testEnemigosCreadosTienenAtaqueEquipado() {
        Enemigo trivial = factory.crearEnemigo(TipoEnemigo.TRIVIAL);
        Hornet hornet = new Hornet("Hornet", 100, 15);
        
        double vidaAntes = hornet.getVidaActual();
        trivial.atacar(hornet);
        
        // El enemigo debe poder atacar sin lanzar excepciones
        assertTrue(hornet.getVidaActual() < vidaAntes);
    }

    @Test
    public void testVariosEnemigosMismoTipo() {
        Enemigo enemigo1 = factory.crearEnemigo(TipoEnemigo.TRIVIAL);
        Enemigo enemigo2 = factory.crearEnemigo(TipoEnemigo.TRIVIAL);
        
        assertEquals(enemigo1.getNombre(), enemigo2.getNombre());
        assertEquals(enemigo1.getVidaMaxima(), enemigo2.getVidaMaxima(), 0.01);
        assertEquals(enemigo1.getDano(), enemigo2.getDano(), 0.01);
        
        // Pero son instancias diferentes
        assertNotSame(enemigo1, enemigo2);
    }

    @Test
    public void testTodosLosTiposEnemigos() {
        Enemigo trivial = factory.crearEnemigo(TipoEnemigo.TRIVIAL);
        Enemigo tanque = factory.crearEnemigo(TipoEnemigo.TANQUE);
        Enemigo aereo = factory.crearEnemigo(TipoEnemigo.AEREO);
        Enemigo boss = factory.crearEnemigo(TipoEnemigo.BOSS);
        
        assertNotNull(trivial);
        assertNotNull(tanque);
        assertNotNull(aereo);
        assertNotNull(boss);
    }

    @Test
    public void testBossTieneMasVidaQueTodos() {
        Enemigo trivial = factory.crearEnemigo(TipoEnemigo.TRIVIAL);
        Enemigo tanque = factory.crearEnemigo(TipoEnemigo.TANQUE);
        Enemigo boss = factory.crearEnemigo(TipoEnemigo.BOSS);
        
        // El boss debería ser el más fuerte
        assertTrue(boss.getVidaMaxima() >= tanque.getVidaMaxima());
        assertTrue(boss.getVidaMaxima() > trivial.getVidaMaxima());
    }
}