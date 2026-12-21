# 3D Ray Tracing Rendering Engine

A 3D rendering engine written from scratch in Java. Pair project (Meshi & Moria) from the Introduction to Software Engineering course.

## Final render
- `doc/` – documentation<img width="801" height="731" alt="render-final" src="https://github.com/user-attachments/assets/8769e463-a16b-478c-894e-b9453e0f95cf" />
## Features
- Ray tracing with Phong lighting, reflection and refraction
- **Soft shadows:** point lights modeled as circular area lights, sampled with multiple shadow rays per point (`PointLight`, `Blackboard`, `SimpleRayTracer`). Quality is controlled by a grid-resolution parameter.
- **Multi-threading:** pixels are rendered in parallel by several threads, with a synchronized `PixelManager` handing out the next free pixel, which reduces render time.
- **Bounding Volume Hierarchy (BVH):** AABB bounding boxes organized in a tree (`BVHNode`), built with the Surface Area Heuristic (SAH), to skip unnecessary ray-object intersection tests.
- Finite cylinder normal calculation
- Unit tests for geometry and rendering (`unittestes/`)

## Tech
Java, IntelliJ IDEA, JUnit

## Run
Open the project in IntelliJ IDEA and run the image tests from the `unittestes` folder.

## Structure
- `src/` – source code
- `unittestes/` – unit tests
- `images/` – rendered output
