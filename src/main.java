import java.io.PrintWriter;
import java.io.FileOutputStream;

//TODO: Javadoc, write tests

public static void main(String[] args) {
    double currentMax = 0.0;
    while (true) {
        try {
            currentMax = Double.parseDouble(IO.readln("Enter your current max:\n"));
            if (currentMax <= 0) {
                IO.println("Max must be greater than zero");
                continue;
            }
            break;
        } catch (NumberFormatException e) {
            IO.println("Enter a valid number");
        }
    }

    double goalMax = 0.0;
    while (true) {
        try {
            goalMax = Double.parseDouble(IO.readln("Enter your goal max:\n"));
            if (goalMax <= 0) {
                IO.println("Goal max must be greater than zero");
                continue;
            }
            break;
        } catch (NumberFormatException e) {
            IO.println("Enter a valid number");
        }
    }

    LocalDate startDate = null;
    while (true) {
        String input = IO.readln("Starting date (yyyy-mm-dd)\n");
        if (input.isEmpty()) {
            startDate = LocalDate.now();
            break;
        }
        try {
            startDate = LocalDate.parse(input);
            break;
        } catch (DateTimeParseException e) {
            IO.println("Enter a valid date");
        }
    }

    LocalDate endDate = null;
    while (true) {
        try {
            endDate = LocalDate.parse(IO.readln("Ending date (yyyy-mm-dd)\n"));
            break;
        } catch (DateTimeParseException e) {
            IO.println("Enter a valid date");
        }
    }

    int maxDays = 0;
    while (true) {
        try {
            maxDays = Integer.parseInt(IO.readln("Enter the maximum number " +
                    "of days you want to workout in a row:\n"));
            break;
        } catch (NumberFormatException e) {
            IO.println("Enter a valid number");
        }
    }

    String deload = IO.readln("Include a deload week every four weeks? (y/n)\n");
    WorkoutPlan plan = new WorkoutPlan(currentMax, goalMax, startDate, endDate, maxDays);
    deload = deload.toLowerCase();
    plan.setDeloadEnabled(deload.equals("y"));
    Planner.buildSchedule(plan);

    try (PrintWriter pw = new PrintWriter(new FileOutputStream("plan.txt"))) {
        for (int i = 0; i < plan.getSchedule().size(); i++) {
            pw.println(plan.getSchedule().get(i));
        }
    } catch (IOException e) {
        e.printStackTrace();
    }
}
