package renderer;

import primitives.Color;
import primitives.Ray;
import scene.Scene;

/**
 * The RayTracerBase class is an abstract class that serves as a base for ray tracing algorithms.
 * It provides a common interface for rendering scenes using ray tracing techniques.
 */
public abstract class RayTracerBase {

    /**
     * The scene to be rendered.
     * It is used to access the geometries and lighiting information of the scene.
     */
    protected final Scene scene;


    /**
     * Constructor for the RayTracerBase class.
     *
     * @pharam scene The scene to be renderer
     */
    public RayTracerBase(Scene scene) {
        this.scene = scene;
    }


    /**
     * Traces a ray through the scene and returns the color at the intersection point.
     * The method should handle the intersection colculation and shading based on the scene's geometries and lights.
     *
     * @param ray The ray to be traced
     * @return The color at the intersection point
     */
    public abstract Color traceRay(Ray ray);
}

