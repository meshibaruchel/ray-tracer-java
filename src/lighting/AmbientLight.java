package lighting;

import primitives.Color;

/**
 * The AmbientLight class represents ambient light in a scene, which provides a constant base illumination.
 * This class is used to simulate the effect of ambient lighting in 3D rendering.
 */
public class AmbientLight extends Light {
    //A static constant representing no ambient light (black color).
    public static final AmbientLight NONE = new AmbientLight(Color.BLACK);

    /**
     * Constructs an AmbientLight object with the specified intensity.
     *
     * @param IA the intensity of the ambient light, represented as a {@link Color} object.
     */
    public AmbientLight(Color IA) {
        super(IA);
    }
}