package scene;

import geometries.Geometries;
import lighting.AmbientLight;
import lighting.LightSource;
import primitives.Color;

import java.util.LinkedList;
import java.util.List;

/**
 * Represents a 3D scene containing geometries, lighting, and background settings.
 */
public class Scene {
    /**
     * The name of the scene.
     */
    public final String name;

    /**
     * The background color of the scene. Default is {@link Color#BLACK}.
     */
    public Color background = Color.BLACK;

    /**
     * The ambient light of the scene. Default is {@link AmbientLight#NONE}.
     */
    public AmbientLight ambientLight = AmbientLight.NONE;

    /**
     * The collection of geometries in the scene. Default is an empty {@link Geometries} object.
     */
    public Geometries geometries = new Geometries();

    /**
     * The list of light sources in the scene. Default is an empty list.
     */
   public List<LightSource> lights= new LinkedList<>();

    /**
     * Constructs a new Scene with the specified name.
     *
     * @param name the name of the scene
     */
    public Scene(String name) {
        this.name = name;
    }

    /**
     * Sets the background color of the scene.
     *
     * @param background the new background color, represented as a Color object
     * @return the current Scene instance (for method chaining)
     */
    public Scene setBackground(Color background) {
        this.background = background;
        return this;
    }

    /**
     * Sets the ambient light of the scene.
     *
     * @param ambientLight the new ambient light, represented as an AmbientLight object
     * @return the current Scene instance (for method chaining)
     */
    public Scene setAmbientLight(AmbientLight ambientLight) {
        this.ambientLight = ambientLight;
        return this;
    }

    /**
     * Sets the geometries of the scene.
     *
     * @param geometries the new collection of geometries, represented as a Geometries object
     * @return the current Scene instance (for method chaining)
     */
    public Scene setGeometries(Geometries geometries) {
        this.geometries = geometries;
        return this;
    }

    /**
     * Sets the list of light sources in the scene.
     *
     * @param lights the new list of light sources, represented as a List of LightSource objects
     * @return the current Scene instance (for method chaining)
     */
    public Scene setLights(List<LightSource> lights) {
        this.lights = lights;
        return this;
    }
}