package geometries;

import geometries.AABB;
import primitives.Point;
import primitives.Ray;
import primitives.Vector;

import java.util.List;

import static primitives.Util.alignZero;
import static primitives.Util.isZero;

/**
 * The Plane class represents a plane in 3D space.
 * A plane is defined by a point on the plane and a normal vector.
 * It extends the Geometry class and implements the Intersectable interface.
 */
public class Plane extends Geometry {

    //Point on the plane.
    protected final Point point;
    //Normal to the plane.
    protected final Vector normal;

    /**
     * Constructs a new Plane using three points on the plane.
     * The normal vector is calculated as the cross product of two vectors formed by the points.
     *
     * @param x the first point on the plane
     * @param y the second point on the plane
     * @param z the third point on the plane
     */
    public Plane(Point x, Point y, Point z) {
        point = x;
        Vector a = y.subtract(x);
        Vector b = z.subtract(x);
        normal = a.crossProduct(b).normalize();
    }

    /**
     * Constructs a new Plane using a point and a normal vector.
     * The normal vector is normalized during construction.
     *
     * @param x the point on the plane
     * @param a the normal vector to the plane
     */
    public Plane(Point x, Vector a) {
        point = x;
        normal = a.normalize();
    }

    /**
     * Returns the normal vector to the plane at the given point.
     * For a plane, the normal vector is constant and does not depend on the point.
     *
     * @param p the point on the plane (not used in the calculation)
     * @return the normal vector to the plane
     */
    @Override
    public Vector getNormal(Point p) {
        return normal;
    }


    @Override
    public List<Intersection> calculateIntersectionsHelper(Ray ray,double distance) {
        Point p0 = ray.get_p0();
        Vector v = ray.get_dir();

        if (point.equals(p0)) {
            return null;
        }
        double nv = normal.dotProduct(v);// the formula's denominator of "t" (t =(n*(Q-P0))/nv)
        if (isZero(nv)) {
            return null; // The ray is parallel to the plane
        }

        Vector u = point.subtract(p0);
        double np0q0 = alignZero(normal.dotProduct(u));
        if (isZero(np0q0)) {
            return null; // The ray is in the plane
        }
        double t = alignZero(np0q0 / nv);
        if (t <= 0) {
            return null; // The intersection point is behind the ray's origin
        }
        return List.of(new Intersection(this,ray.getPoint(t))); // The intersection point
    }
    @Override
    public void setBoundingBox() {
        this.box=null;

    }

}