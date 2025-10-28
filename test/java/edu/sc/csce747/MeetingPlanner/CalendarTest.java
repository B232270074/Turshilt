package edu.sc.csce747.MeetingPlanner;

import static org.junit.Assert.*;
import org.junit.Test;

public class CalendarTest {

    @Test
    public void testAddMeeting_holiday() {
        Calendar calendar = new Calendar();
        try {
            // Holiday constructor: Meeting(month, day, description)
            Meeting midsommar = new Meeting(6, 26, "Midsommar");
            calendar.addMeeting(midsommar);
            
            // For a holiday (all-day event), check if the entire day is busy
            // Check a specific time slot during that day
            Boolean added = calendar.isBusy(6, 26, 10, 11);
            assertTrue("Midsommar should be marked as busy", added);
        } catch (TimeConflictException e) {
            fail("Should not throw exception: " + e.getMessage());
        }
    }

    @Test
    public void testAddMeeting_conflict() {
        Calendar calendar = new Calendar();
        try {
            // Meeting constructor: Meeting(month, day, startHour, endHour, description)
            Meeting m1 = new Meeting(6, 26, 10, 12,null,null, "Morning meeting");
            calendar.addMeeting(m1);
            
            // This meeting overlaps: 11-13 conflicts with 10-12
            Meeting m2 = new Meeting(6, 26, 11, 13,null, null, "Overlap meeting");
            calendar.addMeeting(m2);
            
            fail("Should throw TimeConflictException");
        } catch (TimeConflictException e) {
            // Expected exception - test passes
            assertNotNull("Exception should be thrown", e);
        }
    }

    @Test
    public void testAddMeeting_noConflict() {
        Calendar calendar = new Calendar();
        try {
            Meeting m1 = new Meeting(7, 10, 8, 9,  "Quick meeting");
            Meeting m2 = new Meeting(7, 10, 9, 10, "Next meeting");
            
            calendar.addMeeting(m1);
            calendar.addMeeting(m2);
            
            // Both meetings should be added successfully
            assertTrue("First meeting should be busy", calendar.isBusy(7, 10, 8, 9));
            assertTrue("Second meeting should be busy", calendar.isBusy(7, 10, 9, 10));
        } catch (TimeConflictException e) {
            fail("Should not conflict - adjacent meetings are allowed: " + e.getMessage());
        }
    }

    @Test
    public void testIsFree() throws TimeConflictException {
        Calendar calendar = new Calendar();
        Meeting m = new Meeting(8, 5, 14, 15, "Client call");
        calendar.addMeeting(m);
        
        // Time slot with meeting should NOT be free
        assertFalse("Should be busy during meeting time", calendar.isFree(8, 5, 14, 15));
        
        // Time slot without meeting should be free
        assertTrue("Should be free at different time", calendar.isFree(8, 5, 16, 17));
    }
}