package primitives;

/**
 * The Material class represents the material properties of a surface in a 3D scene.
 * It includes properties for ambient, diffuse, and specular reflection coefficients,
 * as well as the shininess factor.
 */
public class Material {
    // The ambient reflection coefficient, default is 1.0 (white).
    public Double3 kA=Double3.ONE;
    // The specular reflection coefficient, default is 0.0 (no specular reflection).
    public Double3 kS=Double3.ZERO;
    // The diffuse reflection coefficient, default is 0.0 (no diffuse reflection).
    public Double3 kD=Double3.ZERO;
    // The shininess factor, which controls the size of the specular highlight, default is 0 (no shininess).
    public int nSH=0;
    // The transparency coefficient, default is 0.0 (no transparency).
    public  Double3 kT = Double3.ZERO;
    // The reflection coefficient, default is 0.0 (no reflection).
    public  Double3 kR = Double3.ZERO;

    /**
     * sets the ambient reflection coefficient.
     * @param kA the ambient reflection coefficient as a {@link Double3} object.
     * @return the current Material instance for method chaining.
     */
    public Material setKA(Double3 kA) {
        this.kA = kA;
        return this;
    }

    /**
     * sets the ambient reflection coefficient.
     * @param kA the ambient reflection coefficient as a double value.
     * @return the current Material instance for method chaining.
     */
    public Material setKA(double kA) {
        this.kA = new Double3(kA);
        return this;
    }

    /**
     * sets the specular reflection coefficient.
     * @param kS the specular reflection coefficient as a {@link Double3} object.
     * @return the current Material instance for method chaining.
     */
    public Material setKS(Double3 kS) {
        this.kS = kS;
        return this;
    }

    /**
     * sets the specular reflection coefficient.
     * @param kS the specular reflection coefficient as a double value.
     * @return the current Material instance for method chaining.
     */
    public Material setKS(double kS) {
        this.kS = new Double3(kS);
        return this;
    }


    /**
     * sets the diffuse reflection coefficient.
     * @param kD the diffuse reflection coefficient as a {@link Double3} object.
     * @return the current Material instance for method chaining.
     */
    public Material setKD(Double3 kD) {
        this.kD = kD;
        return this;
    }

    /**
     * sets the diffuse reflection coefficient.
     * @param kD the diffuse reflection coefficient as a double value.
     * @return the current Material instance for method chaining.
     */
    public Material setKD(double kD) {
        this.kD = new Double3(kD);
        return this;
    }

    /**
     * sets the shininess factor.
     * @param nSH the shininess factor as an integer.
     * @return the current Material instance for method chaining.
     */
    public Material setShininess(int nSH) {
        this.nSH = nSH;
        return this;
    }

    /**
     * sets the transparency coefficient.
     * @param kT the transparency coefficient as a {@link Double3} object.
     * @return the current Material instance for method chaining.
     */
    public Material setKT(Double3 kT) {
        this.kT = kT;
        return this;
    }
    /**
     * sets the transparency coefficient.
     * @param kT the transparency coefficient as a double value.
     * @return the current Material instance for method chaining.
     */
    public Material setKT(double kT) {
        this.kT = new Double3(kT);
        return this;
    }
    /**
     * sets the reflection coefficient.
     * @param kR the reflection coefficient as a {@link Double3} object.
     * @return the current Material instance for method chaining.
     */
    public Material setKR(Double3 kR) {
        this.kR = kR;
        return this;
    }

    /**
     * sets the reflection coefficient.
     * @param kR the reflection coefficient as a double value.
     * @return the current Material instance for method chaining.
     */
    public Material setKR(double kR) {
        this.kR = new Double3(kR);
        return this;
    }
}
