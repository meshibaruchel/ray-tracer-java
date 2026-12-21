package geometries;

import org.junit.jupiter.api.Test;
import primitives.Point;
import primitives.Ray;
import primitives.Vector;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for the {@link Triangle} class.
 */
class TriangleTests {
    /**
     * Test method for {@link Triangle#Triangle(Point, Point, Point)}.
     */

    @Test
    void testConstructor() {
        // ============ Equivalence Partitions Tests ==============
        // TC01: Testing the constructor of Triangle with three points
        Point p1 = new Point(0, 0, 0);
        Point p2 = new Point(1, 0, 0);
        Point p3 = new Point(0, 1, 0);
        //TC00: Check that the constructor does not throw an exception
        assertDoesNotThrow(
                () -> new Triangle(p1, p2, p3),
                "Failed to create triangle with valid points");

        // =============== Boundary Values Tests ==================
        // TC10: two points (p1) are identical
        assertThrows(
                IllegalArgumentException.class,
                () -> new Triangle(p1, p1, p3),
                "Points should not be identical");

        // TC11: two points (p2) are identical
        assertThrows(
                IllegalArgumentException.class,
                () -> new Triangle(p1, p2, p2),
                "Points should not be identical");

        // TC12: two points (p3) are identical
        assertThrows(
                IllegalArgumentException.class,
                () -> new Triangle(p2, p3, p3),
                "Points should not be identical");

        // TC13: three points (p1) are identical
        assertThrows(
                IllegalArgumentException.class,
                () -> new Triangle(p1, p1, p1),
                "All three points should not be identical");

        // TC14: three points (p1, p2,p3) are collinear
        assertThrows(
                IllegalArgumentException.class,
                () -> new Triangle(new Point(0, 0, 0), new Point(2, 0, 0), new Point(3, 0, 0)),
                "All points should not be collinear");
    }

    /**
     * Test method for {@link Triangle#getNormal(Point)}.
     */
    @Test
    void testGetNormal() {
        // ============ Equivalence Partitions Tests ==============
        Triangle tr = new Triangle(new Point(1, 0, 0), new Point(1, 2, 0), new Point(0, 1, 0));

        // TC01: Testing the getNormal in Triangle
        assertEquals(new Vector(0, 0, 1),
                tr.getNormal(new Point(1, 1.5, 0)),
                "ERROR: getNormal in Triangle doesn't work properly");
    }

    /**
     * Test method for {@link Triangle#findIntersections(Ray)}.
     * This test validates the intersection points of a ray with the triangle.
     */
    @Test
    void testFindIntersections() {
        final Point p100 = new Point(1, 0, 0);
        final Point p030 = new Point(0, 3, 0);
        final Point p520 = new Point(5, 2, 0);
        Triangle triangle = new Triangle(p100, p030, p520);

        // ============ Equivalence Partitions Tests ==============
        Point p001 = new Point(0, 0, 1);
        var result = triangle.findIntersections(new Ray(p001, new Vector(2, 1, -1)));
        // TC01: Point is in the triangle (2 steps)
        //step 1 - confirm only one intersection point
        assertEquals(1,
                result.size(),
                "Wrong amount of points TC01");
        //step 2 - confirm correct intersection point
        assertEquals(new Point(2, 1, 0),
                result.getFirst(),
                "Wrong intersection point TC01");

        // TC02: Point against edge of triangle
        assertNull(triangle.findIntersections(new Ray(p001, new Vector(0, 2, -1))),
                "No intersecting point but found one - edge TC02");

        // TC03: Point against corner of triangle
        assertNull(triangle.findIntersections(new Ray(p001, new Vector(10, 2, -1))),
                "No intersecting point but found one - corner TC03");

        // =============== Boundary Values Tests ==================
        // TC11: Point on edge of triangle
        assertNull(triangle.findIntersections(new Ray(p001, new Vector(2.6, 0.8, -1))),
                "No intersecting point but found one - edge TC11");

        // TC12: Point on continuation of edge
        assertNull(triangle.findIntersections(new Ray(p001, new Vector(8, 3.5, 0))),
                "No intersecting point but found one - edge TC12");

        // TC13: Point on corner of triangle
        assertNull(triangle.findIntersections(new Ray(p001, new Vector(1, 0, -1))),
                "No intersecting point but found one - corner TC13");
    }
}