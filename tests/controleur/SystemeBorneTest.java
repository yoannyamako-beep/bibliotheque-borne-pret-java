package controleur;

import static org.junit.Assert.*;

import org.junit.Before;
import org.junit.Test;

public class SystemeBorneTest {

    private SystemeBorne systeme;

    @Before
    public void setUp() {
        systeme = new SystemeBorne();
    }

    @Test
    public void testConnexionValide() {
        boolean ok = systeme.validerIdentifiants("jean123", 1111);
        assertTrue(ok);
    }

    @Test
    public void testConnexionInvalide() {
        boolean ok = systeme.validerIdentifiants("jean123", 9999);
        assertFalse(ok);
    }

    @Test
    public void testPanierVideAuDepart() {
        systeme.validerIdentifiants("jean123", 1111);
        assertFalse(systeme.panierNonVide());
    }
}
