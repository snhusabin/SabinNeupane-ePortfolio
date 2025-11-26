import java.util.List;

/**
 * The SlideShowController class manages the navigation and logic
 * for cycling through slides in the slideshow application.
 *
 * This class represents the "Controller" component in the MVC architecture.
 * It does NOT render UI (View) or store UI components. Instead, it handles:
 *   - Tracking the current slide index
 *   - Moving to next or previous slides
 *   - Returning the correct slide to the View
 *
 * It ensures clean separation of concerns and makes the slideshow logic modular.
 */
public class SlideShowController {

    // List of all slides in the slideshow
    private List<Slide> slides;

    // Tracks the index of the currently displayed slide
    private int currentIndex = 0;

    /**
     * Constructs a SlideShowController with the provided list of slides.
     *
     * @param slides A non-empty list of Slide objects to display.
     * @throws IllegalArgumentException if the slide list is null or empty.
     */
    public SlideShowController(List<Slide> slides) {
        if (slides == null || slides.isEmpty()) {
            throw new IllegalArgumentException("Slide list cannot be empty");
        }
        this.slides = slides;
    }

    /**
     * Returns the slide currently being displayed.
     *
     * @return The current Slide object.
     */
    public Slide getCurrentSlide() {
        return slides.get(currentIndex);
    }

    /**
     * Moves to the next slide in the list.
     * Uses modular arithmetic to loop back to the first slide when reaching the end.
     *
     * @return The next Slide object.
     */
    public Slide nextSlide() {
        currentIndex = (currentIndex + 1) % slides.size(); // Loop back to start
        return getCurrentSlide();
    }

    /**
     * Moves to the previous slide in the list.
     * Uses modular arithmetic to loop to the last slide when moving before index 0.
     *
     * @return The previous Slide object.
     */
    public Slide previousSlide() {
        currentIndex = (currentIndex - 1 + slides.size()) % slides.size(); // Loop to end
        return getCurrentSlide();
    }
}