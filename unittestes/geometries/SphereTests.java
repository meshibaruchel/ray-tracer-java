package geometries;

import org.junit.jupiter.api.Test;
import primitives.Point;
import primitives.Ray;
import primitives.Vector;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for the {@link Sphere} class.
 */
class SphereTests {

    /**
     * A point used in some tests
     */
    private final Point p001 = new Point(0, 0, 1);
    /**
     * A point used in some tests
     */
    private final Point p100 = new Point(1, 0, 0);
    /**
     * A vector used in some tests
     */
    private final Vector v001 = new Vector(0, 0, 1);

    /**
     * Test method for {@link Sphere#Sphere(Point, double)}.
     */
    @Test
    void testConstructor() {
        // ============ Equivalence Partitions Tests ==============
        // TC01: Creating a proper ball
        Point center = new Point(0, 0, 0);
        double radius = 1;
        assertDoesNotThrow(() -> new Sphere(center, radius), "Failed to create sphere with valid center and radius");

        // =============== Boundary Values Tests ==================
        // TC01: Negative radius
        assertThrows(IllegalArgumentException.class,
                () -> new Sphere(center, -1),
                "Sphere should not be created with a negative radius");
        // TC02: Zero radius
        assertThrows(IllegalArgumentException.class,
                () -> new Sphere(center, 0),
                "Sphere should not be created with zero radius");

    }

    /**
     * Test method for {@link Sphere#getNormal(Point)}.
     */
    @Test
    void testGetNormal() {
        // ============ Equivalence Partitions Tests ==============
        Sphere sph1 = new Sphere(Point.ZERO, 1);
        Point pt = new Point(0, 0, 10);
        // TC01: Test the normal of the sphere
        assertEquals(new Vector(0, 0, 1), sph1.getNormal(pt));
    }


    /**
     * Test method for {@link geometries.Sphere#findIntersections(primitives.Ray)}.
     */
    @Test
    public void testFindIntersections() {
        Sphere sphere = new Sphere(p100, 1d);
        final Point gp1 = new Point(0.0651530771650466, 0.355051025721682, 0);
        final Point gp2 = new Point(1.53484692283495, 0.844948974278318, 0);
        final var exp = List.of(gp1, gp2);
        final Vector v310 = new Vector(3, 1, 0);
        final Vector v110 = new Vector(1, 1, 0);
        final Point p01 = new Point(-1, 0, 0);
        final Vector v = new Vector(1, 0, 0);
        final Vector v1 = new Vector(0, 1, 1);
        // ============ Equivalence Partitions Tests ==============
        // TC01: Ray's line is outside the sphere (0 points)
        assertNull(sphere.findIntersections(new Ray(p01, v110)), "Ray's line out of sphere");
        // TC02: Ray starts before and crosses the sphere (2 points)
        final var result1 = sphere.findIntersections(new Ray(p01, v310));
        assertNotNull(result1, "Can't be empty list");
        assertEquals(2, result1.size(), "Wrong number of points");
        assertEquals(exp, result1, "Ray crosses sphere");
        // TC03: Ray starts inside the sphere (1 point)
        assertEquals(List.of(gp2), sphere.findIntersections(new Ray(new Point(0.8, 0.6, 0), v310)), "Ray crosses sphere on one point");
        // TC04: Ray starts after the sphere (0 points)
        assertNull(sphere.findIntersections(new Ray(new Point(3, 0, 0), v110)), "Ray's line after the sphere");
        // =============== Boundary Values Tests ==================
        // **** Group 1: Ray's line crosses the sphere (but not the center)
        // TC11: Ray starts at sphere and goes inside (1 points)
        assertEquals(List.of(gp2), sphere.findIntersections(new Ray(gp1, v310)), "Ray starts at sphere and goes inside");
        // TC12: Ray starts at sphere and goes outside (0 points)
        assertNull(sphere.findIntersections(new Ray(new Point(2, 0, 0), v310)), "Ray starts at sphere and goes inside");
        // **** Group 2: Ray's line goes through the center
        // TC21: Ray starts before the sphere (2 points)
        assertEquals(List.of(new Point(0, 0, 0), new Point(2, 0, 0)), sphere.findIntersections(new Ray(p01, v)), "Ray starts before the sphere and need to be 2 intersections");
        // TC22: Ray starts at sphere and goes inside (1 points)
        assertEquals(List.of(new Point(2, 0, 0)), sphere.findIntersections(new Ray(new Point(0, 0, 0), v)), "Ray starts at sphere and goes inside");
        // TC23: Ray starts inside (1 points)
        assertEquals(List.of(new Point(2, 0, 0)), sphere.findIntersections(new Ray(new Point(0.5, 0, 0), new Vector(1, 0, 0))), "Ray starts inside ");            // TC24: Ray starts at the center (1 points)
        assertEquals(List.of(new Point(2, 0, 0)), sphere.findIntersections(new Ray(new Point(0.5, 0, 0), v)), "Ray starts at the center and need to be 1 intersection");
        // TC25: Ray starts at sphere and goes outside (0 points)
        assertNull(sphere.findIntersections(new Ray(new Point(2, 0, 0), v)), "Ray starts at sphere and goes outside");
        // TC26: Ray starts after sphere (0 points)
        assertNull(sphere.findIntersections(new Ray(new Point(3, 0, 0), v)), "Ray starts after sphere and need to be 0 intersections");
        // **** Group 3: Ray's line is tangent to the sphere (all tests 0 points)
        // TC31: Ray starts before the tangent point
        assertNull(sphere.findIntersections(new Ray(new Point(2, -1, -1), v1)), "Ray starts before the tangent point");
        // TC32: Ray starts at the tangent point
        assertNull(sphere.findIntersections(new Ray(new Point(2, 0, 0), v1)), "Ray starts at the tangent point");
        // TC33: Ray starts after the tangent point
        assertNull(sphere.findIntersections(new Ray(new Point(2, 2, 2), v1)), "Ray starts after the tangent point");
        // **** Group 4: Special cases
        // TC41: Ray's line is outside sphere, ray is orthogonal to ray start to sphere's center line
        assertNull(sphere.findIntersections(new Ray(new Point(3, 0, 0), v001)), "Ray's line is outside sphere, ray is orthogonal to ray start to sphere's center line");
        // TC42: Ray starts inside, ray is orthogonal to ray start to sphere's center line
        List<Point> expected = List.of(new Point(0.5, 0.5, Math.sqrt(0.5)));
        assertEquals(expected, sphere.findIntersections(new Ray(new Point(0.5, 0.5, 0), v001)),
                "Ray starts inside, ray is orthogonal to ray start to sphere's center line");
    }
}
