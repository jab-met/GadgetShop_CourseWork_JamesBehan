import javax.swing.*;
import java.util.ArrayList;
import javafx.scene.control.Button;

public class GadgetShop extends JFrame {

    private final JTextField modelField = new JTextField();
    private final JTextField priceField = new JTextField();
    private final JTextField weightField = new JTextField();
    private final JTextField sizeField = new JTextField();
    private final JTextField creditField = new JTextField();
    private final JTextField memoryField = new JTextField();
    private final JTextField phoneField = new JTextField();
    private final JTextField durationField = new JTextField();
    private final JTextField downloadField = new JTextField();
    private final JTextField displayNumberField = new JTextField();

    private final JTextArea logArea = new JTextArea();
    private final ArrayList<Gadget> gadgets = new ArrayList<>();

    public GadgetShop() {
        setTitle("Gadget Shop");
        setSize(1000, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(null);

        addLabelAndField("Model:", modelField, 20, 20);
        addLabelAndField("Price:", priceField, 20, 50);
        addLabelAndField("Weight:", weightField, 20, 80);
        addLabelAndField("Size:", sizeField, 20, 110);
        addLabelAndField("Credit:", creditField, 20, 140);
        addLabelAndField("Memory:", memoryField, 20, 170);
        addLabelAndField("Phone Number:", phoneField, 20, 200);
        addLabelAndField("Duration:", durationField, 20, 230);
        addLabelAndField("Download Size:", downloadField, 20, 260);
        addLabelAndField("Display Number:", displayNumberField, 20, 290);

        JButton addMobileBox = new JButton("Add Mobile");
        addMobileBox.setBounds(250, 20, 150, 25);
        add(addMobileBox);

        JButton addMP3Box = new JButton("Add MP3");
        addMP3Box.setBounds(250, 50, 150, 25);
        add(addMP3Box);

        JButton displayBox = new JButton("Display All");
        displayBox.setBounds(250, 80, 150, 25);
        add(displayBox);

        JButton makeCallBox = new JButton("Make Call");
        makeCallBox.setBounds(250, 110, 150, 25);
        add(makeCallBox);

        JButton downloadBox = new JButton("Download Music");
        downloadBox.setBounds(250, 140, 150, 25);
        add(downloadBox);

        JButton clearBox = new JButton("Clear Fields");
        clearBox.setBounds(250, 170, 150, 25);
        add(clearBox);

        logArea.setBounds(450, 20, 500, 300);
        logArea.setEditable(false);
        add(logArea);

        // Actions
        //This will add the addMobile button
        addMobileBox.addActionListener(e -> {
            try {
                Mobile m = new Mobile(modelField.getText(),
                        Double.parseDouble(priceField.getText().trim()),
                        Integer.parseInt(weightField.getText().trim()),
                        sizeField.getText(),
                        Integer.parseInt(creditField.getText().trim()));
                gadgets.add(m);
                logArea.append("Added Mobile: " + m + "\n");
                m.display();
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Invalid input for Mobile.");
            }
        });
        //This will ad the MP3 button
        addMP3Box.addActionListener(e -> {
            try {
                MP3 p = new MP3(modelField.getText(),
                        Double.parseDouble(priceField.getText().trim()),
                        Integer.parseInt(weightField.getText().trim()),
                        sizeField.getText(),
                        Integer.parseInt(memoryField.getText().trim()));
                gadgets.add(p);
                logArea.append("Added MP3: " + p + "\n");
                p.display();
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Invalid input for MP3.");
            }
        });
        
        displayBox.addActionListener(e -> {
            logArea.append("----- All Gadgets -----\n");
            for (int i = 0; i < gadgets.size(); i++) {
                logArea.append("Gadget #" + i + ": " + gadgets.get(i) + "\n");
                gadgets.get(i).display();
            }
        });
        // This will add the make a call button
        makeCallBox.addActionListener(e -> {
            try {
                int index = Integer.parseInt(displayNumberField.getText().trim());
                Gadget g = gadgets.get(index);
                if (g instanceof Mobile) {
                    ((Mobile) g).makeCall(phoneField.getText(), Integer.parseInt(durationField.getText().trim()));
                    logArea.append("Called from Mobile #" + index + "\n");
                } else {
                    JOptionPane.showMessageDialog(this, "Selected gadget is not a Mobile.");
                }
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Invalid input for Make Call.");
            }
        });
        // This will add a downlaod button
        downloadBox.addActionListener(e -> {
            try {
                int index = Integer.parseInt(displayNumberField.getText().trim());
                Gadget g = gadgets.get(index);
                if (g instanceof MP3) {
                    ((MP3) g).downloadMusic(Integer.parseInt(downloadField.getText().trim()));
                    logArea.append("Downloaded music to MP3 #" + index + "\n");
                } else {
                    JOptionPane.showMessageDialog(this, "Selected gadget is not an MP3.");
                }
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Invalid input for Download Music.");
            }
        });
        // this will add a clear button to empty the fields
         clearBox.addActionListener(e -> {
            modelField.setText("");
            priceField.setText("");
            weightField.setText("");
            sizeField.setText("");
            creditField.setText("");
            memoryField.setText("");
            phoneField.setText("");
            durationField.setText("");
            downloadField.setText("");
            displayNumberField.setText("");
        });

        setVisible(true);
    }

    private void addLabelAndField(String labelText, JTextField field, int x, int y) {
        JLabel label = new JLabel(labelText);
        label.setBounds(x, y, 120, 25);
        add(label);

        field.setBounds(x + 140, y, 100, 25);
        add(field);
    }

    public static void main(String[] args) {
        new GadgetShop();
    }
}