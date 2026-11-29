# StudyTrack – Java Study Hours Tracker

StudyTrack is a Java command-line application that helps students record their study sessions, track study time, and understand how much time they spend studying different subjects.

## The Problem

As a college student, I often find it difficult to keep track of how much time I spend studying different subjects throughout the week. Without an organized record of my study sessions, it becomes difficult to understand how I manage my time and identify which subjects need more attention.

I created StudyTrack to make recording study hours easier and help students become more aware of their study habits.

## How It Works

StudyTrack allows users to record study sessions by entering a subject, date, and duration in minutes.

The application provides four main options:

1. **Add Study Session:** Enter and save a new study session.
2. **View Study Sessions:** Display previously recorded sessions.
3. **View Study Statistics:** Calculate total study hours for each subject.
4. **Exit:** Close the application.

The application uses two Java classes:

- `StudyTrack.java` handles the command-line menu, user input, file operations, and study statistics.
- `StudySession.java` represents an individual study session using a subject, date, and duration.

An `ArrayList` stores study sessions while the application is running. Each session is also saved to a local CSV file named `sessions.csv`, allowing previous records to be loaded when the application restarts.

A `HashMap` is used to calculate the total study duration for each subject and convert the results into hours.

### System Diagram

![StudyTrack System Diagram](./StudyTrack%20Java%20Flowchart.png)

The diagram illustrates the application's menu navigation, input validation, CSV storage, and study statistics.

## Tech Stack

- **Programming Language:** Java
- **Development Environment:** Visual Studio Code
- **Java Development Kit (JDK):** Used to compile and run Java code
- **Scanner:** Accepts user input
- **ArrayList:** Stores study sessions in memory
- **BufferedReader and FileReader:** Load previously saved sessions
- **PrintWriter and FileWriter:** Save study sessions to CSV
- **LocalDate:** Handles study session dates
- **HashMap:** Calculates subject-wise study totals
- **Git and GitHub:** Version control and project documentation
- **Data Storage:** Local CSV file (`sessions.csv`)
- **External APIs:** None

## Setup and Installation

### Requirements

- Java Development Kit (JDK)
- Git
- Terminal or Visual Studio Code

### Step 1: Clone the Repository

Open Terminal and run:

```bash
git clone https://github.com/trishasingh24/StudyTrack.git
cd StudyTrack
```

### Step 2: Compile the Java Files

```bash
javac StudyTrack.java StudySession.java
```

### Step 3: Run StudyTrack

```bash
java StudyTrack
```

The application will display its main menu.

No additional libraries or API keys are required.

## Example Usage

### Main Menu

```text
===== STUDYTRACK =====
1. Add Study Session
2. View Study Sessions
3. View Study Statistics
4. Exit

Enter your choice:
```

### Adding a Study Session

```text
Enter your choice: 1
Enter subject: Mathematics
Enter date (YYYY-MM-DD): 2026-11-28
Enter duration (minutes): 60

Study session saved!
```

### Viewing Study Sessions

```text
Enter your choice: 2

Study Sessions:
Mathematics | 2026-11-27 | 90 minutes
Mathematics | 2026-11-28 | 60 minutes
```

### Viewing Study Statistics

```text
Enter your choice: 3

===== STUDY STATISTICS =====
Mathematics: 2.5 hours
```

### Exiting

```text
Enter your choice: 4
Goodbye!
```

## Data Storage

Study sessions are stored in a local CSV file named `sessions.csv`.

Each record contains the subject, date, and duration in minutes.

Example:

```csv
Mathematics,2026-11-27,90
Mathematics,2026-11-28,60
Physics,2026-11-28,45
```

The application loads previously saved records when it starts and appends new study sessions to the CSV file.

This allows study sessions to remain available even after the application is closed and restarted.

## Input Validation and Error Handling

StudyTrack includes basic input validation to prevent common errors.

The application:

- Rejects empty subject names.
- Prevents commas in subject names to preserve the CSV format.
- Checks that dates are valid.
- Rejects zero or negative study durations.
- Handles nonnumeric menu selections and durations.
- Skips invalid saved records.
- Handles a missing CSV file by starting without previous sessions.

## Roadmap

### Core Features

- [x] Set up the Java project and GitHub repository
- [x] Create the `StudySession` class
- [x] Implement the command-line menu
- [x] Add and view study sessions
- [x] Save sessions to CSV
- [x] Load saved sessions when the application starts
- [x] Calculate total study hours by subject
- [x] Implement input validation and error handling

### Further Development

- [ ] Weekly study progress summaries or graphs
- [ ] Custom study goals and reminders
- [ ] Personalized study recommendations

## Testing

StudyTrack has been tested using normal study-session inputs and by restarting the application to confirm that CSV records can be retrieved.

Additional final checks include invalid menu choices, empty subjects, invalid dates, nonpositive durations, multiple subjects, and malformed CSV records.

## Current Status

The core MVP has been implemented, including study-session recording, CSV persistence, subject-wise statistics, and input validation.

Future development may include weekly progress summaries, study goals, and visual reports.

## Demo

**Video walkthrough:** [Add video link here after recording]

## Author

Trisha Singh
