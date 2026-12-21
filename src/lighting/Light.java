package lighting;

import primitives.Color;

/**
 * Base class for all lights such as point lights, directional lights, and spotlights.
 */
public class Light {
    //Light intensity using unlimited color(r,g,b)
    protected final Color intensity;

    /**
     * Initializes light's color intensity.
     * @param IA light intensity value.
     */
    protected Light(Color IA){
        this.intensity = IA;
    }

    /**
     * Gets the original light intensity of the.
     *
     * @return the intensity of the ambient light as a Color object.
     */
    public Color getIntensity() {
        return intensity;
    }
}
