import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import java.time.LocalDate;

public class WorkoutDayTests {
    private WorkoutDay workout;
    private WorkoutDay rest;

    @BeforeEach
    public void setup() {
        LocalDate date = LocalDate.of(2026, 11, 18);
        workout = new WorkoutDay(112.5, false, date);
        rest = new WorkoutDay(0.0, true, date);
    }

    @Test
    public void testWorkoutDayValue() {
        assertFalse(workout.isRestDay());
        assertEquals(112.5, workout.getDailyMax());
        assertEquals(LocalDate.of(2026, 11, 18), workout.getDate());
    }
    @Test
    public void testToString() {
        assertTrue(workout.toString().contains("112.5"));
        assertTrue(rest.toString().contains("Rest"));
        assertFalse(rest.toString().contains("Workout"));
    }
}
