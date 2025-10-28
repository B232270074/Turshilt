package edu.sc.csce747.MeetingPlanner;

import static org.junit.Assert.*;
import org.junit.Test;

public class RoomTest {

    @Test
    public void testRoomCreation() {
        Room room = new Room("A101");
        assertEquals("A101", room.getID());
        assertNotNull("Room should have a calendar", room);
    }

    @Test
    public void testRoomID() {
        Room room = new Room("B202");
        assertEquals("B202", room.getID());
        
        Room room2 = new Room("C303");
        assertEquals("C303", room2.getID());
    }

    @Test
    public void testRoomDefaultConstructor() {
        Room room = new Room();
        assertEquals("", room.getID());
    }

    @Test
    public void testRoomAddMeeting() throws TimeConflictException {
        Room room = new Room("D404");
        Meeting m = new Meeting(4, 20, 9, 10, "Morning class");
        
        // Should not throw exception
        room.addMeeting(m);
        
        // Verify meeting was added
        assertTrue("Room should be busy during meeting", 
                   room.isBusy(4, 20, 9, 10));
    }

    @Test
    public void testRoomMeetingConflict() {
        Room room = new Room("E505");
        try {
            Meeting m1 = new Meeting(5, 15, 10, 12, "First meeting");
            room.addMeeting(m1);
            
            // This should conflict
            Meeting m2 = new Meeting(5, 15, 11, 13, "Conflicting meeting");
            room.addMeeting(m2);
            
            fail("Should throw TimeConflictException");
        } catch (TimeConflictException e) {
            // Expected - verify error message contains room ID
            assertTrue("Error should mention room ID", 
                       e.getMessage().contains("E505"));
        }
    }

    @Test
    public void testRoomIsBusy() throws TimeConflictException {
        Room room = new Room("F606");
        Meeting m = new Meeting(4, 20, 9, 10, "Morning class");
        room.addMeeting(m);
        
        // Should be busy during meeting time
        assertTrue("Room should be busy during meeting", 
                   room.isBusy(4, 20, 9, 10));
        
        // Should be free at different time
        assertFalse("Room should be free at different time", 
                    room.isBusy(4, 20, 14, 15));
    }

    @Test
    public void testRoomGetMeeting() throws TimeConflictException {
        Room room = new Room("G707");
        Meeting m = new Meeting(6, 10, 13, 14, "Afternoon session");
        room.addMeeting(m);
        
        // Get the meeting (assuming index 0)
        Meeting retrieved = room.getMeeting(6, 10, 0);
        assertNotNull("Should retrieve meeting", retrieved);
        assertEquals("Afternoon session", retrieved.getDescription());
    }

    @Test
    public void testRoomRemoveMeeting() throws TimeConflictException {
        Room room = new Room("H808");
        Meeting m = new Meeting(7, 15, 10, 11, "Team standup");
        room.addMeeting(m);
        
        // Verify meeting exists
        assertTrue("Room should be busy", room.isBusy(7, 15, 10, 11));
        
        // Remove meeting
        room.removeMeeting(7, 15, 0);
        
        // Verify meeting was removed
        assertFalse("Room should be free after removal", 
                    room.isBusy(7, 15, 10, 11));
    }

    @Test
    public void testRoomPrintAgenda() throws TimeConflictException {
        Room room = new Room("I909");
        Meeting m1 = new Meeting(8, 5, 9, 10, "Morning meeting");
        Meeting m2 = new Meeting(8, 5, 14, 15, "Afternoon meeting");
        room.addMeeting(m1);
        room.addMeeting(m2);
        
        // Test monthly agenda
        String monthlyAgenda = room.printAgenda(8);
        assertNotNull("Should return agenda", monthlyAgenda);
        
        // Test daily agenda
        String dailyAgenda = room.printAgenda(8, 5);
        assertNotNull("Should return daily agenda", dailyAgenda);
        assertTrue("Should contain morning meeting", 
                   dailyAgenda.contains("Morning meeting"));
        assertTrue("Should contain afternoon meeting", 
                   dailyAgenda.contains("Afternoon meeting"));
    }
}