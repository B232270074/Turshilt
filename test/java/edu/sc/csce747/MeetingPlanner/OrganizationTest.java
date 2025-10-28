package edu.sc.csce747.MeetingPlanner;

import static org.junit.Assert.*;
import org.junit.Test;

public class OrganizationTest {

    @Test
    public void testAddEmployee() {
        Organization org = new Organization();
        Person alice = new Person("Alice");
        
        // Get initial employee count
        int initialSize = org.getEmployees().size();
        
        // Add new employee
        org.getEmployees().add(alice);
        
        // Verify employee was added
        assertTrue("Alice should be in employees list", 
                   org.getEmployees().contains(alice));
        assertEquals("Employee count should increase by 1", 
                     initialSize + 1, org.getEmployees().size());
    }

    @Test
    public void testRemoveEmployee() {
        Organization org = new Organization();
        Person bob = new Person("Bob");
        
        // Add employee
        org.getEmployees().add(bob);
        assertTrue("Bob should be in employees list", 
                   org.getEmployees().contains(bob));
        
        // Remove employee
        org.getEmployees().remove(bob);
        
        // Verify employee was removed
        assertFalse("Bob should not be in employees list", 
                    org.getEmployees().contains(bob));
    }

    @Test
    public void testGetEmployee() throws Exception {
        Organization org = new Organization();
        
        // Test retrieving an existing employee
        Person greg = org.getEmployee("Greg Gay");
        assertNotNull("Should find Greg Gay", greg);
        assertEquals("Greg Gay", greg.getName());
        
        // Test retrieving another employee
        Person manton = org.getEmployee("Manton Matthews");
        assertNotNull("Should find Manton Matthews", manton);
        assertEquals("Manton Matthews", manton.getName());
    }

    @Test(expected = Exception.class)
    public void testGetEmployee_notFound() throws Exception {
        Organization org = new Organization();
        
        // Should throw exception for non-existent employee
        org.getEmployee("Nonexistent Person");
    }

    @Test
    public void testGetRoom() throws Exception {
        Organization org = new Organization();
        
        // Test retrieving an existing room
        Room room = org.getRoom("2A01");
        assertNotNull("Should find room 2A01", room);
        assertEquals("2A01", room.getID());
    }

    @Test(expected = Exception.class)
    public void testGetRoom_notFound() throws Exception {
        Organization org = new Organization();
        
        // Should throw exception for non-existent room
        org.getRoom("9Z99");
    }

    @Test
    public void testDefaultEmployees() {
        Organization org = new Organization();
        
        // Verify default employees are loaded
        assertEquals("Should have 5 default employees", 
                     5, org.getEmployees().size());
        
        // Verify specific employees exist
        boolean hasGreg = false;
        for (Person p : org.getEmployees()) {
            if (p.getName().equals("Greg Gay")) {
                hasGreg = true;
                break;
            }
        }
        assertTrue("Should contain Greg Gay", hasGreg);
    }

    @Test
    public void testDefaultRooms() {
        Organization org = new Organization();
        
        // Verify default rooms are loaded
        assertEquals("Should have 5 default rooms", 
                     5, org.getRooms().size());
        
        // Verify specific room exists
        boolean hasRoom2A01 = false;
        for (Room r : org.getRooms()) {
            if (r.getID().equals("2A01")) {
                hasRoom2A01 = true;
                break;
            }
        }
        assertTrue("Should contain room 2A01", hasRoom2A01);
    }

    @Test
    public void testScheduleMeeting() throws TimeConflictException {
        Organization org = new Organization();
        
        // Get a person and schedule a meeting on their calendar
        Person person = org.getEmployees().get(0);
        Calendar c = person.getCalendar();
        
        Meeting m = new Meeting(9, 20, 15, 16, "Research update");
        c.addMeeting(m);
        
        // Verify meeting was added
        assertTrue("Calendar should be busy during meeting time", 
                   c.isBusy(9, 20, 15, 16));
    }
}