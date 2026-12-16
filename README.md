# Petri Lab: Grow Your First Colony
Amina Shamshidinova, IT-2602

## 1. What the program does
The program simulates a colony of microbes in a Petri dish. Each microbe eats, burns energy every tick, divides when it has at least 80 energy and dies when its energy reaches 0. The dish stores microbes in an array and moves time forward one tick at a time. All fields are private and every input is checked, so invalid values never get into the objects.

## 2. How to compile and run
```
javac -d out src/*.java
java -cp out Main
java -cp out PetriTests
```

## 3. Screenshots
Main output:

![Main output 1](docs/screenshots/main1.png)
![Main output 2](docs/screenshots/main2.png)
![Main output 3](docs/screenshots/main3.png)
![Main output 4](docs/screenshots/main4.png)

All tests passing:

![Tests](docs/screenshots/tests.png)

## 4. Questions

**Why is there no setter for species, energy and generation?**
Species never changes, so it is final. Energy should change only through eat() and live(), because these methods follow the rules (0–100, death at 0). If there was setEnergy(), anyone could write setEnergy(-500) or bring a dead microbe back. Generation is set only when a microbe is born in divide(), so nobody outside the class should change it.

**Why does tick() save `before`?**
During the divide loop, add() puts daughters at the end of the array and increases count. If the loop used count, it would also visit the new daughters in the same tick. Saving before makes sure only the microbes that existed at the start of the tick live and divide. Daughters start living from the next tick.

**A bug I met and how I fixed it**
After I added the generation field, I accidentally replaced the energy field. javac showed 14 errors "cannot find symbol: variable energy". I checked the fields at the top of the class and added `private int energy;` back. Another bug: in countAlive() I wrote `slots[i] == alive`, but alive is a private field of Microbe, so I changed it to `slots[i].isAlive()`.

## 5. AI use
Tool: Claude (claude.ai).
What for: to explain Java syntax, make a plan, explain compile errors.
Code it touched: it showed templates and parts of methods (divide, strongest, removeDead, tick, printReport, toString) and the test file, which I studied, typed and compiled myself. It also gave the PlantUML text for the class diagram.