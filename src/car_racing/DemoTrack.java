package car_racing;

import java.awt.BorderLayout;

import javax.swing.JFrame;
import javax.swing.JLabel;

public class DemoTrack {

	public static void main(String[] args) {
		JFrame frame = new JFrame("Car race");
		frame.setSize(500, 300);
		frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		JLabel label = new JLabel("Racing...");

		Track track = new Track(4, 100);
        frame.setLayout(new BorderLayout());
        frame.add(track, BorderLayout.CENTER);
        frame.add(label, BorderLayout.SOUTH);
        

		Car c0 = new Car(0, 100, label);
		Car c1 = new Car(1, 100, label);
		Car c2 = new Car(2, 100, label);
		Car c3 = new Car(3, 100, label);

		c3.addObserver(track);
		c2.addObserver(track);
		c1.addObserver(track);
		c0.addObserver(track);

		frame.setVisible(true);

		Thread t3 = new Thread(c3);
		Thread t2 = new Thread(c2);
		Thread t1 = new Thread(c1);
		Thread t0 = new Thread(c0);

		Car.registerThread(t0);
		Car.registerThread(t1);
		Car.registerThread(t2);
		Car.registerThread(t3);

		t3.start();
		t2.start();
		t1.start();
		t0.start();
	}

}
