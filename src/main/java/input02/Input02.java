package input02;

import javax.swing.JOptionPane;

public class Input02 {
    public static void main(String[] args) {
        
        JOptionPane.showMessageDialog(null,
                "Hier gibts keinen Input, nur eine Mitteilung",
                "Titel",
                0);

        
        String input1 = (String)JOptionPane.showInputDialog(null,
                "Ist dies eine Frage?",
                "Dialogtitel",
                2,
                null,
                null,
                "Gib hier etwas ein");
        
        
        String[] acceptableValues = {"Wahl 1", "Wahl 2", "Wahl 3"};
        String input2 = (String)JOptionPane.showInputDialog(null,
                "Ist dies eine Frage?",
                "Dialogtitel",
                2,
                null,
                acceptableValues,
                acceptableValues[1]);
                
    }
}