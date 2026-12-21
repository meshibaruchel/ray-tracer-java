package geometries;

import org.junit.jupiter.api.Test;
import primitives.Point;
import primitives.Ray;
import primitives.Vector;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

/**
 * Unit tests for the {@link Tube} class.
 */

class TubeTests {

    /**
     * Delta value for accuracy when comparing the numbers of type 'double' in assertEquals
     */
    private static final double DELTA = 0.000001;

    /**
     * Test method for {@link Tube#Tube(double, Ray)}constructor.
     */

    @Test
    void testConstructor() {
        // ============ Equivalence Partitions Tests ==============
        double radius = 5.0;
        Ray axisRay = new Ray(new Point(0, 0, 0), new Vector(0, 1, 0));
        Tube tube = new Tube(radius, axisRay);
        // TC00: Check that the radius is saved correctly
        assertEquals(radius, tube.getRadius(), "ERROR: Tube radius is incorrect");
        // TC01: Check that the axis ray is saved correctly
        assertEquals(axisRay, tube.axis, "ERROR: Tube axis is incorrect");

        // =============== Boundary Values Tests ==================
        // TC10: Check that the constructor throws an exception in case of negative radius        assertThrows(IllegalArgumentException.class,
        assertThrows(IllegalArgumentException.class,
                () -> new Tube(-5.0, axisRay),
                "ERROR: Constructor should throw exception for negative radius");

        // TC11: Check that the constructor throws an exception in case of zero radius
        assertThrows(IllegalArgumentException.class,
                () -> new Tube(0.0, axisRay),
                "ERROR: Constructor should throw exception for zero radius");
        // TC12: Check that the constructor throws an exception in case of null axis ray
        assertThrows(IllegalArgumentException.class,
                () -> new Tube(5.0, new Ray(new Point(0, 0, 0), new Vector(0, 0, 0))),
                "ERROR: Constructor should throw exception for zero direction vector");
    }

    /**
     * Test method for {@link geometries.Tube#getNormal(primitives.Point)}.
     */
    @Test
    void testGetNormal() {
        // ============ Equivalence Partitions Tests ==============
        Tube tube = new Tube(1, new Ray(new Point(0, 0, 0), new Vector(0, 0, 1)));
        Point p1 = new Point(1, 0, 5);
        Vector normal1 = tube.getNormal(p1);

        // TC01: Test the normal of the tube
        assertEquals(
                new Vector(1, 0, 0),
                normal1,
                "ERROR: Normal is incorrect for a point on the tube surface");
        // =============== Boundary Values Tests ==================
        // TC10: Test the case when (P - P0) is orthogonal to v
        Point point3 = new Point(1, 0, 1);
        Vector normal3 = tube.getNormal(point3);
        Vector v = new Vector(0, 0, 1);
        assertEquals(1, normal3.length(), DELTA, "Wrong normal length for orthogonal case");
        assertEquals(0, normal3.dotProduct(v), DELTA, "Normal is not orthogonal to the tube's direction");
    }
}
