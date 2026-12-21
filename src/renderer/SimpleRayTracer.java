package renderer;

import geometries.Intersectable.Intersection;
import lighting.LightSource;
import lighting.PointLight;
import primitives.Color;
import primitives.Double3;
import primitives.Ray;
import primitives.Vector;
import scene.Scene;

import java.util.LinkedList;
import java.util.List;

import static primitives.Util.alignZero;
import static primitives.Util.isZero;

/**
 * SimpleRayTracer class is the basic class for ray tracing
 */
public class SimpleRayTracer extends RayTracerBase {
    /**
     * Maximum recursion level for reflection/refraction calculations
     */
    private static final int MAX_CALC_COLOR_LEVEL = 10;

    /**
     * Minimum threshold for reflection/refraction coefficient
     */
    private static final double MIN_CALC_COLOR_K = 0.001;

    /**
     * Initial coefficient value for reflection/refraction calculations
     */
    private static final Double3 INITIAL_K = Double3.ONE;

    /**
     * Indicates whether soft shadows are enabled.
     * Soft shadows create a more realistic lighting effect by simulating
     * the gradual transition between light and shadow.
     */
    private boolean softShadows =  false;// Default setting for soft shadows

    /**
     * The resolution of the grid used for soft shadow calculations.
     * A higher resolution results in smoother shadows but increases computation time.
     */
    private int gridResolution = 5;

    /**
     * Constructor for SimpleRayTracer class.
     *
     * @param scene the scene to be rendered
     */
    public SimpleRayTracer(Scene scene) {
        super(scene);
    }

    /**
     * Sets whether soft shadows should be enabled or disabled.
     * Soft shadows create a more realistic lighting effect by simulating
     * the gradual transition between light and shadow.
     *
     * @param softShadows true to enable soft shadows, false to disable them
     * @return the current instance of SimpleRayTracer for method chaining
     */
    public SimpleRayTracer setSoftShadows(boolean softShadows) {
        this.softShadows = softShadows;
        return this;
    }

    /**
     * Sets the resolution of the grid used for soft shadow calculations.
     * A higher resolution results in smoother shadows but increases computation time.
     *
     * @param grid the resolution of the grid (number of subdivisions)
     * @return the current instance of SimpleRayTracer for method chaining
     */
    public SimpleRayTracer setGridResolution(int grid) {
        this.gridResolution = grid;
        return this;
    }

    /**
     * Traces a ray through the scene and calculates the color at the intersection point.
     * If there are no intersections, it returns the background color of the scene.
     *
     * @param ray the ray to trace
     * @return the color at the intersection point or the background color if no intersection occurs
     */
    @Override
    public Color traceRay(Ray ray) {
        Intersection closestIntersection = findClosestIntersection(ray);
        if (closestIntersection == null) {
            return scene.background;
        }
        return calcColor(closestIntersection, ray);
    }

    /**
     * Finds the closest intersection point on the ray.
     *
     * @param ray the ray to check for intersections
     * @return the closest Intersection object, or null if no intersections found
     */
    private Intersection findClosestIntersection(Ray ray) {
        List<Intersection> intersections = scene.geometries.calculateIntersections(ray, Double.POSITIVE_INFINITY);
        if (intersections == null || intersections.isEmpty()) {
            return null;
        }
        return ray.findClosestIntersection(intersections);
    }

    /**
     * The method implements Simple Phong Reflection Model for calculating the color at the intersection point.
     *
     * @param intersection point and its geometry
     * @param ray          incoming ray direction that intersects the geometry
     * @return the final color
     */
    private Color calcColor(Intersection intersection, Ray ray) {
        if (!preprocessIntersection(intersection, ray.get_dir()))
            return Color.BLACK;

        Color color = scene.ambientLight.getIntensity().scale(intersection.material.kA);
        return color.add(calcColor(intersection, MAX_CALC_COLOR_LEVEL, INITIAL_K));
    }

    /**
     * Recursive color calculation method.The method implements simple Phong
     * Reflection Model for calculating the color at the intersection point.
     *
     * @param intersection point and its geometry
     * @param level        the remaining levels of recursion for recursion
     * @param k            the accumulated attenuation factor for recursion
     * @return the final color
     */
    private Color calcColor(Intersection intersection, int level, Double3 k) {
        Color color = calcColorLocalEffects(intersection, k);
        return level == 1 || k.lowerThan(MIN_CALC_COLOR_K) ? color : color.add(calcGlobalEffects(intersection, level - 1, k));
    }

    /**
     * Calculates global effects (reflection and refraction) at the intersection point.
     *
     * @param intersection intersection cache
     * @param level        the current recursion level
     * @param k            triple attenuation factor of reflection/refraction
     * @return the global effects color
     */
    private Color calcGlobalEffects(Intersection intersection, int level, Double3 k) {
        return calcGlobalEffect(constructReflectedRay(intersection), level, k, intersection.material.kR)
                .add(calcGlobalEffect(constructRefractedRay(intersection), level, k, intersection.material.kT));
    }

    /**
     * Calculate a global effect (reflection or refraction).
     *
     * @param ray   the secondary ray (reflected or refracted)
     * @param level the current recursion level
     * @param k     the accumulated recursion attenuation factor
     * @param kx    the reflection or refraction attenuation factor
     * @return the global effect color
     */
    private Color calcGlobalEffect(Ray ray, int level, Double3 k, Double3 kx) {
        var kkx = k.product(kx);
        if (kkx.lowerThan(MIN_CALC_COLOR_K)) return Color.BLACK;

        var intersection = findClosestIntersection(ray);
        if (intersection == null) return scene.background.scale(kx);

        return preprocessIntersection(intersection, ray.get_dir())
                ? calcColor(intersection, level - 1, kkx).scale(kx)
                : Color.BLACK;
    }


    /**
     * Function to construct  reflected ray from the given point in reflected from
     * the surface direction of the original ray.The generated ray head will be
     * moved across the normal line in ray's direction.
     *
     * @param intersection the desired intersection cache
     * @return new reflected ray
     */
    private Ray constructReflectedRay(Intersection intersection) {
        Vector n = intersection.normal;
        Vector r = intersection.v.subtract(n.scale(2 * intersection.vNormal));
        return new Ray(intersection.point, r, n);
    }


    /**
     * Constructs a refracted ray from the intersection point in the direction of the original ray.
     * The generated ray head will be moved across the normal line in the ray's direction.
     *
     * @param intersection the desired intersection cache
     * @return new refracted ray
     */
    private Ray constructRefractedRay(Intersection intersection) {
        return new Ray(intersection.point, intersection.v, intersection.normal);
    }

    /**
     * Preprocesses the intersection by initializing its fields.
     * This method sets the ray direction vector, normal vector, and the dot product of the normal and ray direction.
     * It also checks if the dot product is equal to zero, and returns false,and true otherwise.
     *
     * @param intersection the intersection to preprocess
     * @param v            the direction vector of the intersecting ray
     * @return true if the dot product of the normal and ray direction is non-zero, otherwise false
     */
    public boolean preprocessIntersection(Intersection intersection, Vector v) {
        intersection.v = v.normalize();
        intersection.normal = intersection.geometry.getNormal(intersection.point);
        intersection.vNormal = intersection.v.dotProduct(intersection.normal);

        return !isZero(intersection.vNormal);
    }

    /**
     * Initializes the fields related to the light source at intersection,
     * and returns false if both dot products are equal to zero, and true otherwise
     *
     * @param intersection the intersection to update
     * @param light        the source light
     * @return false if both dot products are equal to zero, and true otherwise
     */
    public boolean setLightSource(Intersection intersection, LightSource light) {
        intersection.light = light;
        intersection.l = light.getL(intersection.point);
        intersection.lNormal = intersection.l.dotProduct(intersection.normal);
        return alignZero(intersection.lNormal * intersection.vNormal) > 0;
    }

    /**
     * Calculates the color intensity in a point of intersection on the surface of a geometry body
     *
     * @param intersection point and its geometry.
     * @param k            accumulated attenuation factor for recursion.
     * @return the color of the local effect.
     */
    private Color calcColorLocalEffects(Intersection intersection, Double3 k) {
        Color color = intersection.geometry.getEmission();

        for (LightSource light : scene.lights) {
            // Always set the light source for the main calculation
            if (!setLightSource(intersection, light))
                continue;

            List<Vector> vectorsL = new LinkedList<>();
            vectorsL.add(light.getL(intersection.point));

            if (softShadows && light instanceof PointLight pointLight) {
                vectorsL.addAll(pointLight.getLs(intersection.point, gridResolution));
            }

            Color totalColorFromLight = Color.BLACK;

            for (Vector l : vectorsL) {
                // Update intersection.l to current vector for transparency calculation
                intersection.l = l.normalize();
                intersection.lNormal = intersection.l.dotProduct(intersection.normal);

                if (alignZero(intersection.lNormal * intersection.vNormal) <= 0)
                    continue;

                Double3 ktr = transparency(intersection);
                if (ktr.lowerThan(MIN_CALC_COLOR_K))
                    continue;

                Color iL = light.getIntensity(intersection.point).scale(ktr);
                Color lightContribution = iL.scale(calcDiffusive(intersection).add(calcSpecular(intersection)));
                totalColorFromLight = totalColorFromLight.add(lightContribution);
            }

            if (softShadows && vectorsL.size() > 1) {
                totalColorFromLight = totalColorFromLight.reduce(vectorsL.size());
            }
            color = color.add(totalColorFromLight);
        }
        return color;
    }

    /**
     * The method checks there is any object shadowing the light source from the intersection point.
     *
     * @param intersection the point with its geometry, normal, and light source
     * @return accumulated transparency coefficient (ktr) at the intersection point
     */
    private Double3 transparency(Intersection intersection) {
        Vector pointToLight = intersection.l.scale(-1);
        Ray shadowRay = new Ray(intersection.point, pointToLight, intersection.normal);

        double lightDistance = intersection.light.getDistance(intersection.point);
        List<Intersection> intersections = scene.geometries.calculateIntersections(shadowRay, Double.POSITIVE_INFINITY);

        if (intersections == null || intersections.isEmpty()) {
            return Double3.ONE; // No blocking objects
        }

        Double3 ktr = Double3.ONE;
        for (Intersection blockingIntersection : intersections) {
            double distanceToIntersection = intersection.point.distance(blockingIntersection.point);
            if (alignZero(distanceToIntersection - lightDistance) < 0) {
                ktr = ktr.product(blockingIntersection.material.kT);
                if (ktr.lowerThan(MIN_CALC_COLOR_K)) {
                    return Double3.ZERO; // Effectively opaque
                }
            }
        }

        return ktr;
    }

    /**
     * Checks if the intersection point is unshaded by any geometry.
     *
     * @param intersection the intersection point to check
     * @return true if the intersection point is unshaded, false otherwise
     */
    private boolean unshaded(Intersection intersection) {
        Vector pointToLight = intersection.l.scale(-1);
        Ray shadowRay = new Ray(intersection.point, pointToLight, intersection.normal);

        double lightDistance = intersection.light.getDistance(intersection.point);
        List<Intersection> intersections = scene.geometries.calculateIntersections(shadowRay, Double.POSITIVE_INFINITY);

        if (intersections == null || intersections.isEmpty()) {
            return true;
        }

        for (Intersection blockingIntersection : intersections) {
            double distanceToIntersection = intersection.point.distance(blockingIntersection.point);
            if (alignZero(distanceToIntersection - lightDistance) < 0) {
                if (blockingIntersection.material.kT.lowerThan(MIN_CALC_COLOR_K)) {
                    return false; // Opaque object blocks light
                }
            }
        }

        return true;
    }

    /**
     * Calculates the specular reflection component at the intersection point
     * based on the Phong reflection model.
     *
     * @param intersection the intersection data including vectors and material
     * @return the specular reflection as a Double3 coefficient
     */
    private Double3 calcSpecular(Intersection intersection) {
        Vector r = intersection.l.subtract(intersection.normal.scale(2 * intersection.lNormal)).normalize();
        double vr = -1 * intersection.v.dotProduct(r);

        return intersection.material.kS.scale(Math.pow(Math.max(0, vr), intersection.material.nSH));
    }

    /**
     * Calculates the diffuse reflection component at the intersection point
     * based on the Phong reflection model.
     *
     * @param intersection the intersection data including normal and material
     * @return the diffuse reflection as a Double3 coefficient
     */
    private Double3 calcDiffusive(Intersection intersection) {
        return intersection.material.kD.scale(Math.abs(intersection.lNormal));
    }

}