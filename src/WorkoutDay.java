import java.time.LocalDate;

//TODO: Javadoc

public class WorkoutDay {
    private double dailyMax;
    private boolean isRestDay;
    private LocalDate date;
    private boolean deload;

    public WorkoutDay(double dailyMax, boolean isRestDay, LocalDate date, boolean deload) {
        this.dailyMax = dailyMax;
        this.isRestDay = isRestDay;
        this.date = date;
        this.deload = deload;
    }
    public WorkoutDay(double dailyMax, boolean isRestDay, LocalDate date) {
        this.dailyMax = dailyMax;
        this.isRestDay = isRestDay;
        this.date = date;
    }

    public double getDailyMax() {
        return this.dailyMax;
    }
    public boolean isRestDay() {
        return this.isRestDay;
    }
    public LocalDate getDate() {
        return this.date;
    }
    public boolean isDeload() {return this.deload;}

    public void setDailyMax(double dailyMax) {
        this.dailyMax = dailyMax;
    }

    @Override
    public String toString() {
        if (isRestDay() == true) {
            return getDate() + ": Rest";
        }
        if (isDeload() == true) {
            return getDate() + " Deload: " + getDailyMax();
        }
        return getDate() + ": " + getDailyMax();
    }
}
