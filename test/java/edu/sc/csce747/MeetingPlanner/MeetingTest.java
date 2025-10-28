package edu.sc.csce747.MeetingPlanner;

import static org.junit.Assert.*;
import org.junit.Test;

public class MeetingTest {

@Test
public void testMeetingCreation() {
    Meeting m = new Meeting(5, 10, 14, 16, null, null,  "Project discussion");
    assertEquals("Project discussion", m.getTitle());
    assertEquals(14, m.getStartHour()); 
    assertEquals(16, m.getEndHour());
}

@Test
public void testMeetingDuration() {
    Meeting m = new Meeting(8, 12, 9, 11, "Morning sync");
    assertEquals(2, m.getDuration());
}

@Test
public void testMeetingAllDay() {
    Meeting m = new Meeting(12, 25, "Christmas");
    assertTrue(m.isAllDay());
}

@Test
public void testMeetingToString() {
    Meeting m = new Meeting(9, 1, 13, 14, "Lunch");
    String str = m.toString();
    assertTrue(str.contains("Lunch"));
    assertTrue(str.contains("13"));
}


}
