
# StudyTrack – Java Study Hours Tracker

StudyTrack is a Java command-line application that helps students record study sessions, track study hours, and understand how much time they spend studying different subjects.

The application also includes a Weekly Study Summary feature that allows students to review their study progress during the current week.

## The Problem

As a college student, I often find it difficult to keep track of how much time I spend studying different subjects throughout the week. Without an organized record of my study sessions, it becomes difficult to understand how I manage my time and identify which subjects need more attention.

I created StudyTrack to make recording study hours easier and help students become more aware of their study habits.

## How It Works

StudyTrack allows users to record study sessions by entering a subject, date, and duration in minutes.

The application provides five main options:

1. **Add Study Session:** Enter and save a new study session.
2. **View Study Sessions:** Display previously recorded study sessions.
3. **View Study Statistics:** Calculate total study hours for each subject across all recorded sessions.
4. **Exit:** Close the application.
5. **Weekly Study Summary:** Display study hours for each subject during the current week, along with the total weekly study time.

The application uses two Java classes:

- `StudyTrack.java` handles the command-line menu, user input, CSV file operations, study statistics, and weekly summaries.
- `StudySession.java` represents an individual study session with a subject, date, and duration.

An `ArrayList` stores study sessions while the application is running.

Each session is also saved to a local CSV file named `sessions.csv`, allowing previously recorded sessions to be loaded when the application restarts.

A `HashMap` calculates total study duration for each subject and converts the results from minutes into hours.

The Weekly Study Summary uses `LocalDate` and `DayOfWeek` to identify the current Monday-to-Sunday week and calculate study hours only for that period.

### System Diagram

![StudyTrack System Diagram](./StudyTrack%20Workflow%20Flowchart.png)

The diagram illustrates the application's overall workflow, including loading saved sessions, menu navigation, input validation, CSV storage, subject-wise statistics, and the additional Weekly Study Summary feature.

## Tech Stack

- **Programming Language:** Java
- **Development Environment:** Visual Studio Code
- **Java Development Kit (JDK):** Compiles and runs Java code
- **Scanner:** Accepts user input
- **ArrayList:** Stores study sessions in memory
- **BufferedReader and FileReader:** Load saved study sessions from CSV
- **PrintWriter and FileWriter:** Save study sessions to CSV
- **LocalDate:** Stores and validates study session dates
- **DayOfWeek:** Identifies the start and end of the current week
- **HashMap:** Calculates study totals by subject
- **Git and GitHub:** Version control and project documentation
- **Data Storage:** Local CSV file (`sessions.csv`)
- **External APIs:** None

## Setup and Installation

### Requirements

- Java Development Kit (JDK) installed
- Git installed
- Terminal or a Java-compatible development environment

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
5. Weekly Study Summary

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

### Weekly Study Summary

Selecting option 5 displays study sessions recorded during the current week.

The application identifies the current Monday and Sunday, filters saved sessions by date, and calculates the total study time for each subject.

For example, when run during the week of November 23–29, 2026:

```text
Enter your choice: 5

===== WEEKLY STUDY SUMMARY =====
Week: 2026-11-23 to 2026-11-29
Mathematics: 2.5 hours
Physics: 1.0 hours

Total this week: 3.5 hours
```

This is an example. The displayed week and study totals depend on the current date and the user's saved records.

If no sessions are recorded during the current week, the application displays:

```text
No study sessions this week.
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
Physics,2026-11-28,60
```

The application loads previously saved records when it starts and appends new study sessions to the CSV file.

This allows study sessions to remain available even after the application is closed and restarted.

## Input Validation and Error Handling

StudyTrack includes input validation to prevent common errors.

The application:

- Rejects empty subject names.
- Prevents commas in subject names to preserve the CSV format.
- Checks that dates are valid.
- Rejects zero or negative study durations.
- Handles nonnumeric menu selections and durations.
- Skips invalid saved records.
- Handles a missing CSV file by starting without previous sessions.
- Displays a message when no study sessions are available.
- Handles weeks with no recorded study sessions.

## Additional Schedule Feature – Weekly Study Summary

The Weekly Study Summary was developed as an additional feature beyond the initial Minimum Viable Product (MVP).

It was selected from the Schedule quadrant of the project's Eisenhower Matrix, which identified weekly study progress tracking as an important future improvement.

### How the Feature Works

1. The user selects option 5 from the main menu.
2. The application uses `LocalDate.now()` to determine the current date.
3. `DayOfWeek.MONDAY` and `DayOfWeek.SUNDAY` identify the current week's boundaries.
4. The application loops through the saved `StudySession` objects.
5. Sessions outside the current week are excluded.
6. A `HashMap` calculates the total study duration for each subject.
7. The application displays the subject-wise totals and overall weekly study hours.

### Why This Feature Is Useful

The original statistics feature displays total study hours across all saved sessions.

The Weekly Study Summary focuses specifically on the current week, allowing students to review their recent study habits and understand how their time was distributed across subjects.

### Development and Version Control

The Weekly Study Summary was developed on a separate Git feature branch named `weekly-summary`.

The feature was designed to extend the existing application without changing the `StudySession` class or CSV storage format.

## Roadmap

### Core MVP Features

- [x] Set up the Java project and GitHub repository
- [x] Create the `StudySession` class
- [x] Implement the command-line menu
- [x] Add and view study sessions
- [x] Save sessions to CSV
- [x] Load saved sessions when the application starts
- [x] Calculate total study hours by subject
- [x] Implement input validation and error handling

### Additional Schedule Feature

- [x] Implement Weekly Study Summary
- [x] Calculate current-week date boundaries
- [x] Filter study sessions by date
- [x] Calculate weekly study hours by subject
- [x] Display total weekly study hours

### Future Development

- [ ] Add graphical visualizations of weekly study progress
- [ ] Implement custom study goals and reminders
- [ ] Provide personalized study recommendations
- [ ] Allow users to view summaries for previous weeks
- [ ] Export study statistics into reports

## Testing

StudyTrack has been tested using normal study-session inputs and by restarting the application to confirm that CSV records can be retrieved.

The application supports testing of the following scenarios:

- Adding and viewing valid study sessions
- Saving study sessions to CSV
- Loading previously saved sessions
- Calculating study statistics across multiple subjects
- Rejecting empty subject names
- Rejecting invalid dates
- Rejecting zero or negative durations
- Handling nonnumeric menu selections
- Handling missing or malformed CSV records
- Displaying weekly study totals for the current week
- Excluding sessions outside the current week
- Handling a week with no recorded sessions

## Current Status

The core MVP has been implemented, including study-session recording, CSV persistence, subject-wise statistics, and input validation.

An additional Weekly Study Summary feature has also been added to the application.

The project currently operates through a Java command-line interface and stores data locally without requiring external APIs or databases.

Future improvements may include study goals, graphical reports, and personalized recommendations.

## Demo

**Video walkthrough:** [Watch StudyTrack Demo](https://youtu.be/wSeurp5HsDM)


## Author

Trisha Singh
