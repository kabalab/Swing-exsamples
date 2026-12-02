// AI generated (cursor) and reviewed by Ms Morris's TA
// PetAppImages is a second version of the virtual pet GUI.
// It uses the same Dog class as PetApp, but also shows one of 5 pictures
// that change when the stats change.
//
// How the pieces fit together:
//   1. main() creates a PetAppImages.
//   2. The constructor builds a JFrame, loads 5 ImageIcons, makes labels
//      and buttons, then shows the window.
//   3. Each button calls a Dog method, then updateDisplay().
//   4. updateDisplay() refreshes the number labels AND picks which
//      dog picture to show based on health / energy / happiness.
//
// Image rules (checked in this order):
//   dead  -> health is 0
//   sick  -> health is below 35
//   tired -> energy is below 35
//   happy -> happiness is 70 or higher (and not sick/tired/dead)
//   okay  -> everything else
//
// Swing parts used here (plus ImageIcon / JLabel for pictures):
//   ImageIcon - loads a .png file so Swing can draw it
//   JLabel    - can show text OR an image (setIcon)
//
// Keep PetApp.java for the text-only version. Run THIS file to see images.

import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.SwingConstants;

import java.awt.BorderLayout;
import java.awt.Font;
import java.awt.GridLayout;
import java.awt.Image;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.File;

public class PetAppImages {

    // Same model as PetApp: Dog stores the numbers
    private Dog pet;

    private JFrame frame;

    // Number labels
    private JLabel healthLabel;
    private JLabel energyLabel;
    private JLabel happinessLabel;
    private JLabel statusLabel;

    // Picture in the middle of the window
    private JLabel petImageLabel;

    // The 5 mood pictures (loaded once in the constructor)
    private ImageIcon happyIcon;
    private ImageIcon okayIcon;
    private ImageIcon tiredIcon;
    private ImageIcon sickIcon;
    private ImageIcon deadIcon;

    private JButton eatButton;
    private JButton playButton;
    private JButton sleepButton;

    public PetAppImages() {
        pet = new Dog("Buddy");

        // Load images from the images folder next to these .java files
        happyIcon = loadScaledIcon("images/dog_happy.png");
        okayIcon = loadScaledIcon("images/dog_okay.png");
        tiredIcon = loadScaledIcon("images/dog_tired.png");
        sickIcon = loadScaledIcon("images/dog_sick.png");
        deadIcon = loadScaledIcon("images/dog_dead.png");

        frame = new JFrame("My Virtual Pet (with images)");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(420, 520);
        frame.setLayout(new BorderLayout(10, 10));

        // ---- Title (NORTH) ----
        JLabel titleLabel = new JLabel(pet.getName() + "'s Stats", SwingConstants.CENTER);
        titleLabel.setFont(new Font("SansSerif", Font.BOLD, 20));
        frame.add(titleLabel, BorderLayout.NORTH);

        // ---- Center: picture on top, stats under it ----
        JPanel centerPanel = new JPanel(new BorderLayout(5, 5));

        petImageLabel = new JLabel();
        petImageLabel.setHorizontalAlignment(SwingConstants.CENTER);
        centerPanel.add(petImageLabel, BorderLayout.CENTER);

        JPanel statsPanel = new JPanel(new GridLayout(4, 1, 5, 5));
        healthLabel = new JLabel();
        energyLabel = new JLabel();
        happinessLabel = new JLabel();
        statusLabel = new JLabel();
        statusLabel.setHorizontalAlignment(SwingConstants.CENTER);

        statsPanel.add(healthLabel);
        statsPanel.add(energyLabel);
        statsPanel.add(happinessLabel);
        statsPanel.add(statusLabel);
        centerPanel.add(statsPanel, BorderLayout.SOUTH);

        frame.add(centerPanel, BorderLayout.CENTER);

        // ---- Buttons (SOUTH) ----
        JPanel buttonPanel = new JPanel();

        eatButton = new JButton("Eat");
        playButton = new JButton("Play");
        sleepButton = new JButton("Sleep");

        eatButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                pet.eat();
                updateDisplay();
            }
        });

        playButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if (!pet.canPlay()) {
                    JOptionPane.showMessageDialog(
                            frame,
                            pet.getName() + " is too tired to play!\n"
                                    + "Try Sleep or Eat to restore energy.",
                            "No Energy",
                            JOptionPane.WARNING_MESSAGE);
                } else {
                    pet.play();
                }
                updateDisplay();
            }
        });

        sleepButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                pet.sleep();
                updateDisplay();
            }
        });

        buttonPanel.add(eatButton);
        buttonPanel.add(playButton);
        buttonPanel.add(sleepButton);
        frame.add(buttonPanel, BorderLayout.SOUTH);

        updateDisplay();
        frame.setVisible(true);
    }

    // Picks which of the 5 images to show from the current stats.
    // Order matters: dead first, then sick, tired, happy, otherwise okay.
    private ImageIcon chooseMoodIcon() {
        if (!pet.isAlive()) {
            return deadIcon;
        }
        if (pet.getHealth() < 35) {
            return sickIcon;
        }
        if (pet.getEnergy() < 35) {
            return tiredIcon;
        }
        if (pet.getHappiness() >= 70) {
            return happyIcon;
        }
        return okayIcon;
    }

    // Short text that matches the picture students see.
    private String chooseMoodMessage() {
        if (!pet.isAlive()) {
            return "Your pet has died.";
        }
        if (pet.getHealth() < 35) {
            return pet.getName() + " looks sick. Try Eat!";
        }
        if (pet.getEnergy() < 35) {
            return pet.getName() + " looks tired. Try Sleep!";
        }
        if (pet.getHappiness() >= 70) {
            return pet.getName() + " is happy!";
        }
        return pet.getName() + " is doing okay. Keep caring for them!";
    }

    // Updates number labels, mood picture, and enables/disables buttons.
    private void updateDisplay() {
        healthLabel.setText("  Health: " + pet.getHealth());
        energyLabel.setText("  Energy: " + pet.getEnergy());
        happinessLabel.setText("  Happiness: " + pet.getHappiness());
        statusLabel.setText(chooseMoodMessage());

        ImageIcon mood = chooseMoodIcon();
        if (mood != null) {
            petImageLabel.setIcon(mood);
            petImageLabel.setText("");
        } else {
            // If images are missing, show text so the program still runs
            petImageLabel.setIcon(null);
            petImageLabel.setText("[image missing — check the images folder]");
        }

        boolean alive = pet.isAlive();
        eatButton.setEnabled(alive);
        playButton.setEnabled(alive);
        sleepButton.setEnabled(alive);
    }

    // Loads a png and scales it so it fits nicely in the window.
    // Returns null if the file is not found (updateDisplay handles that).
    private ImageIcon loadScaledIcon(String relativePath) {
        File file = new File(relativePath);
        if (!file.exists()) {
            // Also try from the folder that contains this .class / project
            file = new File(System.getProperty("user.dir"), relativePath);
        }
        if (!file.exists()) {
            System.out.println("Could not find image: " + relativePath);
            return null;
        }
        ImageIcon raw = new ImageIcon(file.getAbsolutePath());
        Image scaled = raw.getImage().getScaledInstance(180, 180, Image.SCALE_SMOOTH);
        return new ImageIcon(scaled);
    }

    public static void main(String[] args) {
        new PetAppImages();
    }
}
