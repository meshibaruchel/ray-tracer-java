package geometries;

import primitives.Color;
import primitives.Material;
import primitives.Point;
import primitives.Vector;



/**
 * he Geometry class is an abstract base class for all geometric shapes.
 * This class keep on low rigidity
 */
public abstract class Geometry extends Intersectable {

    // The emission color of the geometry, which is used for rendering
    //The default is black, which means no emission.
    protected Color emission = Color.BLACK;

    /**
     * The material of the geometry, which defines its surface properties.
     * The default material is a new instance of the Material class.
     */
    private Material material=new Material();

    /**
     * Gets the material of the geometry.
     *
     * @return the material of the geometry
     */
    public Material getMaterial() {
        return material;
    }
    /**
     * Sets the material of the geometry.
     * The material defines the surface properties of the geometry, such as color, reflectivity, etc.
     *
     * @param material the new material to be set
     * @return the current Geometry object for method chaining
     */
    public Geometry setMaterial(Material material) {
        this.material = material;
        return this;
    }

    /**
     * Gets the emission color of the geometry.
     * The emission color is used for rendering and can be set to any color.
     *
     * @return the emission color
     */
    public Color getEmission(){
        return emission;
    }

    /**
     * Sets the emission color of the geometry.
     * The emission color is used for rendering and can be set to any color.
     *
     * @param emission the new emission color
     * @return the current Geometry object for method chaining
     */
    public Geometry setEmission(Color emission){
        this.emission=emission;
        return this;
    }


    /**
     * Calculates the normal vector to the geometry at the specified point.
     * This method must be implemented by all subclasses to define the behavior
     * for their specific geometric shape.
     *
     * @param p the point on the geometry where the normal is to be calculated
     * @return the normal vector to the geometry at the given point
     */
    public abstract Vector getNormal(Point p);
}