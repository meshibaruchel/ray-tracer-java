package geometries;

import geometries.AABB;
import primitives.Point;
import primitives.Ray;
import primitives.Vector;

import java.util.List;

import static primitives.Util.alignZero;

/**
 * The Sphere class represents a sphere in 3D space.
 * It extends the RadialGeometry class and adds a center point property.
 * A sphere is defined by its center point and radius.
 */
public class Sphere extends RadialGeometry {
    // The center point of the sphere
    private final Point center;

    /**
     * Constructs a new Sphere with the specified center point and radius.
     *
     * @param center the center point of the sphere
     * @param radius the radius of the sphere
     */
    public Sphere(Point center, double radius) {
        super(radius);
        this.center = center;
    }

    /**
     * Returns the normal vector to the sphere at the given point.
     * The normal is calculated as the vector from the center of the sphere
     * to the given point, normalized to a unit vector.
     *
     * @param point the point on the sphere
     * @return the normal vector to the sphere at the given point
     */
    @Override
    public Vector getNormal(Point point) {
        return point.subtract(center).normalize();
    }


    @Override
    public List<Intersection> calculateIntersectionsHelper(Ray ray, double distance) {
        Vector v = ray.get_dir();
        Point p0 = ray.get_p0();
        Point center = this.center;
        double radius = this.radius;

        if (p0.equals(center)) {
            return List.of(new Intersection(this, center.add(v.scale(radius))));
        }

        Vector u = center.subtract(p0);
        double tm = alignZero(v.dotProduct(u));
        double d2 = alignZero(u.lengthSquared() - tm * tm);
        double radiusSquared = radius * radius;

        if (d2 >= radiusSquared) {
            return null;
        }

        double th = alignZero(Math.sqrt(radiusSquared - d2));
        double t1 = alignZero(tm - th);
        double t2 = alignZero(tm + th);

        if (t1 <= 0 && t2 <= 0) {
            return null;
        }

        if (t1 > 0 && t2 > 0) {
            Point p1 = ray.getPoint(t1);
            Point p2 = ray.getPoint(t2);

            double dist1Squared = p0.distanceSquared(p1);
            double dist2Squared = p0.distanceSquared(p2);

            if (dist1Squared < dist2Squared) {
                return List.of(new Intersection(this, p1), new Intersection(this, p2));
            }
            return List.of(new Intersection(this, p2), new Intersection(this, p1));
        }

        if (t1 > 0) {
            return List.of(new Intersection(this, ray.getPoint(t1)));
        }

        return List.of(new Intersection(this, ray.getPoint(t2)));
    }

    @Override
    public void setBoundingBox() {
        Point min = center.subtract(new Vector(radius, radius, radius));
        Point max = center.add(new Vector(radius, radius, radius));
        this.box = new AABB(min, max);
    }
}
