# Button Calculator
## Table of Contents

1. <a href=#intro>Intro</a>
1. <a href=#demo>Demo</a>
2. <a href=#necessary>Pre-requisites</a>
3. <a href=#torun>How To Run</a>
5. <a href=#extra>Extra</a>

----

<h1 id="intro">Intro</h1>

This is a JavaFX program that creates a simple button calculator that does arithmetic with the correct order of operations. (i.e. Multiplication/Division first, then Addition/Subtraction). It can handle negative numbers and it rounds off to 4 significant figures.

----

<h1 id="demo">Demo</h1>

![](assets/InitialDemoCalculator.gif)

![](assets/ErrorMessageCalculator.gif)

![](assets/NegativeNumCalculator.gif)

----

<h1 id="necessary">Pre-Requisites</h1>

1. Java Development Kit(JDK): I used JDK 20 and the project is setup to run JDK 20.

2. Gradle: You must have a way to run Gradle scripts. This project was developed in IntelliJ, so if you use IntelliJ you shouldn't have any issues. You could set up Gradle for your specific IDE to run it as well.

---

<h1 id="torun">How To Run</h1>

1. Sync your Gradle to the project and configure any dependency with Gradle if there are any issues.

2. Once Gradle finishes downloading the dependencies like JavaFX, you can build the program with the Gradle build command.

3. Once finished building, you can now run the program by running the Gradle run command.

--------

<h1 id="extra">Extra</h1>

If the input is not a valid equation, the program will output an error message saying there is invalid input. 