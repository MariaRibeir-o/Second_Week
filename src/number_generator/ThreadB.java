package number_generator;

import java.util.concurrent.ThreadLocalRandom;

public class ThreadB extends Thread {
	private Thread b;
	private int totalNumber;

	public ThreadB() {
		b = new Thread();
		b.start();
	}

	@Override
	public void run() {
		try {
			b.join();
			while (!b.isInterrupted()) {
				totalNumber++;
				System.out.println(ThreadLocalRandom.current().nextLong(1, 9));
				Thread.sleep(500);
			}
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}

	public void stopThread() {
		b.interrupt();
		System.out.println("ThreadB total number: " + totalNumber);
	}
}
