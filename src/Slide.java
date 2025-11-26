import javax.swing.*;

/**
 * The Slide class represents a single slide in the slideshow application.
 * Each slide contains:
 *   - An ImageIcon representing the visual image
 *   - A text description (HTML-supported) displayed under the image
 *
 * This class acts as a simple data model (part of the MVC architecture),
 * holding the content to be displayed by the view and navigated by the controller.
 */
public class Slide {

    // The image associated with this slide
    private ImageIcon image;

    // The description text for this slide (HTML supported for formatting)
    private String description;

    /**
     * Constructs a Slide object with an image and description.
     *
     * @param image       The ImageIcon representing the slide's image.
     * @param description The descriptive text accompanying the image.
     */
    public Slide(ImageIcon image, String description) {
        this.image = image;
        this.description = description;
    }

    /**
     * Retrieves the slide's image.
     *
     * @return ImageIcon representing the visual content of the slide.
     */
    public ImageIcon getImage() {
        return image;
    }

    /**
     * Retrieves the slide's description text.
     *
     * @return A formatted description string (HTML allowed).
     */
    public String getDescription() {
        return description;
    }
}
