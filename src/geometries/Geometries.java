package geometries;

import geometries.AABB;
import primitives.Point;
import primitives.Ray;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedList;
import java.util.List;

/**
 * The Geometries class represents a collection of geometric objects such as sphere,plan,triangles,etc.
 * It servers as a composite design pattern implementation for managing multiple geometries.
 * It provides functionality to manage and find intersections of a ray with the geometries in the collection.
 */
public class Geometries extends Intersectable {

    // A list of geometric objects in the collection.
    List<Intersectable> geometries = new LinkedList<>();
    /**
     * The infinite geometries witch has not had bounding box.
     */
    private final List<Intersectable> infinite = new ArrayList<>();
    /**
     * The bounding box of the geometries.
     */
    private Intersectable accelerationStructure = null;


    /**
     * Default constructor to create an empty collection of geometries.
     */
    public Geometries() {
    }

    /**
     * Constructor to initialize the collection with one or more geometries.
     *
     * @param geometries the geometries to add to the collection
     */
    public Geometries(Intersectable... geometries) {
        add(geometries);
    }

    /**
     * Adds one or more geometries to the collection.
     *
     * @param geometries the geometries to add
     */
    public void add(Intersectable... geometries) {
        Collections.addAll(this.geometries, geometries);
    }

    /**
     * Finds the intersection points of a ray with the geometries in the collection.
     *
     * @param ray the ray to check for intersections
     * @return a list of intersection points, or null if there are no intersections
     */
    @Override
    public List<Intersection> calculateIntersectionsHelper(Ray ray, double distance) {
        List<Intersection> list = null;
        if (accelerationStructure != null) {
            for (Intersectable item : infinite) {
                List<Intersection> tmp = item.calculateIntersections(ray,distance);
                if (tmp != null) {
                    if (list == null)
                        list = new ArrayList<>(tmp);
                    else
                        list.addAll(tmp);
                }
            }
            List<Intersection> listBVH = accelerationStructure.calculateIntersections(ray, distance);

            if (listBVH == null)
                return list;

            if (list == null)
                return listBVH;

            list.addAll(listBVH);
            return list;
        }

        // if (accelerationStructure != null) return accelerationStructure.calculateIntersections(ray, maxDistance);

        //List<Intersection> list = null;
        for (Intersectable item : geometries) {
            List<Intersection> found = item.calculateIntersections(ray, distance);
            if (found != null) {
                if (list == null)
                    list = new LinkedList<>(found);
                else
                    list.addAll(found);
            }
        }
        return list;
    }

    @Override
    public void setBoundingBox() {
        if (geometries.isEmpty()) {
            this.box = null;
            return;
        }

        double minX = Double.POSITIVE_INFINITY, minY = Double.POSITIVE_INFINITY, minZ = Double.POSITIVE_INFINITY;
        double maxX = Double.NEGATIVE_INFINITY, maxY = Double.NEGATIVE_INFINITY, maxZ = Double.NEGATIVE_INFINITY;

        for (Intersectable geo : geometries) {
            geo.setBoundingBox();
            AABB b = geo.getBoundingBox();
            if (b == null) continue;

            Point min = b.getMin(), max = b.getMax();
            if (min.getX() < minX) minX = min.getX();
            if (min.getY() < minY) minY = min.getY();
            if (min.getZ() < minZ) minZ = min.getZ();

            if (max.getX() > maxX) maxX = max.getX();
            if (max.getY() > maxY) maxY = max.getY();
            if (max.getZ() > maxZ) maxZ = max.getZ();
        }

        this.box = new AABB(new Point(minX, minY, minZ), new Point(maxX, maxY, maxZ));
    }

    /**
     * Builds a BVH acceleration structure over the current geometries.
     */
    public void buildBVH() {
        setBoundingBox();
        for (Intersectable g : geometries) {
            if (g.getBoundingBox() == null)
                infinite.add(g);
        }
        this.accelerationStructure = BVHNode.buildFrom(geometries);
        this.box = AABB.createInfiniteBoundingBox();
        geometries.clear(); // optional, to free memory or mark as transferred
    }

}