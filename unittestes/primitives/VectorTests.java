package primitives;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for the {@link Vector} class.
 */
class VectorTests {

    private static final double DELTA = 0.00001;

    /**
     * Test method for the {@link Vector#Vector(double, double, double)} constructor.
     */
    @Test
    void testConstructor() {
        // ============ Equivalence Partitions Tests ==============
        // TC01: Correct vector
        assertDoesNotThrow(
                () -> new Vector(1, 2, 3),
                "Failed constructing a correct vector based on coordinates"
        );

        // =============== Boundary Values Tests ==================
        // TC10: Zero vector
        assertThrows(
                IllegalArgumentException.class,
                () -> new Vector(0, 0, 0),
                "ERROR: zero vector throws wrong exception"
        );
        // TC11: Vector with one coordinate = 0
        assertThrows(
                IllegalArgumentException.class,
                () -> new Vector(Double3.ZERO),
                "ERROR: zero vector throws wrong exception"
        );
    }

    /**
     * Test method for {@link Vector#add(Vector)}.
     */
    @Test
    void testAdd() {
        // ============ Equivalence Partitions Tests ==============
        Vector V1 = new Vector(1, 2, 3);
        Vector V2 = new Vector(4, 5, 6);
        // TC01: generic add test
        assertEquals(new Vector(5, 7, 9), V1.add(V2), "ERROR: add() wrong value"
        );
        // =============== Boundary Values Tests ==================
        // TC11: add opposite vector
        assertThrows(
                IllegalArgumentException.class,
                () -> V1.add(new Vector(-1, -2, -3)),
                "ERROR: add() with opposite vector does not throw an exception"
        );
    }

    /**
     * Test method for {@link Vector#subtract(Vector)}.
     */
    @Test
    void testSubtract() {
        // ============ Equivalence Partitions Tests ==============
        // TC01: generic subtract test
        Vector V1 = new Vector(1, 2, 3);
        Vector V2 = new Vector(4, 5, 6);
        assertEquals(new Vector(-3, -3, -3), V1.subtract(V2), "ERROR: subtract() wrong value");
        // =============== Boundary Values Tests ==================
        // TC11: subtract same vector
        assertThrows(
                IllegalArgumentException.class,
                () -> V1.subtract(V1),
                "ERROR: subtract same vector does not throw an exception"
        );
    }

    /**
     * Test method for {@link Vector#scale(double)}.
     */
    @Test
    void testScale() {
        // ============ Equivalence Partitions Tests ==============
        Vector V1 = new Vector(1, 2, 3);
        // TC01: generic scale test
        assertEquals(
                new Vector(2, 4, 6),
                V1.scale(2),
                "ERROR: scale() wrong value"
        );
        // =============== Boundary Values Tests ==================
        // TC02: scale by negative number
        assertThrows(
                IllegalArgumentException.class,
                () -> V1.scale(0),
                "ERROR: scale() by zero does not throw an exception"
        );
    }

    /**
     * Test method for {@link Vector#dotProduct(Vector)}.
     */
    @Test
    void testDotProduct() {
        // ============ Equivalence Partitions Tests ==============
        Vector V1 = new Vector(1, 2, 3);
        Vector V2 = new Vector(4, 5, 6);
        // TC01: generic dot product test
        assertEquals(
                32,
                V1.dotProduct(V2),
                0.00001,
                "ERROR: dotProduct() wrong value"
        );
        // =============== Boundary Values Tests ==================
        // TC11: orthogonal vectors dot product with zero vector test (result 0)
        assertThrows(
                IllegalArgumentException.class,
                () -> V1.dotProduct(new Vector(0, 0, 0)),
                "ERROR: dotProduct() with zero vector does not throw an exception"
        );
    }

    /**
     * Test method for {@link Vector#crossProduct(Vector)}.
     */
    @Test
    void testCrossProduct() {
        // ============ Equivalence Partitions Tests ==============
        Vector v123 = new Vector(0, 0, 1);
        Vector v03M2 = new Vector(1, 0, 0);
        Vector vr = v123.crossProduct(v03M2);
        // TC01: Test that length of cross-product is proper (orthogonal vectors taken
        // for simplicity)
        assertEquals(
                v123.length() * v03M2.length(),
                vr.length(),
                DELTA,
                "crossProduct() wrong result length"
        );
        assertEquals(
                0,
                vr.dotProduct(v123),
                "crossProduct() result is not orthogonal to 1st operand"
        );
        assertEquals(
                0,
                vr.dotProduct(v03M2),
                "crossProduct() result is not orthogonal to 2nd operand"
        );
        // =============== Boundary Values Tests ==================
        // TC11: test zero vector from cross-product of parallel vectors
        Vector vM2M4M6 = new Vector(0, 0, 25);
        assertThrows(
                IllegalArgumentException.class,
                () -> v123.crossProduct(vM2M4M6),
                "crossProduct() for parallel vectors does not throw an exception"
        );
    }

    /**
     * Test method for {@link Vector#lengthSquared()}.
     */
    @Test
    void testLengthSquared() {
        Vector V4 = new Vector(1, 2, 2);
        // ============ Equivalence Partitions Tests ==============
        // TC01: generic length squared test
        assertEquals(
                9,
                V4.lengthSquared(),
                0.00001,
                "ERROR: lengthSquared() wrong value"
        );
        // =============== Boundary Values Tests ==================
        // TC11: length squared of zero vector
        assertThrows(
                IllegalArgumentException.class,
                () -> new Vector(0, 0, 0).lengthSquared(),
                "ERROR: lengthSquared() of zero vector does not throw an exception"
        );
    }

    /**
     * Test method for {@link Vector#length()}.
     */
    @Test
    void testLength() {
        Vector V4 = new Vector(1, 2, 2);
        // ============ Equivalence Partitions Tests ==============
        // TC01: generic length test
        assertEquals(
                3,
                V4.length(),
                0.00001,
                "ERROR: length() wrong value"
        );
    }

    /**
     * Test method for {@link Vector#normalize()}.
     */
    @Test
    void testNormalize() {
        Vector v = new Vector(0, 3, 4);
        Vector n = v.normalize();

        // ============ Equivalence Partitions Tests ==============
        // TC01: Simple test
        assertEquals(1d, n.lengthSquared(), 0.00001, "wrong normalized vector length");
        // =============== Boundary Values Tests ==================
        // TC02: Test cross product of normalized vector
        assertThrows(IllegalArgumentException.class,
                () -> v.crossProduct(n),
                "normalized vector is not in the same direction");

        assertEquals(new Vector(0, 0.6, 0.8), n, "wrong normalized vector");
    }

}