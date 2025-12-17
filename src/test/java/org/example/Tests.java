package org.example;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class QuadraticTrinomialTest {

    @Test
    void testTwoRoots() {
        Quadratic qt = new Quadratic(1, -5, 6);
        double[] roots = qt.solve();
        assertEquals(2, roots.length);
        assertTrue(roots[0] == 3 || roots[1] == 3);
        assertTrue(roots[0] == 2 || roots[1] == 2);
    }

    @Test
    void testOneRoot() {
        Quadratic qt = new Quadratic(1, -4, 4);
        double[] roots = qt.solve();
        assertEquals(1, roots.length);
        assertEquals(2.0, roots[0], 0.0001);
    }

    @Test
    void testNoRoots() {
        Quadratic qt = new Quadratic(1, 0, 1);
        double[] roots = qt.solve();
        assertEquals(0, roots.length);
    }

}