package geometries;

/**
 * The RadialGeometry class is an abstract base class for all geometries
 * that have a radial shape, such as spheres and cylinders.
 *
 */
public abstract class RadialGeometry extends Geometry
{
    //radius of the radial geometry
    protected  final double radius;

    /**
     * Constructs a new RadialGeometry with the specified radius.
     *
     * @param a the radius of the geometry
     * @throws IllegalArgumentException if the radius is less than or equal to zero
     */
    public RadialGeometry(double a)
    {
        radius = a;

        if (a <= 0)
        {
            throw new IllegalArgumentException("Radius must be greater than zero");
        }
    }

    /**
     * Returns the radius of the radial geometry.
     *
     * @return the radius of the geometry
     */
    public double getRadius()
    {
        return radius;
    }
}
