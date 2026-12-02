// AI generated (cursor) and reviewed by Ms Morris's TA
// PetApp builds the Swing window and wires the buttons to the Dog.
//
// How the pieces fit together:
//   1. main() creates a PetApp.
//   2. The constructor builds a JFrame (window), labels (stats text),
//      and buttons (Eat / Play / Sleep).
//   3. Each button has an ActionListener: on click it calls a Dog method,
//      then updateDisplay() copies the new numbers onto the labels.
//   4. Play is special: if energy is 0, a JOptionPane popup appears and
//      the pet does not play. The player must Sleep (or Eat) first.
//   5. If health hits 0, updateDisplay() disables the buttons and
//      shows "Your pet has died."
//
// Swing parts used here:
//   JFrame         - the window with a title bar and close button
//   JPanel         - a box that holds and arranges other components
//   JLabel         - a line of text on the screen
//   JButton        - a clickable button
//   ActionListener - the code that runs when a button is clicked
//   JOptionPane    - a popup dialog message (warning, info, etc.)
//   BorderLayout   - places things NORTH / CENTER / SOUTH in the window
//   GridLayout     - stacks the stat labels in even rows
//
// Stats only change when a button is clicked (no timers or threads).

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.SwingConstants;

import java.awt.BorderLayout;
import java.awt.Font;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class PetApp {

    // The pet object that stores health, energy, and happiness
    private Dog pet;

    // Kept as a field so popups (JOptionPane) can sit on top of this window
    private JFrame frame;

    // These labels are fields so updateDisplay() can change their text later
    private JLabel healthLabel;
    private JLabel energyLabel;
    private JLabel happinessLabel;
    private JLabel statusLabel;

    // Kept as fields so we can disable them when the pet dies
    private JButton eatButton;
    private JButton playButton;
    private JButton sleepButton;

    // Builds every piece of the GUI, connects the button clicks,
    // then shows the window with setVisible(true) at the end.
    public PetApp() {
        // Dog holds the numbers; this GUI only displays and changes them
        pet = new Dog("Buddy");

        // ---- Window (JFrame) ----
        // JFrame is the outer window. EXIT_ON_CLOSE ends the program
        // when the student closes the window with the X button.
        frame = new JFrame("My Virtual Pet");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(400, 300);

        // BorderLayout splits the window into regions: NORTH, CENTER, SOUTH.
        // The 10, 10 arguments add a little padding between regions.
        frame.setLayout(new BorderLayout(10, 10));

        // ---- Title at the top (NORTH) ----
        // JLabel shows text. SwingConstants.CENTER centers it horizontally.
        JLabel titleLabel = new JLabel(pet.getName() + "'s Stats", SwingConstants.CENTER);
        titleLabel.setFont(new Font("SansSerif", Font.BOLD, 20));
        frame.add(titleLabel, BorderLayout.NORTH);

        // ---- Stats in the middle (CENTER) ----
        // JPanel groups several labels. GridLayout(4, 1) makes 4 rows,
        // 1 column so health / energy / happiness / status stack vertically.
        JPanel statsPanel = new JPanel(new GridLayout(4, 1, 5, 5));

        healthLabel = new JLabel();
        energyLabel = new JLabel();
        happinessLabel = new JLabel();
        statusLabel = new JLabel();
        statusLabel.setHorizontalAlignment(SwingConstants.CENTER);

        // Adding a component to a panel places it inside that panel.
        // Adding the panel to the frame places the whole group in CENTER.
        statsPanel.add(healthLabel);
        statsPanel.add(energyLabel);
        statsPanel.add(happinessLabel);
        statsPanel.add(statusLabel);
        frame.add(statsPanel, BorderLayout.CENTER);

        // ---- Buttons at the bottom (SOUTH) ----
        // Default JPanel layout (FlowLayout) places buttons in a row.
        JPanel buttonPanel = new JPanel();

        eatButton = new JButton("Eat");
        playButton = new JButton("Play");
        sleepButton = new JButton("Sleep");

        // ActionListener: Swing calls actionPerformed when the button is clicked.
        // Pattern for each button:
        //   1) change the Dog's stats
        //   2) call updateDisplay() so the labels match the new numbers
        eatButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                pet.eat();
                updateDisplay();
            }
        });

        // Play needs energy. If energy is 0, show a popup instead of playing.
        // JOptionPane.showMessageDialog pauses until the student clicks OK.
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

        // Fill the labels with the starting stats (all 70) before showing.
        updateDisplay();

        // setVisible(true) must be last: the window appears only after
        // every label, panel, and button has already been added.
        frame.setVisible(true);
    }

    // Copies the Dog's current numbers onto the JLabels.
    // Also turns buttons off and shows a death message if health is 0.
    // Called once at startup and again after every button click.
    private void updateDisplay() {
        healthLabel.setText("  Health: " + pet.getHealth());
        energyLabel.setText("  Energy: " + pet.getEnergy());
        happinessLabel.setText("  Happiness: " + pet.getHappiness());

        if (pet.isAlive()) {
            statusLabel.setText(pet.getName() + " is doing okay. Keep caring for them!");
            eatButton.setEnabled(true);
            playButton.setEnabled(true);
            sleepButton.setEnabled(true);
        } else {
            // Playing when health is low is the usual way the pet dies.
            statusLabel.setText("Your pet has died.");
            eatButton.setEnabled(false);
            playButton.setEnabled(false);
            sleepButton.setEnabled(false);
        }
    }

    // Starting point of the program. Java looks for main when you hit Run.
    // Creating PetApp runs the constructor, which builds and shows the GUI.
    public static void main(String[] args) {
        new PetApp();
    }
}
