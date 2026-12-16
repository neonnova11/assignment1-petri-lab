# Petri Lab — Assignment 1 (Java OOP)

## 1. What the program does

This program is a simple simulation of a Petri dish with microbes.

Each microbe has a name, species, energy, size, generation number, and life status. During each tick, living microbes lose energy. If a microbe has 80 energy or more, it can divide and create a new microbe.

The Petri dish can feed all microbes, find the strongest microbe, calculate the average energy, count living microbes, and remove dead microbes.

The classes also check input values. Invalid values are replaced with default values or rejected. This helps prevent errors while the program is running.

## 2. How to compile and run

You need Java 17 or a newer version.

Open a terminal in the project folder and run these commands:

```bash
javac -d out src/*.java
java -cp out Main
java -cp out PetriTests
```

The first command compiles the Java files. The second starts the main program. The third runs the tests.

## 3. Screenshots

### Main program — start

![Main output start](docs/screenshots/main1.png)

### Main program — end

![Main output end](docs/screenshots/main2.png)

### Test results

![Test results](docs/screenshots/tests.png)

All tests pass.

### Class diagram

![Class diagram](docs/classes.png)

## 4. Questions

### Why is there no setter for species, energy, and generation?

The species does not change after a microbe is created, so this field is final.

Energy can change only through the methods `eat()`, `live()`, and `divide()`. These methods follow the energy rules and keep the value between 0 and 100. A setter could allow other code to set an incorrect value.

Generation changes only when a microbe divides. Because of this, a separate setter is not needed.

### Why does `tick()` save the value of `before`?

The variable `before` stores the number of microbes at the start of a tick.

New microbes are added to the end of the array. The loops use `before` as their limit, so new microbes are not processed during the same tick.

This is important because new microbes should start their life in the next tick. Without `before`, a new microbe could lose energy immediately after it is created.

### A bug I had and how I fixed it

One problem was that new microbes could be processed during the same tick in which they were created.

I fixed this by saving the number of microbes at the start of the tick in the variable `before`. Now, only the microbes that existed at the beginning of the tick are processed. New microbes start their life in the next tick.

## 5. AI use
I used AI a little during this project. First, I used it to check the syntax of my code and help me avoid small mistakes. It also helped me understand the Java programming language . In addition, AI helped me understand how to use Git and GitHub. It explained how to upload my project correctly and how to work with these tools.


