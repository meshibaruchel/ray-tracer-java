package geometries;

import geometries.AABB;
import primitives.Point;
import primitives.Ray;
import primitives.Vector;

import java.util.List;

import static primitives.Util.isZero;

/**
 * The Cylinder class represents a cylinder in 3D space.
 * It extends the Tube class and adds a height property.
 * The cylinder is defined by an axis ray, a radius, and a height.
 */
public class Cylinder extends Tube {

    //The height of the cylinder.
    private final double height;

    /**
     * Constructs a new Cylinder with the specified axis ray, radius, and height.
     *
     * @param axisRay the axis ray of the cylinder
     * @param radius  the radius of the cylinder (must be positive)
     * @param height  the height of the cylinder (must be positive)
     * @throws IllegalArgumentException if the radius or height is not positive
     */
    public Cylinder(Ray axisRay, double radius, double height) {
        super(radius, axisRay);
        if (height <= 0) {
            throw new IllegalArgumentException("Height must be positive");
        }
        if (radius <= 0) {
            throw new IllegalArgumentException("Radius must be positive");
        }
        this.height = height;
    }

    /**
     * Returns the normal vector to the cylinder at the given point.
     * The normal vector is calculated based on the position of the point
     *
     * @param point the point on the cylinder
     * @return the normal vector to the cylinder at the given point
     */
    @Override
    public Vector getNormal(Point point) {
        Point p0 = axis.get_p0();//The point is on the bottom
        Vector vector, vector1;
        Point point1;
        // The point is exactly in the center.
        if (point.equals(p0)) {
            return axis.get_dir().scale(-1);
        }
        vector = p0.subtract(point);
        // The point on the bottom but not in the center
        if (isZero(vector.dotProduct(axis.get_dir()))) {
            return axis.get_dir().scale(-1);
        }

        point1 = p0.add(axis.get_dir().scale(height));

        // The point is exactly in the center.
        if (point.equals(point1)) {
            return axis.get_dir();
        }
        vector1 = point1.subtract(point);
        // The point on the top but not in the center
        if (isZero(vector1.dotProduct(axis.get_dir()))) {
            return axis.get_dir();
        }
        //The point on the side, handle it like a tube.
        return super.getNormal(point);
    }

    @Override
    public  List<Intersection> calculateIntersectionsHelper(Ray ray, double distance) {
        return null; // Implement the intersection logic here
    }
    @Override
    public void setBoundingBox() {
        Point base = axis.get_p0();
        Vector dir = axis.get_dir();
        Point top = base.add(dir.scale(height));

        Vector u = dir.findAnyOrthogonal().normalize();
        Vector v = dir.crossProduct(u).normalize();

        Point[] points = new Point[]{
                base.add(u.scale(radius)).add(v.scale(radius)),
                base.add(u.scale(radius)).add(v.scale(-radius)),
                base.add(u.scale(-radius)).add(v.scale(radius)),
                base.add(u.scale(-radius)).add(v.scale(-radius)),
                top.add(u.scale(radius)).add(v.scale(radius)),
                top.add(u.scale(radius)).add(v.scale(-radius)),
                top.add(u.scale(-radius)).add(v.scale(radius)),
                top.add(u.scale(-radius)).add(v.scale(-radius))
        };

        double minX = Double.POSITIVE_INFINITY;
        double minY = Double.POSITIVE_INFINITY;
        double minZ = Double.POSITIVE_INFINITY;
        double maxX = Double.NEGATIVE_INFINITY;
        double maxY = Double.NEGATIVE_INFINITY;
        double maxZ = Double.NEGATIVE_INFINITY;

        for (Point p : points) {
            double x = p.getX(), y = p.getY(), z = p.getZ();
            if (x < minX) minX = x;
            if (x > maxX) maxX = x;
            if (y < minY) minY = y;
            if (y > maxY) maxY = y;
            if (z < minZ) minZ = z;
            if (z > maxZ) maxZ = z;
        }

        this.box = new AABB(
                new Point(minX, minY, minZ),
                new Point(maxX, maxY, maxZ)
        );
    }
}