package lighting;

import primitives.Color;
import primitives.Point;
import primitives.Vector;

import java.util.List;

import static renderer.Blackboard.generateCircleGrid;

/**
 * Represents a point light source that emits light from a specific position in all directions.
 */
public class PointLight extends Light implements LightSource{
    // The position of the point light
    private final Point position;
    // Constant attenuation factor
    double kC=1;
    // Linear attenuation factor
    double kL=0;
    // Quadratic attenuation factor
    double kQ=0;
    /**
     * The radius of the light source, defining its physical size for soft shadows.
     * A larger radius results in softer shadows.
     */
    protected double radius = 4;


    /**
     * Constructor for a point light.
     *
     * @param intensity the color intensity of the light
     * @param position  the position of the light
     */
    public PointLight(Color intensity, Point position) {
        super(intensity);
        this.position = position;
    }

    /**
     * Sets the constant attenuation factor.
     *
     * @param kC the constant attenuation factor
     * @return the point light itself (for chaining)
     */
    public PointLight setkC(double kC) {
        this.kC = kC;
        return this;
    }
    /**
     * Sets the linear attenuation factor.
     *
     * @param kL the linear attenuation factor
     * @return the point light itself (for chaining)
     */
    public PointLight setKl(double kL) {
        this.kL = kL;
        return this;
    }

    /**
     * Sets the quadratic attenuation factor.
     *
     * @param kQ the quadratic attenuation factor
     * @return the point light itself (for chaining)
     */
    public PointLight setKq(double kQ) {
        this.kQ = kQ;
        return this;
    }

    /**
     * Returns the intensity of the light at a given point.
     *
     * @param p the point at which the intensity is calculated
     * @return the intensity of the light, adjusted for distance and attenuation
     */
    @Override
    public Color getIntensity(Point p) {
        double disSquared = position.distanceSquared(p);
        double dis = position.distance(p);
        return getIntensity().scale(1 / (kC + kL * dis + kQ * disSquared));
    }

    /**
     * Returns the direction of the light at a given point.
     *
     * @param p the point at which the direction is calculated
     * @return the direction of the light
     */
    @Override
    public Vector getL(Point p) {
        try {
            return p.subtract(position).normalize();
        } catch (ArithmeticException e) {
            return null;
        }
    }

    @Override
    public double getDistance(Point point) {
        // The distance from the point light to the given point
        return position.distance(point);
    }
    /**
     * Returns the radius of the light source, which defines its physical size for soft shadows.
     * @return the  radius of the light source.
     */
    public double getRadius() {
        return radius;
    }

    /**
     * set the radius of the light source.
     * @param radius the radius of the light source.
     * @return the point light itself (for chaining)
     */
    public PointLight setRadius(double radius) {
        this.radius = radius;
        return this;
    }
    /**
     * Generates a list of normalized vectors from a given point towards various sampled locations
     * on the light source's circular area. This is used for calculating soft shadows.
     * The light source is treated as a circular area rather than a single point.
     *
     * @param p The point in the scene from which the light is being sampled (e.g., an intersection point).
     * @param gridResolution The resolution of the grid used to sample points on the light's circular area.
     * A higher resolution means more sample points, leading to smoother soft shadows
     * @return A list of vectors representing the grid.
     * Returns an empty list or a list containing only the main 'L' vector if radius is zero or
     * soft shadows are not effectively enabled via configuration.
     */
    public List<Vector> getLs(Point p, int gridResolution) {
        return generateCircleGrid(
                getL(p),
                position,
                radius,
                gridResolution
        ).stream()
                .map(point -> p.subtract(point).normalize())
                .toList();
    }

}
