package number_generator;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.WindowConstants;

public class NumberGenerator {

	public NumberGenerator() {}
	
	public static void main(String[] args) throws InterruptedException {
		ThreadA tA = new ThreadA();
		ThreadB tB = new ThreadB();
		
		JFrame frame = new JFrame("NumberGenerator");
		frame.setSize(100, 100);
		frame.setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
		
		JButton button = new JButton("Stop");
		button.addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent e) {
				tA.stopThread();
				tB.stopThread();
			}
		});
		frame.add(button);
		frame.setVisible(true);
		frame.pack();
		
		tA.start();
		tB.start();
	}
}
