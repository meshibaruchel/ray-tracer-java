package primitives;

import static primitives.Util.isZero;

/**
 * The Vector class represents a vector in 3D space.
 * A vector is defined by its coordinates in 3D space.
 * It extends the Point class.
 */
public class Vector extends Point {

    // Constants for the axes
    public static final Vector AXIS_X = new Vector(1, 0, 0);
    public static final Vector AXIS_Y = new Vector(0, 1, 0);
    public static final Vector AXIS_Z = new Vector(0, 0, 1);

    /**
     * Constructs a new Vector with the specified coordinates.
     *
     * @param coordinates the coordinates of the vector
     * @throws IllegalArgumentException if the coordinates are zero
     */
    public Vector(Double3 coordinates) {
        super(coordinates);
        if (coordinates.equals(Double3.ZERO)) {
            throw new IllegalArgumentException("ZERO vector not allowed");
        }
    }

    /**
     * Constructs a new Vector with the specified x, y, and z values.
     *
     * @param x the x-coordinate of the vector
     * @param y the y-coordinate of the vector
     * @param z the z-coordinate of the vector
     * @throws IllegalArgumentException if the coordinates are zero
     */
    public Vector(double x, double y, double z) {
        this(new Double3(x, y, z));
    }

    /**
     * Adds the specified vector to this vector.
     *
     * @param vector the vector to add
     * @return a new Vector that is the result of the addition
     */
    public Vector add(Vector vector) {
        return new Vector(coordinates.add(vector.coordinates));
    }

    /**
     * Scales this vector by the specified scalar.
     *
     * @param scalar the scalar to multiply the vector by
     * @return a new Vector that is the result of the scaling
     * @throws IllegalArgumentException if the scalar is zero
     */
    public Vector scale(double scalar) {
        if (isZero(scalar)) {
            throw new IllegalArgumentException("cannot scale by zero");
        }
        return new Vector(coordinates.scale(scalar));
    }


    /**
     * Computes the dot product of this vector and the specified vector.
     *
     * @param vector the vector to compute the dot product with
     * @return the dot product of the two vectors
     */
    public double dotProduct(Vector vector) {
        return coordinates.d1() * vector.coordinates.d1() +
                coordinates.d2() * vector.coordinates.d2() +
                coordinates.d3() * vector.coordinates.d3();
    }

    /**
     * Computes the cross product of this vector and the specified vector.
     *
     * @param vector the vector to compute the cross product with
     * @return a new Vector that is the result of the cross product
     */
    public Vector crossProduct(Vector vector) {
        double x = coordinates.d2() * vector.coordinates.d3() - coordinates.d3() * vector.coordinates.d2();
        double y = coordinates.d3() * vector.coordinates.d1() - coordinates.d1() * vector.coordinates.d3();
        double z = coordinates.d1() * vector.coordinates.d2() - coordinates.d2() * vector.coordinates.d1();
        return new Vector(new Double3(x, y, z));
    }

    /**
     * Computes the squared length of this vector.
     *
     * @return the squared length of the vector
     */
    public double lengthSquared() {
        double u1 = coordinates.d1();
        double u2 = coordinates.d2();
        double u3 = coordinates.d3();
        return u1 * u1 + u2 * u2 + u3 * u3;
    }

    /**
     * Computes the length of this vector.
     *
     * @return the length of the vector
     */
    public double length() {
        return Math.sqrt(lengthSquared());
    }

    /**
     * Normalizes this vector.
     *
     * @return a new Vector that is the normalized version of this vector
     */
    public Vector normalize() {
        double length = length();
        return new Vector(coordinates.reduce(length));
    }

    /**
     * Returns a string representation of this vector.
     *
     * @return a string representation of this vector
     */
    @Override
    public String toString() {
        return "Vector{} " + coordinates;
    }

    /**
     * Checks if this vector is equal to another object.
     *
     * @param o the object to compare with
     * @return true if the object is a Vector with the same coordinates, false otherwise
     */
    @Override
    public boolean equals(Object o) {
        return super.equals(o);
    }

    /**
     * Returns the hash code of this vector.
     *
     * @return the hash code of this vector
     */
    @Override
    public int hashCode() {
        return super.hashCode();
    }

    /**
     * Returns any vector orthogonal to this one.
     * The result is normalized.
     *
     * @return a normalized orthogonal vector
     */
    public Vector findAnyOrthogonal() {
        double x = this.coordinates.d1();
        double y = this.coordinates.d2();

        return !isZero(x) || !isZero(y) ? new Vector(-y, x, 0) :
                new Vector(0, -this.coordinates.d3(), y);
    }
}