package primitives;


/**
 * The Point class represents a point in 3D space.
 * A point is defined by its coordinates in 3D space and provides methods for various operations such as addition, subtraction, and distance calculations.
 */
public class Point {

    //Coordinates of the point in 3D.
    protected final Double3 coordinates;

    //A constant representing the origin point (0, 0, 0).
    public final static Point ZERO = new Point(0, 0, 0);

    /**
     * Constructs a new Point with the specified x, y, and z coordinates.
     *
     * @param x the x-coordinate
     * @param y the y-coordinate
     * @param z the z-coordinate
     */
    public Point(double x, double y, double z) {
        coordinates = new Double3(x, y, z);
    }

    /**
     * Constructor with a {@link Double3} object.
     *
     * @param x the {@link Double3} object representing the coordinates
     */
    Point(Double3 x) {
        coordinates = x;
    }

    /**
     * Subtracts the given point from this point and returns the resulting vector.
     *
     * @param a the point to subtract
     * @return the resulting {@link Vector}
     */
    public Vector subtract(Point a) {
        Double3 d = this.coordinates.subtract(a.coordinates);
        Vector v = new Vector(d);
        return v;
    }

    /**
     * Adds the given vector to this point and returns the resulting point.
     *
     * @param a the vector to add
     * @return the resulting {@link Point}
     */
    public Point add(Vector a) {
        Double3 d = this.coordinates.add(a.coordinates);
        Point p = new Point(d);
        return p;
    }

    /**
     * Calculates the squared distance between this point and the given point.
     *
     * @param a the point to calculate the distance to
     * @return the squared distance
     */
    public double distanceSquared(Point a) {
        double x = this.coordinates.d1() - a.coordinates.d1();
        double y = this.coordinates.d2() - a.coordinates.d2();
        double z = this.coordinates.d3() - a.coordinates.d3();
        return x * x + y * y + z * z;
    }

    /**
     * Calculates the distance between this point and the given point.
     *
     * @param a the point to calculate the distance to
     * @return the distance
     */
    public double distance(Point a) {
        return Math.sqrt(this.distanceSquared(a));
    }

    /**
     * Compares this point to the specified object. The result is true if and only if the argument is not null and is a {@link Point} object that represents the same coordinates as this object.
     *
     * @param obj the object to compare this {@link Point} against
     * @return true if the given object represents a {@link Point} equivalent to this point, false otherwise
     */
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Point point = (Point) obj;
        return coordinates.equals(point.coordinates);
    }

    /**
     * Returns a string representation of this point.
     *
     * @return a string representation of this point
     */
    @Override
    public String toString() {
        return "Point{" + "coordinates=" + coordinates + '}';
    }

//    /**
//     * Returns the X-coordinate of the point.
//     * @return the X-coordinate
//     */
//    public double getX() {
//        return coordinates.d1();
//    }
//
//    /**
//     * Returns the Y-coordinate of the point.
//     * @return the Y-coordinate
//     */
//    public double getY() {
//        return coordinates.d2();
//    }
//
//    /**
//     * Returns the Z-coordinate of the point.
//     * @return the Z-coordinate
//     */
//    public double getZ() {
//        return coordinates.d3();
//    }


    /**
     * Returns the coordinate value at a specified index.
     * The index should be 0 for x, 1 for y, and 2 for z.
     *
     * @param index the index of the coordinate (0 for x, 1 for y, 2 for z)
     * @return the coordinate value at the specified index
     * @throws IllegalArgumentException if the index is not 0, 1, or 2
     */
    public double get(int index) {
        return switch (index) {
            case 0 -> getX();
            case 1 -> getY();
            case 2 -> getZ();
            default -> throw new IllegalArgumentException("Invalid axis index for Point: " + index);
        };
    }

    /**
     * Returns the x-coordinate of the point.
     *
     * @return the x-coordinate
     */
    public double getX() {
        return coordinates.d1();
    }

    /**
     * Returns the y-coordinate of the point.
     *
     * @return the y-coordinate
     */
    public double getY() {
        return coordinates.d2();
    }

    /**
     * Returns the z-coordinate of the point.
     *
     * @return the z-coordinate
     */
    public double getZ() {
        return coordinates.d3();
    }
}