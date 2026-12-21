package geometries;

import lighting.LightSource;
import primitives.*;

import java.util.List;
import java.util.Objects;


/**
 * Intersectable interface represents an object that can be intersected by a Ray.
 * It provides a method to find intersection points between a ray and the geometry.
 */
public abstract class Intersectable {

    /**
     * The bounding box of the geometry, used for optimization in intersection calculations.
     * It is initialized to null and can be set by subclasses if needed.
     */
    protected AABB box = null;

    /**
     * Finds the intersection points of a given Ray with the geometry.
     *Using design pattern NVI
     * @param ray the ray to check for intersections
     * @return List of the shape's intersections with ray (Converting the intersection list to a point list)
     */
    public final List<Point> findIntersections(Ray ray){
        List<Intersection> intersections = calculateIntersections(ray,Double.POSITIVE_INFINITY);
        if(intersections == null){
            return null;
        }
        return intersections.stream().map(i-> i.point).toList();
    }

    /**
     * Finds the intersection points of a given Ray with the geometry within a specified distance.
     * Using design pattern NVI
     *
     * @param ray the ray to check for intersections
     * @param distance the maximum distance of the intersection from the head of the ray
     * @return a list of the intersection and the geometry that intersected
     */
    public final List<Intersection>calculateIntersections(Ray ray,double distance){
        if (box != null && !box.intersect(ray, distance)) return null;
        return calculateIntersectionsHelper(ray,distance);
    }
    /**
     * Finds the intersection points of a given Ray with the geometry.
     * This method is a convenience method that calls the calculateIntersections method
     * with a maximum distance of Double.POSITIVE_INFINITY.
     *
     * @param ray the ray to check for intersections
     * @return a list of the intersection and the geometry that intersected
     */
    public List<Intersection>calculateIntersections(Ray ray){
        return  calculateIntersections(ray,Double.POSITIVE_INFINITY);
    }


    /**
     * Abstract method to be implemented by subclasses to calculate intersections.
     * This method is called by the public findIntersections method.
     *Used to implement the NVI design pattern.
     * @param ray the ray to check for intersections
     * @param distance the maximum distance of the intersection from the head of the ray
     * @return return a list of the intersection and the geometry that intersected
     */
    protected abstract List<Intersection>calculateIntersectionsHelper(Ray ray,double distance);


    /**
     * Static internal helper class (fully passive data structure - PDS)
     * Represents an intersection between a ray and a geometry.
     * It contains the geometry and the intersection point.
     */
    public static class Intersection {
        //The geometry that was intersected by the ray
        public final Geometry geometry;
        //The point of intersection between the ray and the geometry
        public final Point point;
        //The material of the geometry at the intersection point
        public final Material material;
        //The normal vector at the intersection point
        public Vector normal;
        //The direction vector of the ray at the intersection point
        public Vector v;
        //The distance from the ray's origin to the intersection point
        public double vNormal;
        //The light source at the intersection point
        public LightSource light;
        //The direction vector from the intersection point to the light source
        public Vector l;
        //The distance from the intersection point to the light source
        public double lNormal;

        /**
         * Constructs an Intersection object with the specified geometry and point.
         *
         * @param geometry the geometry that was intersected by the ray
         * @param point the intersection point from the ray to the geometry
         */
        public Intersection(Geometry geometry, Point point){
            this.geometry=geometry;
            this.point=point;
            this.material = geometry != null ? geometry.getMaterial() : null;
        }

        /**
         * Returns the geometry of the intersection.
         *
         * @return the geometry of the intersection
         */
        @Override
        public String toString() {
            return " Intersection{" +
                    " geometry" +  geometry+
                    " point" + point+
                    '}';
        }

        /**
         * Checks if this Intersection is equal to another object.
         * Two Intersections are considered equal if they have the same geometry and point.
         *
         * @param o the object to compare with
         * @return true if the objects are equal, false otherwise
         */
        @Override
        public boolean equals(Object o) {
            if(this == o) return true;
            if (!(o instanceof Intersection that)) return false;
            return Objects.equals(geometry, that.geometry) && Objects.equals(point, that.point);
        }

        /**
         * Returns the hash code of this Intersection.
         * The hash code is calculated based on the geometry and point.
         *
         * @return the hash code of this Intersection
         */
        @Override
        public int hashCode() {
            int result = geometry.hashCode();
            result = 31 * result + point.hashCode();
            return result;
        }
    }
    /**
     * Returns the bounding box of the geometry.
     *
     * @return the bounding box
     */
    public AABB getBoundingBox() {
        return box;
    }

    /**
     * Abstract method to set the bounding box of the geometry.
     * This method must be implemented by subclasses to define their bounding box.
     */
    public abstract void setBoundingBox();
}
