package geometries;

import org.junit.jupiter.api.Test;
import primitives.Point;
import primitives.Ray;
import primitives.Vector;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for the {@link Plane} class.
 */
class PlaneTests {
    /**
     * Test method for {@link Plane#Plane(Point, Point, Point)}.
     */
    @Test
    void testConstructor() {
        // ============ Equivalence Partitions Tests ==============
        // TC01: Testing the constructor of Plane with three points
        Point p1 = new Point(0, 0, 0);
        Point p2 = new Point(1, 0, 0);
        Point p3 = new Point(0, 1, 0);
        Plane plane = new Plane(p1, p2, p3);

        // Check that the normal is orthogonal to the vectors
        Vector v1 = p2.subtract(p1); // Vector between p1 and p2
        Vector v2 = p3.subtract(p1); // Vector between p1 and p3
        Vector normal = plane.getNormal(p1);

        // Check that the normal is orthogonal to the vectors
        assertEquals(0, normal.dotProduct(v1), "ERROR: normal is not orthogonal to v1");
        assertEquals(0, normal.dotProduct(v2), "ERROR: normal is not orthogonal to v2");

        // Check that the normal length is 1
        assertEquals(1, normal.length(), 0.00001, "ERROR: normal is not normalized");

// =============== Boundary Values Tests ==================
        // TC10: two points (p1) are identical
        assertThrows(IllegalArgumentException.class,
                () -> new Plane(p1, p1, p3),
                "Points should not be identical");

        // TC11: two points (p2) are identical
        assertThrows(IllegalArgumentException.class,
                () -> new Plane(p1, p2, p2),
                "Points should not be identical");

        // TC12: two points (p3) are identical
        assertThrows(IllegalArgumentException.class,
                () -> new Plane(p1, p2, p1),
                "Points should not be identical");

        // TC13: three points (p1) are identical
        assertThrows(IllegalArgumentException.class,
                () -> new Plane(p1, p1, p1),
                "All three points should not be identical");

        // TC14: three points (p1, p2,p3) are collinear
        assertThrows(IllegalArgumentException.class,
                () -> new Plane(new Point(0, 0, 0), new Point(2, 0, 0), new Point(3, 0, 0)),
                "All points should not be collinear");


    }

    /**
     * Test method for {@link Plane#getNormal(Point)}.
     */
    @Test
    void testGetNormal() {
        // ============ Equivalence Partitions Tests ==============
        Point p1 = new Point(0, 0, 0);
        Point p2 = new Point(1, 0, 0);
        Point p3 = new Point(0, 1, 0);
        Plane plane = new Plane(p1, p2, p3);

        Vector normal = plane.getNormal(p1);

        // TC01: Testing the getNormal in Plane
        Vector expectedNormal = new Vector(0, 0, 1);
        assertEquals(expectedNormal, normal, "Normal is not calculated correctly");

        // TC02: Testing the length of the normal vector
        assertEquals(1, normal.length(), "Normal length is not 1");

        Vector v1 = p2.subtract(p1);
        Vector v2 = p3.subtract(p1);
        // TC03: Testing the normal vector is perpendicular to the plane
        assertEquals(0, normal.dotProduct(v1), "Normal is not perpendicular to vector v1");
        // TC04: Testing the normal vector is perpendicular to the plane
        assertEquals(0, normal.dotProduct(v2), "Normal is not perpendicular to vector v2");
    }

    /**
     * Test method for {@link Plane#findIntersections(Ray)}.
     * This method is used to find the intersection points of a ray with the plane.
     */
    @Test
    void testFindIntersections() {
        // ============ EP: The Ray must be neither orthogonal nor parallel to the plane ==============
        Plane plane = new Plane(new Point(1, 0, 1), new Point(0, 1, 1), new Point(1, 1, 1));

        // TC01: Ray intersects the plane
        assertEquals(List.of(new Point(1, 0.5, 1)), plane.findIntersections(new Ray(new Point(0, 0.5, 0), new Vector(1, 0, 1))), "Ray intersects the plane"
        );

        // TC02: Ray does not intersect the plane
        assertNull(plane.findIntersections(new Ray(new Point(0, 0.5, 2), new Vector(1, 2, 5))), "Ray does not intersect the plane");

        // ============ Boundary Values Tests ==============

        //**** Group 1: Ray is parallel to the plane
        // TC10: The ray included in the plane
        assertNull(plane.findIntersections(new Ray(new Point(1, 2, 1), new Vector(1, 0, 0))), "Ray is parallel to the plane, the ray included in the plane");
        // TC11: The ray not included in the plane
        assertNull(plane.findIntersections(new Ray(new Point(1, 2, 2), new Vector(1, 0, 0))), "Ray is parallel to the plane, the ray not included in the plane");
        //**** Group 2: Ray is orthogonal to the plane
        // TC20: according to p0 ,before the plane
        assertEquals(List.of(new Point(1, 1, 1)), plane.findIntersections(new Ray(new Point(1, 1, 0), new Vector(0, 0, 1))), "Ray is orthogonal to the plane, according to p0 ,before the plane");
        // TC21: according to p0 ,in the plane
        assertNull(plane.findIntersections(new Ray(new Point(1, 2, 1), new Vector(0, 0, 1))), "Ray is orthogonal to the plane, according to p0 ,in the plane");
        // TC22: according to p0 ,after the plane
        assertNull(plane.findIntersections(new Ray(new Point(1, 2, 2), new Vector(0, 0, 1))), "Ray is orthogonal to the plane, according to p0 ,after the plane");
        //**** Group 3: Ray is neither orthogonal nor parallel to the plane
        // TC30: Ray begins before the plane
        assertNull(plane.findIntersections(new Ray(new Point(2, 4, 1), new Vector(2, 3, 5))), "Ray is neither orthogonal nor parallel to ray and begins at the plane");
        //TC31: Ray begins in the same point which appears as reference point in the plane
        assertNull(plane.findIntersections(new Ray(new Point(1, 0, 1), new Vector(2, 3, 5))), "Ray is neither orthogonal nor parallel to ray and begins in the same point which appears as reference point in the plane");

    }

}