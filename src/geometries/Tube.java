package geometries;

import geometries.AABB;
import primitives.Point;
import primitives.Ray;
import primitives.Vector;

import java.util.List;

import static primitives.Util.isZero;


/**
 * The Tube class represents a tube in 3D space.
 * A tube is defined by a radius and an axis ray.
 */
public class Tube extends RadialGeometry {

    //Axis ray of the tube.
    protected final Ray axis;


    /**
     * Constructs a new Tube with the specified radius and axis ray.
     *
     * @param radius the radius of the tube
     * @param ray    the axis ray of the tube
     * @throws IllegalArgumentException if the radius is less than or equal to zero
     */
    public Tube(double radius, Ray ray) {
        super(radius);
        if (radius <= 0) {
            throw new IllegalArgumentException("Radius must be greater than zero");
        }
        axis = ray;
    }

    /**
     * Retrieves the normal vector to the tube at a given point.
     * The normal is calculated as the vector from the tube's axis to the given point.
     *
     * @param p the point on the tube
     * @return the normal vector to the tube at the given point
     * @throws IllegalArgumentException if the point lies on the axis ray
     */
    @Override
    public Vector getNormal(Point p) {

        Vector p0_p = p.subtract(axis.get_p0());
        double t = axis.get_dir().dotProduct(p0_p);
        Point o = axis.getPoint(t); // Using getPoint

        //given point is on axis ray
        if (p.equals(o))
            throw new IllegalArgumentException("point cannot be on the axis ray");

        // point is against tube origin point
        if (isZero(t))
            return p.subtract(axis.get_p0()).normalize();
            // any other point
        else
            return p.subtract(o).normalize();

    }

    @Override
    public  List<Intersection> calculateIntersectionsHelper(Ray ray,double distance) {
        return null;
    }

    @Override
    public void setBoundingBox() {
        this.box=null;


    }
}

