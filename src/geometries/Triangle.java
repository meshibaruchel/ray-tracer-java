package geometries;

import primitives.Point;
import primitives.Ray;
import primitives.Vector;

import java.util.List;

import static primitives.Util.alignZero;


/**
 * The Triangle class represents a triangle in 3D space.
 * It extends the Polygon class and inherits its properties and methods.
 * A triangle is defined by three vertices and lies in a single plane.
 */
public class Triangle extends Polygon {

    /**
     * Constructs a new Triangle with the specified vertices.
     *
     * @param p1 the first vertex of the triangle
     * @param p2 the second vertex of the triangle
     * @param p3 the third vertex of the triangle
     */
    public Triangle(Point p1, Point p2, Point p3) {
        super(p1, p2, p3);
    }


    @Override
    public List<Intersection> calculateIntersectionsHelper(Ray ray,double distance) {
        List<Point> intersections = plane.findIntersections(ray);
        if (intersections == null) {
            return null;
        }

        Vector v = ray.get_dir();
        Point p0 = ray.get_p0();
        // barycentric coordinates
        Vector edge1 = vertices.get(0).subtract(ray.get_p0());
        Vector edge2 = vertices.get(1).subtract(ray.get_p0());
        Vector edge3 = vertices.get(2).subtract(ray.get_p0());


        Vector h = edge1.crossProduct(edge2).normalize();
        Vector h1 = edge2.crossProduct(edge3).normalize();
        Vector h2 = edge3.crossProduct(edge1).normalize();

        double dot1 = alignZero(v.dotProduct(h));
        double dot2 = alignZero(v.dotProduct(h1));
        double dot3 = alignZero(v.dotProduct(h2));

        if (dot1 == 0) {
            return null; // This ray is parallel to this triangle.
        }
        if ((dot1 > 0 && dot2 > 0 && dot3 > 0) || (dot1 < 0 && dot2 < 0 && dot3 < 0)) {
            return List.of(new Intersection(this,intersections.get(0)));
        }
        return null;
    }
}