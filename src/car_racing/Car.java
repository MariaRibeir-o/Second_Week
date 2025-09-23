package car_racing;

import java.util.ArrayList;
import java.util.List;
import java.util.Observable;
import java.util.concurrent.ThreadLocalRandom;

import javax.swing.JLabel;
import javax.swing.SwingUtilities;

public class Car extends Observable implements Runnable {
	private int id;
	private int limit;
	private int position = 0;
	private JLabel winnerLabel;
	private static volatile boolean winnerDeclared = false;
	private static final List<Thread> threads = new ArrayList<>();

	public int getId() {
		return id;
	}

	public int getPosition() {
		return position;
	}

	public Car(int id, int limit, JLabel winnerLabel) {
		super();
		this.id = id;
		this.limit = limit;
		this.winnerLabel = winnerLabel;
	}

	public static void registerThread(Thread t) {
		synchronized (threads) {
			threads.add(t);
		}
	}

	@Override
	public void run() {
		try {
			while (position < limit && !Thread.currentThread().isInterrupted()) {
				position += 2;
				setChanged();
				notifyObservers();
				Thread.sleep(ThreadLocalRandom.current().nextLong(0, 500));
			}
			if (!winnerDeclared) {
				synchronized (Car.class) {
					if (!winnerDeclared) {
						winnerDeclared = true;
						SwingUtilities.invokeLater(() -> winnerLabel.setText("🏆 Winner is car " + (id + 1)));
					}
				}
				synchronized (threads) {
					for (Thread t : threads) {
						if (t != Thread.currentThread()) {
							t.interrupt();
						}
					}
				}
			}
		} catch (InterruptedException e) {
			System.out.println("Car " + id + " stopped.");
		}
	}
}
