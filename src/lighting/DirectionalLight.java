package lighting;

import primitives.Color;
import primitives.Point;
import primitives.Vector;

/**
 * Represents a directional light source that emits light in a specific direction.
 */
public class DirectionalLight extends Light implements LightSource{
    // The direction of the light
    private final Vector direction;

    /**
     * Constructor for a directional light.
     *
     * @param intensity the color intensity of the light
     * @param direction the direction of the light
     */
    public DirectionalLight(Color intensity, Vector direction) {
        super(intensity);
        this.direction = direction.normalize();
    }

    /**
     * Returns the intensity of the light at a given point.
     *
     * @param p the point at which the intensity is calculated
     * @return the intensity of the light
     */
    @Override
    public Color getIntensity(Point p) {
        return intensity;
    }

    /**
     * Returns the direction of the light at a given point.
     *
     * @param p the point at which the direction is calculated
     * @return the direction of the light
     */
    @Override
    public Vector getL(Point p) {
        return direction;
    }

    @Override
    public double getDistance(Point point) {
        // For directional light, the distance is considered infinite
        return Double.POSITIVE_INFINITY;
    }


}
