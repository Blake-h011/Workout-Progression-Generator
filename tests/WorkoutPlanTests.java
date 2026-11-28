import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import java.time.LocalDate;

public class WorkoutPlanTests {
    private LocalDate start;
    private LocalDate end;

    @BeforeEach
    public void setup() {
        start = LocalDate.of(2026, 11, 28);
        end = LocalDate.of(2026, 12, 2);
    }

    @Test
    public void testConstructor() {
        WorkoutPlan p = new WorkoutPlan(200, 250, start, end, 2);
        assertEquals(200.0, p.getCurrentMax());
        assertEquals(250.0, p.getGoalMax());
        assertEquals(start, p.getStartDate());
        assertEquals(end, p.getEndDate());
        assertEquals(2, p.getMaxDays());
    }
    @Test
    public void testTotalDaysAcrossMonths() {
        WorkoutPlan p = new WorkoutPlan(200, 250, start, end, 2);
        assertEquals(5, p.getTotalDays());
    }
}
