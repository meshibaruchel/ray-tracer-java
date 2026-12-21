package renderer;

import org.junit.jupiter.api.Test;
import primitives.Color;

public class ImageWriterTests {

    Color YELLOW = new Color(java.awt.Color.YELLOW);
    Color RED = new Color(java.awt.Color.RED);

    @Test
    void testYellowImageWriter() {
        int nx = 800 + 1;
        int ny = 500 + 1;
        int interval = 50;

        //Create an ImageWriter object
        ImageWriter imageWriter = new ImageWriter(nx, ny);

        //Fill the image with yellow color
        for (int i = 0; i < nx; i++) {
            for (int j = 0; j < ny; j++) {
                //Draw the grid of red lines
                if (i % interval == 0 || j % interval == 0) {
                    imageWriter.writePixel(i, j, RED);
                } else {
                    //Fill the rest of the image with yellow color
                    imageWriter.writePixel(i, j, YELLOW);
                }
            }
        }
        //Save the image to  a file
        imageWriter.writeToImage("yellowsubmarine");
    }
}
