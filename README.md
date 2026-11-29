# Workout Progression Generator

Calculates a daily one rep max progression on a given exercise in order to reach a desired one rep max by a particular date

## The Problem

Reaching a specific strength goal or target weight on an exercise can often be difficult to optimally plan and track. Breaking a final goal into calculated and manageable daily lifts is often overlooked, or frequently done wrong by not adapting to missed workouts, daily strength, etc.

## How It Works

Takes user input such as a goal weight that the user wants to perform for a one rep max, their current one rep max, the date they want to achieve the goal, the current date, and the maximum number of days they want to workout before rest. The program will then output a structured program to slowly build strength progression to achieve the desired one rep max on the desired day, factoring in rest.

![System diagram](docs/flowchart.png)

## Tech Stack

- **Language:** Java
- **Libraries:** LocalDate, PrintWriter, FileOutputStream, ArrayList
- **External tools:** IntelliJ Idea

## Roadmap

- [x] Create and store user input for the various variables
- [x] Create method to calculate the weight increase needed per day based on user input
- [x]  Work with the method to display the goal weight one rep max for each day in the terminal
- [x]  Add rest days through user input and condition checking for multiple consecutive days
- [x]  Generate the final plan and store it in a text file
- [x]  Write tests
- [x] Add de-load weeks at 90% of that day's max (scheduled addition)

## Setup

### Requirements
- **Git**
- **JDK 25 or newer**

### Clone the repository
```
git clone https://github.com/Blake-h011/Workout-Progression-Generator.git
cd Workout-Progression-Generator
```

### Compile and run
From the project's source folder
```
javac *.java
java main
```

### Using the program
The program asks for six values:

| Prompt | Meaning |
|---|---|
| Current max | Your current one-rep max |
| Goal max | The one-rep max you want to reach |
| Start date | `yyyy-mm-dd`, or press Enter for today |
| End date | `yyyy-mm-dd` |
| Max consecutive workout days | A rest day is inserted after this many workout days in a row |
| Include a deload week every four weeks? (y/n) | Enter `y` to make every 4th week a deload week. Workout days that week are planned at 90% of their normal weight. Any other answer turns deloads off. |

### Example run
```
Enter your current max:
100
Enter your goal max:
140
Starting date (yyyy-mm-dd), or press Enter for today:
2026-11-21
Ending date (yyyy-mm-dd):
2026-11-27
Max consecutive workout days:
2
Include a deload week every four weeks? (y/n)
n

2026-11-21: 100.0
2026-11-22: 110.0
2026-11-23: Rest
2026-11-24: 120.0
2026-11-25: 130.0
2026-11-26: Rest
2026-11-27: 140.0
```

## Demo
https://youtu.be/K49coRDGloo

## Author

Blake Hall, [Github Page](https://github.com/Blake-h011)
