# Task Processor - Multithreaded Java Application

A demonstration of concurrent task processing in Java using modern multithreading patterns and thread-safe collections. This project involves parallel execution, thread pool management, and result aggregation.

## Overview

The Task Processor demonstrates efficient parallel task execution using Java's `ExecutorService` and `CompletionService`. Tasks are submitted to a thread pool and processed as they complete, regardless of submission order, maximizing throughput and resource utilization.

## Features

- **Thread Pool Management**: Uses `ExecutorService` with configurable thread pool size for efficient resource management
- **CompletionService Pattern**: Processes tasks in completion order (not submission order) for optimal throughput
- **Thread-Safe Collections**: Utilizes `ConcurrentHashMap` and `AtomicInteger` for lock-free concurrent operations
- **Callable & Future Pattern**: Implements `Callable` interface for tasks with return values and `Future` for asynchronous result retrieval
- **Graceful Shutdown**: Two-phase shutdown with timeout handling for proper resource cleanup
- **Exception & Interrupt Handling**: Robust error handling with proper interrupt status preservation
- **Immutable Results**: Uses Java records for inherently thread-safe result containers

## Project Structure

```
TaskProcessor/
├── src/
│   ├── App.java              # Main application entry point
│   ├── Task.java             # Callable task implementation
│   ├── TaskProcessor.java    # Core processor with thread pool management
│   └── TaskResult.java       # Immutable result record
├── bin/                      # Compiled class files (gitignored)
└── README.md                 # This file
```

## Requirements

- Java 14 or higher (for record support)
- No external dependencies required

## Building and Running

### Compile

```bash
javac -d bin src/*.java
```

### Run

```bash
java -cp bin App
```

## Usage

The application creates a thread pool with 4 worker threads and processes 10 tasks concurrently. Each task simulates work by sleeping for 300ms, then returns a computed result.

### Example Output

```
Starting Multithreaded Task Processor...

Submitting tasks...

Processing tasks...
Task 3 executed by pool-1-thread-3
Task 1 executed by pool-1-thread-1
Task 2 executed by pool-1-thread-2
Task 4 executed by pool-1-thread-4
Task 1 completed with result: 2
Task 3 completed with result: 6
Task 2 completed with result: 4
...

========================================
RESULTS
========================================
Completed tasks: 10
Task 1 -> Result: 2
Task 2 -> Result: 4
...
```

### Shutdown Pattern
The shutdown method implements a two-phase shutdown:
1. Graceful shutdown: Waits up to 5 seconds for tasks to complete
2. Force shutdown: Terminates remaining tasks if timeout is exceeded
