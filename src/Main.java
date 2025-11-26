import javax.swing.*;
import java.util.ArrayList;
import java.util.List;

/**
 * Main entry point for the Travel SlideShow application.
 * This class initializes all slides, configures the MVC components,
 * and launches the GUI using Swing's event-dispatch thread.
 */
public class Main {

    public static void main(String[] args) {

        // Ensures that all Swing UI operations run on the event-dispatch thread
        SwingUtilities.invokeLater(() -> {

            // Create a list to hold all Slide model objects
            List<Slide> slides = new ArrayList<>();

            /**
             * Add each slide to the list.
             * A Slide contains: 
             * 1. An ImageIcon loaded from the resources folder 
             * 2. A description string using simple HTML formatting.
             */

            slides.add(new Slide(
                    new ImageIcon(Main.class.getResource("/resources/Everest.jpg")),
                    "#Everest<br>Explore rejuvenation at the world's peak."
            ));

            slides.add(new Slide(
                    new ImageIcon(Main.class.getResource("/resources/Chicago.jpg")),
                    "#Chicago<br>Discover the ultimate urban retreat."
            ));

            slides.add(new Slide(
                    new ImageIcon(Main.class.getResource("/resources/Rocky_Mountain.jpg")),
                    "#Rocky Mountains<br>Experience the tranquility of nature."
            ));

            slides.add(new Slide(
                    new ImageIcon(Main.class.getResource("/resources/Miami.jpg")),
                    "#Miami<br>Unwind under sun-soaked beaches."
            ));

            slides.add(new Slide(
                    new ImageIcon(Main.class.getResource("/resources/NewYork.jpg")),
                    "#New York<br>Serenity in the city through wellness travel."
            ));

            // The controller manages navigation between slides (next/previous)
            SlideShowController controller = new SlideShowController(slides);

            // The view is responsible for rendering the UI components on screen
            SlideShowView view = new SlideShowView(controller);

            // Display the slideshow window
            view.setVisible(true);
        });
    }
}