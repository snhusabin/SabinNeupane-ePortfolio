import javax.swing.*;
import java.awt.*;

public class SlideShowView extends JFrame {

    private JLabel imageLabel;
    private JLabel descriptionLabel;
    private JButton nextButton;
    private JButton prevButton;

    private SlideShowController controller;

    public SlideShowView(SlideShowController controller) {
        this.controller = controller;
        initializeUI();                     // Build UI components
        updateSlide(controller.getCurrentSlide()); // Display first slide
    }

    private void initializeUI() {
        setTitle("Detox/Wellness Travel SlideShow");
        setSize(900, 650);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        setLayout(new BorderLayout(10, 10));  // Main layout for the window

        imageLabel = new JLabel("", JLabel.CENTER);
        imageLabel.setPreferredSize(new Dimension(800, 500)); // Image area

        descriptionLabel = new JLabel("", JLabel.CENTER);
        descriptionLabel.setOpaque(true);
        descriptionLabel.setBackground(new Color(220, 230, 255)); // Light background
        descriptionLabel.setFont(new Font("Arial", Font.PLAIN, 18));
        descriptionLabel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10)); // Padding

        JPanel buttonPanel = new JPanel(new FlowLayout()); // Holds navigation buttons
        prevButton = new JButton("Previous");
        nextButton = new JButton("Next");

        // Button actions (navigate slides)
        prevButton.addActionListener(e -> updateSlide(controller.previousSlide()));
        nextButton.addActionListener(e -> updateSlide(controller.nextSlide()));

        buttonPanel.add(prevButton);
        buttonPanel.add(nextButton);

        // Add components to window
        add(imageLabel, BorderLayout.CENTER);
        add(descriptionLabel, BorderLayout.SOUTH);
        add(buttonPanel, BorderLayout.NORTH);
    }

    private void updateSlide(Slide slide) {
        imageLabel.setIcon(slide.getImage());  // Update image
        descriptionLabel.setText("<html><div style='text-align:center;'>" 
                + slide.getDescription() + "</div></html>"); // Update description
    }
}