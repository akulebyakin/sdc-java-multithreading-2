# Task 3: Barrier and Semaphore

A multithreaded conveyor synchronization system using Barrier and Semaphore patterns.

## Description

This application demonstrates synchronization of multiple conveyor threads:

- **Barrier** - blocks conveyors until all reach a ready state before starting a new production batch
- **Semaphore** - limits the number of conveyors that can simultaneously perform critical operations (e.g., access to workstations or quality control)

## Features

- Thread-based entities for shared resource access
- State pattern for conveyor states
- Configuration loaded from file
- Logging with Log4J2

## How It Works

1. Conveyors perform initial operations and wait at the barrier
2. Once all conveyors reach the barrier, they are released simultaneously
3. Semaphore controls access to limited resources during critical sections
