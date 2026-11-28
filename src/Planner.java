//TODO: Javadoc

import java.time.LocalDate;

public class Planner {

    private static final int DELOAD_EVERY_N_WEEKS = 4;
    private static final double DELOAD_FACTOR = 0.9;

    public static double[] calculateOneRepMaxes(WorkoutPlan input) {
        double currentWeight = input.getCurrentMax();
        double goalWeight = input.getGoalMax();
        boolean[] restDays = markRestDays(input);
        int numberOfSessions = getNumSessions(restDays);
        double[] maxes = new double[numberOfSessions];
        double increment = (goalWeight - currentWeight) / (numberOfSessions - 1);

        for (int i = 0; i < numberOfSessions; i++) {
            maxes[i] = roundToStep(currentWeight + (i * increment));
        }
        maxes[0] = currentWeight;
        maxes[numberOfSessions - 1] = goalWeight;
        return maxes;
    }

    static final double roundingStep = 2.5;
    public static double roundToStep(double weight) {
        return Math.round(weight / roundingStep) * roundingStep;
    }

    public static void buildSchedule(WorkoutPlan plan) {
        double[] weights = calculateOneRepMaxes(plan);
        boolean[] restDays = markRestDays(plan);
        int numSessions = getNumSessions(restDays);
        int nextWeight = 0;

        for (int i = 0; i < restDays.length; i++) {
            LocalDate date = plan.getStartDate().plusDays(i);
            if (restDays[i] == true) {
                plan.addDay(new WorkoutDay(0.0, true, date));
            }
            else {
                double weight = weights[nextWeight];
                boolean isLastSession = (nextWeight == weights.length - 1);
                boolean deload = plan.isDeloadEnabled() && isDeloadWeek(i) && !isLastSession;

                if (deload) {
                    weight = roundToStep(weight * DELOAD_FACTOR);
                }

                plan.addDay(new WorkoutDay(weight, false, date, deload));
                nextWeight++;
            }
        }
    }

    public static boolean[] markRestDays(WorkoutPlan input) {
        boolean[] restDays = new boolean[input.getTotalDays()];
        int consecutive = 0;
        int maxDays = input.getMaxDays();

        for (int i = 0; i < restDays.length; i++) {
            if (consecutive >= maxDays) {
                restDays[i] = true;
                consecutive = 0;
            }
            else {
                consecutive++;
            }
        }
        return restDays;
    }

    public static int getNumSessions(boolean[] restDays) {
        int count = 0;
        for (int i = 0; i < restDays.length; i++) {
            if (restDays[i] != true) {
                count++;
            }
        }
        return count;
    }

    public static boolean isDeloadWeek(int dayIndex) {
        int week = dayIndex / 7;
        int weekNumber = week + 1;

        if (weekNumber % DELOAD_EVERY_N_WEEKS == 0) {
            return true;
        }
        return false;
    }
}
