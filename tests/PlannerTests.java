import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import java.time.LocalDate;
import java.util.ArrayList;

public class PlannerTests {

    private WorkoutPlan plan;

    @BeforeEach
    public void setup() {
        plan = new WorkoutPlan(100, 150, LocalDate.of(2026, 11, 21),
                LocalDate.of(2026,11,25), 7);
    }

    @Test
    public void testProgressionStepsEven() {
        assertArrayEquals(new double[] {100.0, 112.5, 125.0, 137.5, 150.0},
                Planner.calculateOneRepMaxes(plan));
    }
    @Test
    public void testFirstAndLastAreExact() {
        plan = new WorkoutPlan(101, 137, LocalDate.of(2026, 11, 21),
                LocalDate.of(2026, 11, 26), 7);
        double[] weights = Planner.calculateOneRepMaxes(plan);
        assertEquals(101.0, weights[0]);
        assertEquals(137.0, weights[weights.length - 1]);
    }
    @Test
    public void testRoundToStep() {
        assertEquals(187.5, Planner.roundToStep(187.3));
        assertEquals(185.0, Planner.roundToStep(186.2));
    }
    @Test
    public void testRestDays() {
        plan = new WorkoutPlan(100, 140, LocalDate.of(2026, 11, 21),
                LocalDate.of(2026, 11, 27), 2);
        boolean[] rest = Planner.markRestDays(plan);
        assertArrayEquals(new boolean[] {false, false, true, false, false, true, false}, rest);
        assertEquals(5, Planner.getNumSessions(rest));
    }
    @Test
    public void testBuildScheduleSkipsRest() {
        plan = new WorkoutPlan(100, 140, LocalDate.of(2026, 11, 21),
                LocalDate.of(2026, 11, 27), 2);
        Planner.buildSchedule(plan);
        ArrayList<WorkoutDay> schedule = plan.getSchedule();

        assertEquals(7, schedule.size());
        assertTrue(schedule.get(2).isRestDay());
        assertEquals(110.0, schedule.get(1).getDailyMax());
        assertEquals(120.0, schedule.get(3).getDailyMax());
        assertEquals(140.0, schedule.get(6).getDailyMax());
    }
    @Test
    public void testScheduleAcrossMonth() {
        plan = new WorkoutPlan(100, 150, LocalDate.of(2026, 11, 18),
                LocalDate.of(2026, 12, 15), 2);
        Planner.buildSchedule(plan);
        ArrayList<WorkoutDay> schedule = plan.getSchedule();
        assertEquals(28, schedule.size());
        assertEquals(150.0, schedule.get(27).getDailyMax());
    }
    @Test
    public void testDeloadWorksProperly() {
        plan = new WorkoutPlan(100, 150, LocalDate.of(2026, 11, 1),
                LocalDate.of(2026, 11, 28), 7);
        plan.setDeloadEnabled(true);
        Planner.buildSchedule(plan);
        ArrayList<WorkoutDay> s = plan.getSchedule();

        assertFalse(s.get(20).isDeload());
        assertTrue(s.get(21).isDeload());
        assertTrue(s.get(21).getDailyMax() < s.get(20).getDailyMax());
        assertEquals(150.0, s.get(27).getDailyMax());
    }
}
