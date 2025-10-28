package edu.sc.csce747.MeetingPlanner;

import static org.junit.Assert.*;
import org.junit.Test;

public class CalendarTest {

```
@Test
public void testAddMeeting_holiday() {
    Calendar calendar = new Calendar();
    try {
        Meeting midsommar = new Meeting(6, 26, "Midsommar");
        calendar.addMeeting(midsommar);
        Boolean added = calendar.isBusy(6, 26, 0, 23);
        assertTrue("Midsommar should be marked as busy on the calendar", added);
    } catch (TimeConflictException e) {
        fail("Should not throw exception: " + e.getMessage());
    }
}

@Test
public void testAddMeeting_conflict() {
    Calendar calendar = new Calendar();
    try {
        Meeting m1 = new Meeting(6, 26, 10, 12, "Morning meeting");
        calendar.addMeeting(m1);
        Meeting m2 = new Meeting(6, 26, 11, 13, "Overlap meeting");
        calendar.addMeeting(m2);
        fail("Should throw TimeConflictException for overlapping meeting");
    } catch (TimeConflictException e) {
        assertTrue(true);
    }
}
```

}
