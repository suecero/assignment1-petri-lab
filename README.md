# Petri Lab
This program simulates a colony of microbes in a Petri dish. Microbes gain energy by feeding and expend it at each step (or tick). A microbe that has accumulated 80 or more units of energy can divide, passing half of its energy to a "clone" organism. If a microbe’s energy reserves fall to 0, it dies and may be removed from the dish.
## How to compile and run
```
javac -d out src/*.java
java -cp out Main
java -cp out PetriTests
```
## Screenshots
![Main output](docs/screenshots/main.png)

![Tests](docs/screenshots/tests.png)
## Questions
**Why is there no setter for species, energy and generation?**
If energy had some sort of setter, one could set its level above 100 or imbue a dead microbe with energy. A species has no such regulator, because a microbe cannot transform into a different species just as I cannot become a cat. A generation indicates a microbe’s place in the "family tree," so there is no reason to change it.
**Why does tick() save `before`, if a daughter could not divide in its first tick anyway?**
Descendants are added to the array, which means that the value of `count` increases while the loop is executing. Using the `before` variable ensures that the loop iterates only over those microbes that existed at the start of the time step. An offspring organism can have a maximum of 50 units of energy, while 80 units are required for division so it wouldn't be able to divide anyway but thanks to `before`, the code does not rely on this fact.
**One bug I met and how I fixed it**
I was checking the `label` parameter using the condition `label != null || !label.isBlank()`. If `label` was `null`, the first part of the condition evaluated to false, causing Java to proceed to the second part and call the `isBlank()` method on a `null` object—which resulted in a `NullPointerException`. I fixed this by replacing `||` with `&&`: now, if `label` is `null`, Java stops immediately after the first check, and `label` is assigned the value `"dish"`.