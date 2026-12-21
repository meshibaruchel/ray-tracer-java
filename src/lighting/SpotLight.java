package lighting;

import primitives.Color;
import primitives.Point;
import primitives.Vector;

import static primitives.Util.alignZero;

/**
 * Represents a spotlight that emits light in a specific direction from a point.
 */
public class SpotLight extends  PointLight{
    // The direction of the spotlight
    private final Vector direction;


    /**
     * Constructor for a spotlight.
     *
     * @param intensity the color intensity of the light
     * @param position  the position of the light
     * @param direction the direction of the light
     */
    public SpotLight(Color intensity, Point position, Vector direction) {
        super(intensity, position);
        this.direction = direction.normalize();
    }

    /**
     * Sets the constant attenuation factor for the spotlight.
     *
     * @param kC the constant attenuation factor
     * @return the spotlight itself (for chaining)
     */
    @Override
    public SpotLight setkC(double kC) {
        super.setkC(kC);
        return this;
    }
    /**
     * Sets the linear attenuation factor for the spotlight.
     *
     * @param kL the linear attenuation factor
     * @return the spotlight itself (for chaining)
     */
    @Override
    public SpotLight setKl(double kL) {
        super.setKl(kL);
        return this;
    }
    /**
     * Sets the quadratic attenuation factor for the spotlight.
     *
     * @param kQ the quadratic attenuation factor
     * @return the spotlight itself (for chaining)
     */
    @Override
    public SpotLight setKq(double kQ) {
        super.setKq(kQ);
        return this;
    }

    /**
     * Returns the intensity of the light at a given point, scaled by the angle between the direction of the light and the vector to the point.
     *
     * @param p the point at which the intensity is calculated
     * @return the intensity of the light at that point
     */
    @Override
    public Color getIntensity(Point p) {
        Vector l = getL(p);
        if( l == null) {
            l=direction; // If the direction vector is null, return black color
        }
        double cos=alignZero(l.dotProduct(direction));
        if (cos <= 0) {
            return Color.BLACK; // If the angle is obtuse, return black color
        }
        return super.getIntensity(p).scale(cos);
    }

    /**
     * Returns the direction of the light at a given point.
     *
     * @param p the point at which the direction is calculated
     * @return the direction of the light at that point
     */
    @Override
    public Vector getL(Point p) {
        return super.getL(p);
    }

}
