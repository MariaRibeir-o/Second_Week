package horse_racing;

import java.awt.FlowLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JTextField;
import javax.swing.WindowConstants;

public class HorseFrame {
	private JFrame frame;

	public HorseFrame() {
		frame = new JFrame("Horse Racing");
		frame.setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
		addFrameContent();
		frame.pack();
	}

	public void open() {
		frame.setVisible(true);
	}

	private void addFrameContent() {
		frame.setLayout(new FlowLayout());
		JLabel title = new JLabel("Horse Racing");
		frame.add(title);
		JTextField text1 = new JTextField("30");
		frame.add(text1);
		JTextField text2 = new JTextField("30");
		frame.add(text2);
		JTextField text3 = new JTextField("30");
		frame.add(text3);
		JButton button = new JButton("Start");
		button.addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent e) {
				Horse h1 = new Horse(text1);
				Horse h2 = new Horse(text2);
				Horse h3 = new Horse(text3);
				h1.start();
				h2.start();
				h3.start();
			}
		});
		frame.add(button);
	}

	public static void main(String[] args) {
		HorseFrame window = new HorseFrame();
		window.open();
	}
}
