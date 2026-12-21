package primitives;

import java.util.List;
import java.util.Objects;

import static primitives.Util.isZero;
import geometries.Intersectable.Intersection;

/**
 * The Ray class represents a ray in 3D space.
 * A ray is defined by a starting point and a direction vector.
 */
public class Ray {
    //The starting point of the ray.
    public final Point _p0;
    //The direction vector of the ray.
    public final Vector _dir;

    /**
     * A small delta value used to avoid shadow acne and self-intersection issues.
     * This value is used to offset the intersection point slightly away from the surface.
     */
    public static final double DELTA = 0.1;
    /**
     * Constructs a new Ray with the specified starting point and direction vector.
     *
     * @param p0  the starting point of the ray
     * @param dir the direction vector of the ray
     */
    public Ray(Point p0, Vector dir) {
        _p0 = p0;
        _dir = dir.normalize();
    }
    /**
     * Construct a ray with starting point, direction and normal.
     * This constructor ensures that the reflected and refracted rays
     * won't intersect the geometry again (avoid self-intersections).
     * @param p the starting point of the ray
     * @param direction the direction vector of the ray
     * @param normal the surface normal at the point of origin
     */
    public Ray(Point p, Vector direction, Vector normal) {
        this._dir = direction.normalize();
        Vector deltaVector = normal;
        if (direction.dotProduct(normal) < 0) {
            deltaVector = normal.scale(-DELTA);
        } else {
            deltaVector = normal.scale(DELTA);
        }
        this._p0 = p.add(deltaVector);
    }
    /**
     * Returns the starting point of the ray.
     *
     * @return the starting Point of the ray
     */
    public Point get_p0() {
        return _p0;
    }

    /**
     * Returns the direction vector of the ray.
     *
     * @return the direction Vector of the ray
     */
    public Vector get_dir() {
        return _dir;
    }

    /**
     * Calculates a point on the ray at a given distance from the starting point.
     *
     * @param distance the distance from the starting point
     * @return the Point on the ray at the specified distance
     */
    public Point getPoint(double distance) {
        if (isZero(distance)) {
            return _p0;
        }
        try {
            return _p0.add(_dir.scale(distance));
        }catch (IllegalArgumentException e) {
            return _p0; // If the distance is zero or negative, return the starting point
        }
    }

    /**
     * Finds the closest intersection point on the ray to a given list of intersections.
     *
     * @param intersections List of Intersection objects to check.
     * @return the closest Intersection object, or null if the list is empty or null.
     */
    public Intersection  findClosestIntersection(List<Intersection> intersections) {
        if (intersections == null || intersections.isEmpty()) {
            return null;//return null if the list is empty or null
        }
        Intersection closest = null;
        double minDistance = Double.POSITIVE_INFINITY;

        for (Intersection inter : intersections) {
            double ptDistance = get_p0().distance(inter.point);//ץץץץץ
            if (ptDistance < minDistance) {
                minDistance = ptDistance;
                closest = inter;
            }
        }
        return closest;
    }

    /**
     * Finds the closest point on the ray by calling findClosestIntersection with a list of Point objects.
     *
     * @param points the List of Point objects to check the closest point against head of the ray.
     * @return the closest Point on the ray, or  null if the list is empty or null.
     */
    public Point findClosestPoint(List<Point> points) {
        return points == null || points.isEmpty() ? null
                : findClosestIntersection(points.stream()
                .map(p -> new Intersection(null, p))
                .toList()).point;
    }

    /**
     * Checks if this ray is equal to another object.
     *
     * @param o object the object to compare with
     * @return true if the object is a Ray with the same starting point and direction, false otherwise
     */
    @Override
    public boolean equals(Object o) {
        if (!(o instanceof Ray ray)) return false;
        return Objects.equals(_p0, ray._p0) && Objects.equals(_dir, ray._dir);
    }

    /**
     * Returns the hash code of this ray.
     *
     * @return the hash code of this ray
     */

    @Override
    public int hashCode() {
        return Objects.hash(_p0, _dir);
    }

    /**
     * Returns a string representation of this ray.
     *
     * @return a string representation of this ray
     */
    @Override
    public String toString() {
        return "primitives.Ray{" +
                "_p0=" + _p0 +
                ", _dir=" + _dir +
                '}';
    }
}
