package number_generator;

import java.util.concurrent.ThreadLocalRandom;

public class ThreadA extends Thread {
	private Thread a;
	private int totalNumber;

	public ThreadA() {
		a = new Thread();
		a.start();
	}

	@Override
	public void run() {
		try {
			a.join();
			while (!a.isInterrupted()) {
				totalNumber++;
				Thread.interrupted();
				System.out.println(ThreadLocalRandom.current().nextLong(1000, 9999));
			}
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}

	public void stopThread() {
		a.interrupt();
		System.out.println("ThreadA total number: " + totalNumber);
	}
}
