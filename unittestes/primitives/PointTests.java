package primitives;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

/**
 * Unit tests for the {@link Point} class.
 */
class PointTests {

    /**
     * Test method for {@link Point#subtract(Point)}.
     */
    @Test
    void testSubtract() {
        // ============ Equivalence Partitions Tests ==============
        Point p1 = new Point(1, 2, 3);
        Point p2 = new Point(4, 5, 6);
        Vector v = new Vector(-3, -3, -3);
        // TC01: generic subtract test
        assertEquals(v,
                p1.subtract(p2),
                "ERROR: subtract() wrong value");
        // =============== Boundary Values Tests ==================
        // TC11: subtract same point
        assertThrows(
                IllegalArgumentException.class,
                () -> p1.subtract(p1),
                "ERROR: subtract same point does not throw an exception when result is zero vector"
        );
    }

    /**
     * Test method for {@link Point#add(Vector)}.
     */
    @Test
    void testAdd() {
        // ============ Equivalence Partitions Tests ==============
        Point p1 = new Point(1, 2, 3);
        Vector v1 = new Vector(1, 2, 3);
        Vector v2 = new Vector(-1, -2, -3);
        // TC01: generic add test
        assertEquals(
                new Point(2, 4, 6),
                p1.add(v1),
                "ERROR:point + vector does not work correctly"
        );
        // =============== Boundary Values Tests ==================
        // TC11: add zero vector
        assertEquals(Point.ZERO,
                p1.add(v2),
                "ERROR: point + zero vector does not work correctly");
    }

    /**
     * Test method for {@link Point#add(Vector)}.
     */
    @Test
    void testDistanceSquared() {
        // ============ Equivalence Partitions Tests ==============
        Point p1 = new Point(1, 2, 3);
        Point p2 = new Point(4, 5, 6);
        double expected = 27;
        // TC01: generic distance squared test
        assertEquals(
                expected,
                p1.distanceSquared(p2),
                "ERROR: distanceSquared() wrong value"
        );
        // =============== Boundary Values Tests ==================
        // TC11: distance squared to itself
        assertEquals(
                0,
                p1.distanceSquared(p1),
                "ERROR: distanceSquared() to itself is not zero"
        );
    }

    /**
     * Test method for {@link Point#add(Vector)}.
     */
    @Test
    void testDistance() {
        // ============ Equivalence Partitions Tests ==============
        // TC01: generic distance test
        Point p1 = new Point(1, 2, 3);
        Point p2 = new Point(4, 5, 6);
        double expected = Math.sqrt(27);
        assertEquals(
                expected,
                p1.distance(p2),
                "ERROR: distance() wrong value"
        );
        // =============== Boundary Values Tests ==================
        // TC11: distance to itself
        assertEquals(
                0,
                p1.distance(p1),
                "ERROR: distance() to itself is not zero"
        );
    }

}