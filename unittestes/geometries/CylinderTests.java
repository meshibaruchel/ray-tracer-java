package geometries;

import org.junit.jupiter.api.Test;
import primitives.Point;
import primitives.Ray;
import primitives.Vector;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for the {@link Cylinder} class.
 */
class CylinderTests {
    //Test method for {@link Cylinder#Cylinder(Ray, double, double)}.
    @Test
    void testConstructor() {
        // ============ Equivalence Partitions Tests ==============
        // TC01: Testing the constructor of Cylinder with a valid axis ray and radius
        Point p0 = new Point(0, 0, 0);
        Vector dir = new Vector(0, 0, 1);
        Ray axisRay = new Ray(p0, dir);
        double radius = 5.0;
        double height = 10.0;
        // ensure there are no exceptions
        assertDoesNotThrow(() -> new Cylinder(axisRay, radius, height),
                "Failed to create cylinder with valid axis ray and radius");

        // =============== Boundary Values Tests ==================
        // TC10: Check that the constructor throws an exception in case of negative radius
        assertThrows(IllegalArgumentException.class,
                () -> new Cylinder(axisRay, -5.0, height),
                "ERROR: Constructor should throw exception for negative radius");

        // TC11: Check that the constructor throws an exception in case of zero radius
        assertThrows(IllegalArgumentException.class,
                () -> new Cylinder(axisRay, 0.0, height),
                "ERROR: Constructor should throw exception for zero radius");

    }

    // Test method for {@link Cylinder#getNormal(Point)}.
    @Test
    void testGetNormal() {
        // Define the cylinder
        Point p0 = new Point(0, 0, 0); // The starting point of the cylinder's axis
        Vector dir = new Vector(0, 0, 1); // The direction vector of the cylinder's axis
        Ray axisRay = new Ray(p0, dir); // Ray representing the cylinder's axis
        double height = 10.0; // Height of the cylinder
        double radius = 1.0; // Radius of the cylinder
        Cylinder cylinder = new Cylinder(axisRay, radius, height);

        // ============ Equivalence Partitions Tests =============
        // TC01: Point on the side surface of the cylinder
        Point pointSide = new Point(1, 0, 5);
        Vector expectedNormalSide = new Vector(1, 0, 0); // The expected normal on the side surface
        //ensure |result| = expectedNormalSide
        assertEquals(expectedNormalSide, cylinder.getNormal(pointSide),
                "ERROR: getNormal() does not return the correct normal for the side surface");

        // TC02: Point on the bottom base but not at the center
        Point pointBottomEdge = new Point(1, 0, 0);
        Vector expectedNormalBottomEdge = new Vector(0, 0, -1); // The expected normal on the bottom base
        //ensure |result| = expectedNormalBottomEdge
        assertEquals(expectedNormalBottomEdge, cylinder.getNormal(pointBottomEdge),
                "ERROR: getNormal() does not return the correct normal for the bottom base");

        // TC04: Point on the top base but not at the center
        Point pointTopEdge = new Point(1, 0, 10);
        Vector expectedNormalTopEdge = new Vector(0, 0, 1); // The expected normal on the top base
        //ensure |result| = expectedNormalTopEdge
        assertEquals(expectedNormalTopEdge, cylinder.getNormal(pointTopEdge),
                "ERROR: getNormal() does not return the correct normal for the top base");

        // ============ Boundary Values Tests =============
        // TC05: Point at the center of the bottom base
        Point pointBottomCenter = new Point(0, 0, 0);
        Vector expectedNormalBottomCenter = new Vector(0, 0, -1); // The expected normal at the center of the bottom base
        //ensure |result| = expectedNormalBottomCenter
        assertEquals(expectedNormalBottomCenter, cylinder.getNormal(pointBottomCenter),
                "ERROR: getNormal() does not return the correct normal for the center of the bottom base");

        // TC06: Point at the center of the top base
        Point pointTopCenter = new Point(0, 0, 10);
        Vector expectedNormalTopCenter = new Vector(0, 0, 1); // The expected normal at the center of the top base
        //ensure |result| = expectedNormalTopCenter
        assertEquals(expectedNormalTopCenter, cylinder.getNormal(pointTopCenter),
                "ERROR: getNormal() does not return the correct normal for the center of the top base");

        // TC07: Point at the edge connecting the bottom base to the side surface
        Point pointBottomConnection = new Point(1, 0, 0); // Point on the edge between the bottom base and side surface
        Vector expectedNormalBottomConnection = new Vector(0, 0, -1); // The expected normal at this edge
        //ensure |result| = expectedNormalBottomConnection
        assertEquals(expectedNormalBottomConnection, cylinder.getNormal(pointBottomConnection),
                "ERROR: getNormal() does not return the correct normal for the edge of the bottom base");

        // TC08: Point at the edge connecting the top base to the side surface
        Point pointTopConnection = new Point(1, 0, 10); // Point on the edge between the top base and side surface
        Vector expectedNormalTopConnection = new Vector(0, 0, 1); // The expected normal at this edge
        //ensure |result| = expectedNormalTopConnection
        assertEquals(expectedNormalTopConnection, cylinder.getNormal(pointTopConnection),
                "ERROR: getNormal() does not return the correct normal for the edge of the top base");
    }
}