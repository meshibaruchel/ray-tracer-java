package primitives;

import org.junit.jupiter.api.Test;

import java.util.LinkedList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;

class RayTests {

    @Test
    void testGetPoint() {
        // ============ Equivalence Partitions Tests ==============
        // TC01: point is in the middle of the ray
        Ray r1 = new Ray(new Point(1, 1, 1), new Vector(1, 1, 1));
        assertEquals(new Point(1 + 1 / Math.sqrt(3), 1 + 1 / Math.sqrt(3), 1 + 1 / Math.sqrt(3)), r1.getPoint(1), "Bad point for positive distance");

        // TC02: point is not in the middle of the ray
        Ray r2 = new Ray(new Point(1, 1, 1), new Vector(1, 1, 1));
        assertEquals(new Point(1 - 1 / Math.sqrt(3), 1 - 1 / Math.sqrt(3), 1 - 1 / Math.sqrt(3)),
                r2.getPoint(-1), "Bad point for negative distance");

        // =============== Boundary Values Tests ==================
        // TC03: point is at the beginning of the ray
        Ray r3 = new Ray(new Point(1, 1, 1), new Vector(1, 1, 1));
        assertEquals(new Point(1, 1, 1), r3.getPoint(0), "Bad point");
    }

    @Test
    void testFindClosestPoint() {
        //Create a ray wiith a starting point and directions
        Ray ray = new Ray(new Point(0, 0, 0), new Vector(1, 1, 1));

        // ============ Equivalence Partitions Tests ==============
        //TC01:A point in the middle of the list is closest to the beginning of the ray
        //Create a list of points
        List<Point> points2 = new LinkedList();
        points2.add(new Point(4, 4, 4));
        points2.add(new Point(5, 5, 5));
        points2.add(new Point(2, 2, 2));//Closest point נמצא באמצע
        points2.add(new Point(3, 3, 3));
        //Find the closest point to the ray
        Point closestPoint2 = ray.findClosestPoint(points2);
        //Check that the closest point is the first one in the list
        assertEquals(points2.get(2), closestPoint2);
        // =============== Boundary Values Tests ==================
        //TC02:The first point is closest to the beginning of the ray.
        //Create a list of points
        List<Point> points = new LinkedList();
        points.add(new Point(1, 1, 1));//Closest point נמצא בהתחלה
        points.add(new Point(2, 2, 2));
        points.add(new Point(3, 3, 3));
        points.add(new Point(4, 4, 4));
        //Find the closest point to the ray
        Point closestPoint1 = ray.findClosestPoint(points);
        //Check that the closest point is the first one in the list
        assertEquals(points.get(0), closestPoint1);

        //TC03:The last point is closest to the beginning of the ray
        //Create a list of points
        List<Point> points3 = new LinkedList();
        points3.add(new Point(4, 4, 4));
        points3.add(new Point(5, 5, 5));
        points3.add(new Point(2, 2, 2));
        points3.add(new Point(1, 1, 1));//Closest point נמצא בסוף
        //Find the closest point to the ray
        Point closestPoint3 = ray.findClosestPoint(points3);
        //Check that the closest point is the first one in the list
        assertEquals(points3.get(3), closestPoint3);

        //TC04:Empty list (null – expected result – n)
        //Find the closest point to the ray
        Point closestPoint4 = ray.findClosestPoint(null);//Test with null list
        //Check that the closest point is the first one in the list
        assertNull(closestPoint4);
    }
}