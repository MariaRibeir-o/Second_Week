# Java Concurrency Cheat Sheet

## Overview
This document summarizes fundamental concepts of **Java concurrency**, including **threads**, **Runnable**, **join()**, and **Observer/Observable**. Useful for GUI applications or simulations with independent processes.

---

## Threads
- A **thread** is a lightweight unit of execution within a program.  
- Threads allow multiple tasks to run concurrently.  
- Two ways to create threads:
  1. Extend the `Thread` class.
  2. Implement the `Runnable` interface.

**Example (Thread):**
```java
class MyThread extends Thread {
    public void run() {
        System.out.println("Running in a thread");
    }
}
MyThread t = new MyThread();
t.start();```

---

## Runnable Interface

- `Runnable` has a single method `run()`.  
- Preferred when your class cannot extend `Thread`.

**Example (Runnable):**
```java
class Task implements Runnable {
    public void run() {
        System.out.println("Task running in a thread");
    }
}

Thread t = new Thread(new Task());
t.start();```

---

## join() Method

- `join()` makes one thread **wait for another to finish**.  
- Useful for sequential dependencies between threads.

**Example:**
```java
Thread t1 = new Thread(new Task());
Thread t2 = new Thread(new Task());
t1.start();
t2.start();
t1.join(); // wait for t1
t2.join(); // wait for t2
System.out.println("Both threads completed");```

---

## Observer/Observable Pattern

- `Observable` represents a subject whose state can change.  
- `Observer` is notified automatically when `Observable.notifyObservers()` is called.  
- Useful for decoupling **state changes from UI updates**.

**Example:**
```java
class Track implements Observer {
    public void update(Observable o, Object arg) {
        System.out.println("State changed in observable");
    }
}

Observable car = new Car();
Track track = new Track();
car.addObserver(track);```

---

## Best Practices

- Interrupt threads when needed using `Thread.interrupt()` and check `isInterrupted()`.  
- Use `synchronized` blocks or concurrency utilities for shared resources.  
- Use `Runnable` over `Thread` when inheritance is required.  
- For GUI updates in Swing, always use:
```java
SwingUtilities.invokeLater(() -> {
    // update GUI here
});```

---

## Summary

- Threads enable parallel execution.  
- `Runnable` separates task logic from thread management.  
- `join()` controls execution order between threads.  
- `Observer/Observable` decouples logic and UI updates.  
- Proper synchronization and interruption handling prevent concurrency issues.


