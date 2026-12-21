package renderer;

import geometries.*;
import primitives.*;
import lighting.AmbientLight;
import lighting.DirectionalLight;
import lighting.PointLight;
import scene.Scene;

import org.junit.jupiter.api.Test;
import java.util.List;

/**
 * Test for creating a neon room with walls and floor
 */
public class neonRoomBasicTest {

    @Test
    public void neonRoomBasicTest() {

        Scene scene = new Scene("Neon Room Basic");

        // --- LIGHTING SETUP FOR NEON EFFECT ---
        scene.setLights(java.util.List.of(
                // Main purple-pink ambient lighting
               new DirectionalLight(new Color(150, 50, 200), new Vector(-1, -1, -2)),
                // Cyan accent light from right
                new DirectionalLight(new Color(50, 200, 255), new Vector(1, -0.5, -1)),
                // Cyan point light with soft shadow effects
                new PointLight(new Color(100, 255, 255), new Point(200, 100, -300))
                        .setRadius(50) // soft shadow radius
                        .setKl(0.0001).setKq(0.00001)

        ));

        // Strong purple-pink ambient light
        scene.setAmbientLight(new AmbientLight(new Color(80, 40, 120).scale(0.4)));

        // --- MATERIALS ---
        // Define materials for walls
        Material wallMaterial = new Material()
                .setKD(0.8)  // Strong diffuse
                .setKS(0.2)  // Low specular
                .setKR(0.0)  // No reflection to avoid transparency
                .setShininess(30);

        // Define materials for floor
        Material floorMaterial = new Material()
                .setKD(0.6)
                .setKS(0.3)
                .setKR(0.1)  // Slight reflection
                .setShininess(50);

        // Define materials for neon cubes and pyramid
        Material neonMaterial = new Material()
                .setKD(0.4)
                .setKS(0.8)
                .setKR(0.2)
                .setShininess(100);

        // Material for glowing cubes (pink, purple, yellow, etc.)
        Material glowMaterial = new Material()
                .setKD(0.3)
                .setKS(0.9)
                .setKR(0.3)
                .setShininess(200);

        // Material for the gray box
        Material grayBoxMaterial = new Material()
                .setKD(0.6)
                .setKS(0.4)
                .setKR(0.1)
                .setShininess(50);

        // Material for the pyramid - bright yellow, slightly reflective
        Material pyramidMaterial = new Material()
                .setKD(0.7)
                .setKS(0.3)
                .setKR(0.05)
                .setShininess(40);

        // Material for the neon frame - very emissive, highly specular, some transparency
        Material neonFrameMaterial = new Material()
                .setKD(0.1)
                .setKS(0.9) // High specular for glow
                .setKR(0.3) // Some reflection for a plastic/glassy feel
                .setKT(0.0) // No transparency for the frame itself, as it's the solid part
                .setShininess(120);



        // --- ROOM DIMENSIONS ---
        // Room dimensions
        double roomWidth = 600;
        double roomHeight = 400;
        double roomDepth = 600;

        // Center of the room
        double centerXx = 0;
        double centerYy = 0;
        double centerZz = -400;

        // Calculate the min and max coordinates for the room
        double minX = centerXx - roomWidth / 2;  // -300
        double maxX = centerXx + roomWidth / 2;  // 300
        double minY = centerYy - roomHeight / 2; // -200 (floor)
        double maxY = centerYy + roomHeight / 2; // 200 (ceiling)
        double minZ = centerZz - roomDepth / 2;  // -700 (back wall)
        double maxZ = centerZz + roomDepth / 2;  // -100 (front)

        // Base gray box (made from triangles to form a cube)
        double boxSize = 30;
        double centerX = centerXx;
        double centerY = minY + boxSize;
        double centerZ = centerZz;

        // Define cube vertices - using direct coordinates
        Point frontBottomLeft = new Point(centerX - boxSize, centerY - boxSize, centerZ + boxSize);
        Point frontBottomRight = new Point(centerX + boxSize, centerY - boxSize, centerZ + boxSize);
        Point frontTopLeft = new Point(centerX - boxSize, centerY + boxSize, centerZ + boxSize);
        Point frontTopRight = new Point(centerX + boxSize, centerY + boxSize, centerZ + boxSize);
        Point backBottomLeft = new Point(centerX - boxSize, centerY - boxSize, centerZ - boxSize);
        Point backBottomRight = new Point(centerX + boxSize, centerY - boxSize, centerZ - boxSize);
        Point backTopLeft = new Point(centerX - boxSize, centerY + boxSize, centerZ - boxSize);
        Point backTopRight = new Point(centerX + boxSize, centerY + boxSize, centerZ - boxSize);

        Color grayColor = new Color(180, 120, 120);

        // Front face
        Triangle frontFace1 = new Triangle(frontBottomLeft, frontBottomRight, frontTopRight);
        Triangle frontFace2 = new Triangle(frontBottomLeft, frontTopRight, frontTopLeft);
        frontFace1.setEmission(grayColor).setMaterial(grayBoxMaterial);
        frontFace2.setEmission(grayColor).setMaterial(grayBoxMaterial);

        // Back face
        Triangle backFace1 = new Triangle(backBottomRight, backBottomLeft, backTopLeft);
        Triangle backFace2 = new Triangle(backBottomRight, backTopLeft, backTopRight);
        backFace1.setEmission(grayColor).setMaterial(grayBoxMaterial);
        backFace2.setEmission(grayColor).setMaterial(grayBoxMaterial);

        // Left face
        Triangle leftFace1 = new Triangle(backBottomLeft, frontBottomLeft, frontTopLeft);
        Triangle leftFace2 = new Triangle(backBottomLeft, frontTopLeft, backTopLeft);
        leftFace1.setEmission(grayColor).setMaterial(grayBoxMaterial);
        leftFace2.setEmission(grayColor).setMaterial(grayBoxMaterial);

        // Right face
        Triangle rightFace1 = new Triangle(frontBottomRight, backBottomRight, backTopRight);
        Triangle rightFace2 = new Triangle(frontBottomRight, backTopRight, frontTopRight);
        rightFace1.setEmission(grayColor).setMaterial(grayBoxMaterial);
        rightFace2.setEmission(grayColor).setMaterial(grayBoxMaterial);

        // Top face
        Triangle topFace1 = new Triangle(frontTopLeft, frontTopRight, backTopRight);
        Triangle topFace2 = new Triangle(frontTopLeft, backTopRight, backTopLeft);
        topFace1.setEmission(grayColor).setMaterial(grayBoxMaterial);
        topFace2.setEmission(grayColor).setMaterial(grayBoxMaterial);

        // Bottom face
        Triangle bottomFace1 = new Triangle(frontBottomRight, frontBottomLeft, backBottomLeft);
        Triangle bottomFace2 = new Triangle(frontBottomRight, backBottomLeft, backBottomRight);
        bottomFace1.setEmission(grayColor).setMaterial(grayBoxMaterial);
        bottomFace2.setEmission(grayColor).setMaterial(grayBoxMaterial);

        // Small neon cubes on top of the gray box
        double smallCubeSize = 15;
        double topY = centerY + boxSize + smallCubeSize;

        // Create small cubes using spheres for simplicity (you can replace with cube triangles if needed)

        // Neon Pink Cube (floating on top)
        Sphere pinkCube = new Sphere(new Point(centerX, topY, centerZ), smallCubeSize);
        pinkCube.setEmission(new Color(255, 20, 147)).setMaterial(glowMaterial);

        // Neon Cyan Cube (left)
        Sphere cyanCube = new Sphere(new Point(centerX - 40, topY, centerZ - 20), smallCubeSize);
        cyanCube.setEmission(new Color(0, 255, 255)).setMaterial(neonMaterial);

        // Neon Green Cube (right)
        Sphere greenCube = new Sphere(new Point(centerX + 40, topY, centerZ + 20), smallCubeSize);
        greenCube.setEmission(new Color(50, 255, 50)).setMaterial(neonMaterial);

        // Neon Orange Cube (front left)
        Sphere orangeCube = new Sphere(new Point(centerX - 30, topY + 20, centerZ + 40), smallCubeSize);
        orangeCube.setEmission(new Color(255, 165, 0)).setMaterial(neonMaterial);

        // Neon Purple Cube (back right)
        Sphere purpleCube = new Sphere(new Point(centerX + 30, topY + 10, centerZ - 40), smallCubeSize);
        purpleCube.setEmission(new Color(138, 43, 226)).setMaterial(glowMaterial);

        // Neon Yellow Cube (floating higher)
        Sphere yellowCube = new Sphere(new Point(centerX + 10, topY + 35, centerZ + 10), smallCubeSize * 0.8);
        yellowCube.setEmission(new Color(255, 255, 0)).setMaterial(glowMaterial);

        // Electric Blue Cube
        Sphere blueCube = new Sphere(new Point(centerX - 20, topY + 15, centerZ - 10), smallCubeSize);
        blueCube.setEmission(new Color(0, 191, 255)).setMaterial(neonMaterial);

        // Hot Pink Cube (small, floating)
        Sphere hotPinkCube = new Sphere(new Point(centerX + 25, topY + 25, centerZ + 25), smallCubeSize * 0.7);
        hotPinkCube.setEmission(new Color(255, 105, 180)).setMaterial(glowMaterial);


        // --- LEFT WALL (Purple) ---
        Triangle leftWall1 = new Triangle(
                new Point(minX, minY, minZ),   // Bottom back left
                new Point(minX, maxY, minZ),   // Top back left
                new Point(minX, maxY, maxZ)    // Top front left
        );
        Triangle leftWall2 = new Triangle(
                new Point(minX, minY, minZ),   // Bottom back left
                new Point(minX, maxY, maxZ),   // Top front left
                new Point(minX, minY, maxZ)    // Bottom front left
        );

        // Strong purple color for left wall
        Color leftWallColor = new Color(120, 60, 180);
        leftWall1.setEmission(leftWallColor).setMaterial(wallMaterial);
        leftWall2.setEmission(leftWallColor).setMaterial(wallMaterial);

        // --- RIGHT WALL (Cyan-Blue) ---
        Triangle rightWall1 = new Triangle(
                new Point(maxX, minY, maxZ),   // Bottom front right
                new Point(maxX, maxY, maxZ),   // Top front right
                new Point(maxX, maxY, minZ)    // Top back right
        );
        Triangle rightWall2 = new Triangle(
                new Point(maxX, minY, maxZ),   // Bottom front right
                new Point(maxX, maxY, minZ),   // Top back right
                new Point(maxX, minY, minZ)    // Bottom back right
        );

        // Cyan-blue color for right wall
        Color rightWallColor = new Color(60, 150, 200);
        rightWall1.setEmission(rightWallColor).setMaterial(wallMaterial);
        rightWall2.setEmission(rightWallColor).setMaterial(wallMaterial);

        // --- BACK WALL (Deep Purple) ---
        Triangle backWall1 = new Triangle(
                new Point(minX, minY, minZ),   // Bottom left back
                new Point(maxX, minY, minZ),   // Bottom right back
                new Point(maxX, maxY, minZ)    // Top right back
        );
        Triangle backWall2 = new Triangle(
                new Point(minX, minY, minZ),   // Bottom left back
                new Point(maxX, maxY, minZ),   // Top right back
                new Point(minX, maxY, minZ)    // Top left back
        );

        // Deep purple for back wall
        Color backWallColor = new Color(80, 40, 140);
        backWall1.setEmission(backWallColor).setMaterial(wallMaterial);
        backWall2.setEmission(backWallColor).setMaterial(wallMaterial);

        // --- FLOOR (Dark with slight purple tint) ---
        Triangle floor1 = new Triangle(
                new Point(minX, minY, minZ),
                new Point(maxX, minY, minZ),
                new Point(maxX, minY, maxZ)
        );
        Triangle floor2 = new Triangle(
                new Point(minX, minY, minZ),
                new Point(maxX, minY, maxZ),
                new Point(minX, minY, maxZ)
        );

        // Dark floor with purple tint
        Color floorColor = new Color(40, 30, 60);
        floor1.setEmission(floorColor).setMaterial(floorMaterial);
        floor2.setEmission(floorColor).setMaterial(floorMaterial);

        // --- CEILING (Dark gray) ---
        Triangle ceiling1 = new Triangle(
                new Point(minX, maxY, minZ),  // Top left back
                new Point(maxX, maxY, maxZ),  // Top right front
                new Point(maxX, maxY, minZ)   // Top right back
        );
        Triangle ceiling2 = new Triangle(
                new Point(minX, maxY, minZ),  // Top left back
                new Point(minX, maxY, maxZ),  // Top left front
                new Point(maxX, maxY, maxZ)   // Top right front
        );

        // Dark ceiling
        Color ceilingColor = new Color(30, 20, 40);
        ceiling1.setEmission(ceilingColor).setMaterial(wallMaterial);
        ceiling2.setEmission(ceilingColor).setMaterial(wallMaterial);

        // --- ADDED GEOMETRIES ---

        // Yellow Pyramid
        // Positioned to the left of the gray box, slightly elevated
        Point pyramidBaseFrontLeft = new Point(centerX - 120, minY, centerZ + 30);
        Point pyramidBaseFrontRight = new Point(centerX - 80, minY, centerZ + 30);
        Point pyramidBaseBackRight = new Point(centerX - 80, minY, centerZ - 10);
        Point pyramidBaseBackLeft = new Point(centerX - 120, minY, centerZ - 10);
        Point pyramidApex = new Point(centerX - 100, minY + 70, centerZ + 10); // Apex higher than base

        // Pyramid faces
        Triangle pyramidFront = new Triangle(pyramidBaseFrontLeft, pyramidBaseFrontRight, pyramidApex);
        Triangle pyramidRight = new Triangle(pyramidBaseFrontRight, pyramidBaseBackRight, pyramidApex);
        Triangle pyramidBack = new Triangle(pyramidBaseBackRight, pyramidBaseBackLeft, pyramidApex);
        Triangle pyramidLeft = new Triangle(pyramidBaseBackLeft, pyramidBaseFrontLeft, pyramidApex);
        // Pyramid base (optional, but good for a closed shape)
        Triangle pyramidBase1 = new Triangle(pyramidBaseFrontLeft, pyramidBaseBackRight, pyramidBaseFrontRight);
        Triangle pyramidBase2 = new Triangle(pyramidBaseFrontLeft, pyramidBaseBackLeft, pyramidBaseBackRight);


        Color pyramidColor = new Color(255, 255, 50); // Bright yellow
        pyramidFront.setEmission(pyramidColor).setMaterial(pyramidMaterial);
        pyramidRight.setEmission(pyramidColor).setMaterial(pyramidMaterial);
        pyramidBack.setEmission(pyramidColor).setMaterial(pyramidMaterial);
        pyramidLeft.setEmission(pyramidColor).setMaterial(pyramidMaterial);
        pyramidBase1.setEmission(pyramidColor.scale(0.8)).setMaterial(pyramidMaterial); // Slightly darker base
        pyramidBase2.setEmission(pyramidColor.scale(0.8)).setMaterial(pyramidMaterial);


        // --- NEON HEXAGONAL FRAME ---
        // Changed position to be above the pyramid
        // Since 'coordinates' field is private/protected and no getters for Point,
        // we'll calculate the new center by adding a vector to pyramidApex.
        Point hexCenter = pyramidApex.add(new Vector(0, 30, 0)); // Move 30 units up from pyramidApex

        double outerRadius = 50; // Adjusted size for better fit above pyramid
        double innerRadius = 45; // Thickness of the frame
        Color neonHexColor = new Color(0, 255, 255); // Changed to bright Cyan for contrast

        List<Point> outerHexVertices = new java.util.ArrayList<>();
        List<Point> innerHexVertices = new java.util.ArrayList<>();

        // Generate vertices for a hexagon in the XY plane, then translate to Z
        // We'll create the vertices relative to a "local" 0,0,0 and then add the hexCenter
        for (int i = 0; i < 6; i++) {
            double angle = Math.PI / 3 * i;
            // Create a temporary point representing the vertex relative to origin
            Point tempOuterVertex = new Point(
                    outerRadius * Math.cos(angle),
                    outerRadius * Math.sin(angle),
                    0 // The hexagon is in the XY plane relative to its center
            );
            Point tempInnerVertex = new Point(
                    innerRadius * Math.cos(angle),
                    innerRadius * Math.sin(angle),
                    0 // The hexagon is in the XY plane relative to its center
            );

            // Add the hexCenter to these temporary points to get their final positions
            outerHexVertices.add(hexCenter.add(tempOuterVertex.subtract(Point.ZERO))); // Subtract ZERO to convert Point to Vector
            innerHexVertices.add(hexCenter.add(tempInnerVertex.subtract(Point.ZERO))); // Subtract ZERO to convert Point to Vector
        }

        // Create the 6 trapezoidal segments of the frame
        for (int i = 0; i < 6; i++) {
            Point p1_outer = outerHexVertices.get(i);
            Point p2_outer = outerHexVertices.get((i + 1) % 6);
            Point p1_inner = innerHexVertices.get(i);
            Point p2_inner = innerHexVertices.get((i + 1) % 6);

            Triangle framePart1 = new Triangle(p1_outer, p2_outer, p1_inner);
            framePart1.setEmission(neonHexColor).setMaterial(neonFrameMaterial);
            scene.geometries.add(framePart1);

            Triangle framePart2 = new Triangle(p2_outer, p2_inner, p1_inner);
            framePart2.setEmission(neonHexColor).setMaterial(neonFrameMaterial);
            scene.geometries.add(framePart2);
        }

        // The large plane for shadow - its material is set to be dark and non-reflective
        Plane shadowPlane = new Plane(
                new Point(0, 0, -1000),
                new Vector(0, 0, 1)
        );
        shadowPlane.setEmission(new Color(10, 10, 10))
                .setMaterial(new Material()
                        .setKD(0.8)
                        .setKR(0));
        scene.geometries.add(shadowPlane);


//        // --- הגדרת נקודות עבור המשולשים הנוספים ---
//        Point leftBase1 = new Point(-450, -700, -600);
//        Point leftBase2 = new Point(-100, -700, -700);
//        Point rightBase1 = new Point(-100, -700, -700);
//        Point rightBase2 = new Point(250, -700, -450);
//        Point topLeft = new Point(-275, -300, -600);
//        Point topRight = new Point(75, -300, -600);

        Sphere newNeonSphere = new Sphere(new Point(centerX + 80, centerY, centerZ - 20), smallCubeSize * 1.2);
        newNeonSphere.setEmission(new Color(255, 0, 255)).setMaterial(glowMaterial);

        // Add geometries to scene (if not added in loops)
        scene.geometries.add(
                leftWall1, leftWall2,
                rightWall1, rightWall2,
                backWall1, backWall2,
                floor1, floor2,
                ceiling1, ceiling2 ,
                frontFace1, frontFace2,backFace1, backFace2,
                leftFace1, leftFace2, rightFace1, rightFace2,
                topFace1, topFace2, bottomFace1, bottomFace2,
                pinkCube, cyanCube, greenCube, orangeCube,
                purpleCube, yellowCube, blueCube, hotPinkCube,
                pyramidFront, pyramidRight, pyramidBack, pyramidLeft, pyramidBase1, pyramidBase2,
                newNeonSphere
        );
        scene.geometries.buildBVH();
        // --- CAMERA SETUP ---
        Vector vTo = new Vector(0.0, 0, -1).normalize();
        Vector vUp = new Vector(0, 1, 0);

        Camera camera = Camera.getBuilder()
                .setLocation(new Point(0, 0, 100))
                .setDirection(vTo, vUp)
                .setVpDistance(200)
                .setVpSize(200, 200)
                .setResolution(800, 800)
                .setMultithreading(5)
                .setDebugPrint(1)
                .setRayTracer(scene, RayTracerType.SIMPLE)
                .build();


        SimpleRayTracer rayTracer = new SimpleRayTracer(scene)
                .setSoftShadows(true)
                .setGridResolution(9);
        camera.setRayTracer(rayTracer);
        // Render
        camera.renderImage();
        camera.writeToImage("neonRoomBasicFinalWithSoftShadowEnhancement.png");

    }
}