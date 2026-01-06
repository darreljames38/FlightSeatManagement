import java.io.BufferedReader;
import java.io.InputStreamReader;

public class FlightSeatManagement {

    public static void runPython(String action, String seat) {
        try {
            ProcessBuilder pb;

            if (seat == null) {
                pb = new ProcessBuilder("python", "seat_manager.py", action);
            } else {
                pb = new ProcessBuilder("python", "seat_manager.py", action, seat);
            }

            Process process = pb.start();

            BufferedReader reader = new BufferedReader(
                    new InputStreamReader(process.getInputStream())
            );

            String line;
            while ((line = reader.readLine()) != null) {
                System.out.println(line);
            }

            process.waitFor();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void main(String[] args) {

        System.out.println("Flight Seat Management System\n");

        System.out.println("Viewing seats:");
        runPython("view", null);

        System.out.println("\nBooking seat 1A:");
        runPython("book", "1A");

        System.out.println("\nViewing seats again:");
        runPython("view", null);

        System.out.println("\nCanceling seat 1A:");
        runPython("cancel", "1A");

        System.out.println("\nFinal seat status:");
        runPython("view", null);
    }
}
