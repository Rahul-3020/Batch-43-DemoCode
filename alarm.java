import java.time.LocalTime;
import java.util.Scanner;

public class AlarmClock {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Input alarm time
        System.out.print("Set alarm time (HH:MM:SS): ");
        String alarmInput = scanner.nextLine();

        LocalTime alarmTime = LocalTime.parse(alarmInput);

        System.out.println("Alarm set for " + alarmTime);

        // Infinite loop to check time
        while (true) {
            LocalTime currentTime = LocalTime.now();

            // Print current time
            System.out.println("Current Time: " + currentTime);

            // Check if alarm time matches
            if (currentTime.getHour() == alarmTime.getHour() &&
                currentTime.getMinute() == alarmTime.getMinute() &&
                currentTime.getSecond() == alarmTime.getSecond()) {

                System.out.println("⏰ Alarm! Wake up!");

                // Beep sound
                java.awt.Toolkit.getDefaultToolkit().beep();
                break;
            }

            // Wait for 1 second
            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                System.out.println("Error: " + e.getMessage());
            }
        }

        scanner.close();
    }
}
