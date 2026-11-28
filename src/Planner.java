/**
 * Planner
 *
 * Serves as the class that does all the calculations
 * necessary to create the plan. Provides methods to calculate
 * the daily maxes, round the weights, mark rest days, build the schedule, etc.
 *
 * @author Blake Hall
 * @version 11/28/2026
 */

import java.time.LocalDate;

public class Planner {

    private static final int DELOAD_EVERY_N_WEEKS = 4;  // The number of weeks before a deload
    private static final double DELOAD_FACTOR = 0.9;  // The factor to decrease weight for a deload week

    // This method takes a workout plan as input, calculates, and stores the daily maxes for the given plan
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

    // This method takes an input weight and rounds it to a given increment.
    // If the input weight is 186 and the current rounding step is 2.5, it will round to 185
    static final double roundingStep = 2.5;
    public static double roundToStep(double weight) {
        return Math.round(weight / roundingStep) * roundingStep;
    }

    // Takes a workout plan input, checks which days are rest days, if it's a deload week, and fills the array with workout days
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

    // Takes an input of a workout plan and generates a boolean array with true designating rest days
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

    // Returns the number of sessions that are not rest days
    public static int getNumSessions(boolean[] restDays) {
        int count = 0;
        for (int i = 0; i < restDays.length; i++) {
            if (restDays[i] != true) {
                count++;
            }
        }
        return count;
    }

    // Takes an index, converts it into which week the plan is on and checks if it's a deload week
    public static boolean isDeloadWeek(int dayIndex) {
        int week = dayIndex / 7;
        int weekNumber = week + 1;

        if (weekNumber % DELOAD_EVERY_N_WEEKS == 0) {
            return true;
        }
        return false;
    }
}
