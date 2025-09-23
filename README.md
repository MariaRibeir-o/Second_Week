# Java Threads Basics

This repository contains **three small examples** to learn the basics of working with **threads in Java**.  
The goal is to understand how to create, run, wait for, and stop threads.

## Examples

### 1. `NameThread`
- Simple example of creating and starting threads.
- Each thread runs 10 times with random sleep durations.
- The main thread does **not** wait for them to finish.

### 2. `NameThread_Join`
- Demonstrates how to use `.join()` to wait for threads.
- Each thread runs 10 times and then ends.
- The main thread waits for both threads to finish before printing `"Program ended."`.

### 3. `NameThread_Interruption`
- Demonstrates how to stop threads using `.interrupt()`.
- Threads run in a loop with random sleep durations.
- The main thread interrupts the worker threads after a few seconds.

## Key Concepts
- **Creating threads** by extending the `Thread` class.
- **Starting threads** with `.start()`.
- **Random delays** using `ThreadLocalRandom` and `Duration`.
- **Interrupting threads** using `.interrupt()`.
- **Joining threads** with `.join()` to wait for completion.
