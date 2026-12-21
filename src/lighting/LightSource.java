package lighting;

import primitives.Color;
import primitives.Point;
import primitives.Vector;

/**
 * Interface representing a light source in a 3D scene.
 * It provides methods to get the intensity and direction of the light at a specific point.
 */
public interface LightSource {

    /**
     * Returns the intensity of the light at a given point.
     *
     * @param p the point at which the intensity is calculated
     * @return the intensity of the light
     */
    Color getIntensity(Point p);
    /**
     * Returns the direction of the light at a given point.
     *
     * @param p the point at which the direction is calculated
     * @return the normalized direction vector from the light to point
     */
    Vector getL(Point p);

    /**
     * Returns the distance from the light source to a given point in space.
     * @param point the point in 3D space for which the distance is computed
     * @return the distance from the light source to point
     */
    double getDistance(Point point);
}
