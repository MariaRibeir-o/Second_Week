package horse_racing;

import java.util.concurrent.ThreadLocalRandom;

import javax.swing.JTextField;
import javax.swing.SwingUtilities;

public class Horse extends Thread {

    private JTextField textField;

    public Horse(JTextField textField) {
        this.textField = textField;
    }

    @Override
    public void run() {
        try {
            for (int i = 29; i >= 0; i--) {
                final int valor = i;
                SwingUtilities.invokeLater(() -> textField.setText(String.valueOf(valor)));

                long numero = ThreadLocalRandom.current().nextLong(0, 101);
                Thread.sleep(numero);
            }
        } catch (InterruptedException e) {
            e.printStackTrace();
            System.out.println("An exception occurred in the run method: " + e);
        }
    }
}