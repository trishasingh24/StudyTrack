
import java.io.PrintWriter;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;
import java.util.ArrayList;
import java.time.LocalDate;
import java.time.DayOfWeek;
import java.util.HashMap;
import java.time.format.DateTimeParseException;

public class StudyTrack {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        ArrayList<StudySession> sessions = new ArrayList<>();

        // Load previously saved sessions
        try (BufferedReader reader = new BufferedReader(
                new FileReader("sessions.csv"))) {

            String line;

            while ((line = reader.readLine()) != null) {
                String[] parts = line.split(",", -1);

                if (parts.length != 3) {
                    System.out.println("Skipping invalid saved session.");
                    continue;
                }

                try {
                    String subject = parts[0];
                    LocalDate date = LocalDate.parse(parts[1]);
                    int duration = Integer.parseInt(parts[2]);

                    if (subject.trim().isEmpty() || duration <= 0) {
                        System.out.println("Skipping invalid saved session.");
                        continue;
                    }

                    StudySession session = new StudySession(
                        subject, date, duration
                    );

                    sessions.add(session);

                } catch (DateTimeParseException | NumberFormatException e) {
                    System.out.println("Skipping invalid saved session.");
                }
            }

        } catch (java.io.FileNotFoundException e) {
            System.out.println("No previous sessions found.");

        } catch (IOException e) {
            System.out.println("Error loading sessions.");
        }

        int choice = 0;

        while (choice != 4) {

            System.out.println("\n===== STUDYTRACK =====");
            System.out.println("1. Add Study Session");
            System.out.println("2. View Study Sessions");
            System.out.println("3. View Study Statistics");
            System.out.println("4. Exit");
            System.out.println("5. Weekly Study Summary");

            System.out.print("Enter your choice: ");

            if (scanner.hasNextInt()) {
                choice = scanner.nextInt();
            } else {
                System.out.println("Invalid input. Please enter a number.");
                scanner.nextLine();
                continue;
            }

            switch (choice) {

                case 1:
                    scanner.nextLine();

                    System.out.print("Enter subject: ");
                    String subject = scanner.nextLine();

                    if (subject.trim().isEmpty()) {
                        System.out.println("Subject cannot be empty.");
                        break;
                    }

                    if (subject.contains(",")) {
                        System.out.println("Subject cannot contain commas.");
                        break;
                    }

                    System.out.print("Enter date (YYYY-MM-DD): ");

                    LocalDate date;

                    try {
                        date = LocalDate.parse(scanner.nextLine());
                    } catch (DateTimeParseException e) {
                        System.out.println("Invalid date. Use YYYY-MM-DD.");
                        break;
                    }

                    System.out.print("Enter duration (minutes): ");

                    if (!scanner.hasNextInt()) {
                        System.out.println("Invalid duration. Enter a number.");
                        scanner.nextLine();
                        break;
                    }

                    int duration = scanner.nextInt();

                    if (duration <= 0) {
                        System.out.println("Duration must be greater than zero.");
                        break;
                    }

                    StudySession session = new StudySession(
                        subject, date, duration
                    );

                    // Save the new session to the CSV file
                    try (PrintWriter writer = new PrintWriter(
                            new FileWriter("sessions.csv", true))) {

                        writer.println(
                            session.getSubject() + "," +
                            session.getDate() + "," +
                            session.getDuration()
                        );

                        writer.flush();

                        if (writer.checkError()) {
                            System.out.println("Error saving study session.");
                        } else {
                            sessions.add(session);
                            System.out.println("Study session saved!");
                        }

                    } catch (IOException e) {
                        System.out.println("Error saving study session.");
                    }

                    break;

                case 2:
                    if (sessions.isEmpty()) {
                        System.out.println("No study sessions found.");
                    } else {
                        System.out.println("\nStudy Sessions:");

                        for (StudySession s : sessions) {
                            System.out.println(
                                s.getSubject() + " | " +
                                s.getDate() + " | " +
                                s.getDuration() + " minutes"
                            );
                        }
                    }
                    break;

                case 3:
                    HashMap<String, Integer> totals = new HashMap<>();

                    for (StudySession s : sessions) {
                        String name = s.getSubject();
                        int minutes = s.getDuration();

                        int previous = totals.getOrDefault(name, 0);
                        totals.put(name, previous + minutes);
                    }

                    System.out.println("\n===== STUDY STATISTICS =====");

                    if (totals.isEmpty()) {
                        System.out.println("No study sessions found.");
                    } else {
                        for (String subjectName : totals.keySet()) {
                            int totalMinutes = totals.get(subjectName);
                            double hours = totalMinutes / 60.0;

                            System.out.println(
                                subjectName + ": " + hours + " hours"
                            );
                        }
                    }

                    break;

                case 4:
                    System.out.println("Goodbye!");
                    break;

                case 5:
                    // Find the Monday and Sunday of the current week
                    LocalDate today = LocalDate.now();
                    LocalDate monday = today.with(DayOfWeek.MONDAY);
                    LocalDate sunday = today.with(DayOfWeek.SUNDAY);

                    HashMap<String, Integer> weeklyTotals = new HashMap<>();
                    int weeklyMinutes = 0;

                    // Count only sessions from the current week
                    for (StudySession s : sessions) {
                        LocalDate sessionDate = s.getDate();

                        if (!sessionDate.isBefore(monday) &&
                            !sessionDate.isAfter(sunday)) {

                            String name = s.getSubject();
                            int minutes = s.getDuration();

                            int previous = weeklyTotals.getOrDefault(name, 0);
                            weeklyTotals.put(name, previous + minutes);

                            weeklyMinutes += minutes;
                        }
                    }

                    System.out.println("\n===== WEEKLY STUDY SUMMARY =====");
                    System.out.println("Week: " + monday + " to " + sunday);

                    if (weeklyTotals.isEmpty()) {
                        System.out.println("No study sessions this week.");
                    } else {
                        for (String subjectName : weeklyTotals.keySet()) {
                            int totalMinutes = weeklyTotals.get(subjectName);
                            double hours = totalMinutes / 60.0;

                            System.out.println(
                                subjectName + ": " + hours + " hours"
                            );
                        }

                        double totalHours = weeklyMinutes / 60.0;

                        System.out.println(
                            "\nTotal this week: " + totalHours + " hours"
                        );
                    }

                    break;

                default:
                    System.out.println("Invalid choice.");
            }
        }

        scanner.close();
    }
}
