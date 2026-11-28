import java.time.LocalDate;
import java.util.ArrayList;
import java.time.temporal.ChronoUnit;

/**
 * Workout Plan
 *
 * Serves as a class that stores individual workout days
 * as well as the input information from main in one object.
 * Has the ability to get the data the user entered, get the
 * schedule, etc.
 *
 * @author Blake Hall
 * @version 11/28/2026
 */

public class WorkoutPlan {
    private double currentMax;
    private double goalMax;
    private LocalDate startDate;
    private LocalDate endDate;
    private int maxDays;
    private ArrayList<WorkoutDay> schedule = new ArrayList<>();
    private boolean deloadEnabled = false;

    public WorkoutPlan(double currentMax, double goalMax, LocalDate startDate,
                       LocalDate endDate, int maxDays) {
        this.currentMax = currentMax;
        this.goalMax = goalMax;
        this.startDate = startDate;
        this.endDate = endDate;
        this.maxDays = maxDays;
    }

    public void setCurrentMax(double currentMax) {
        this.currentMax = currentMax;
    }
    public void setGoalMax(double goalMax) {
        this.goalMax = goalMax;
    }
    public void setStartDate(LocalDate startDate) {
        this.startDate = startDate;
    }
    public void setEndDate(LocalDate endDate) {
        this.endDate = endDate;
    }
    public void setMaxDays(int maxDays) {
        this.maxDays = maxDays;
    }


    public double getCurrentMax() {
        return this.currentMax;
    }
    public double getGoalMax() {
        return this.goalMax;
    }
    public LocalDate getStartDate() {
        return this.startDate;
    }
    public LocalDate getEndDate() {
        return this.endDate;
    }
    public int getMaxDays() {
        return this.maxDays;
    }
    public ArrayList<WorkoutDay> getSchedule() {
        return this.schedule;
    }

    // Gets the number of days between the start and end date. Better than LocalDate for handling across months
    public int getTotalDays() {
        return (int) ChronoUnit.DAYS.between(getStartDate(), getEndDate()) + 1;
    }

    public void addDay(WorkoutDay day) {
        schedule.add(day);
    }

    public boolean isDeloadEnabled() {
        return this.deloadEnabled;
    }

    public void setDeloadEnabled(boolean deloadEnabled) {
        this.deloadEnabled = deloadEnabled;
    }
}
