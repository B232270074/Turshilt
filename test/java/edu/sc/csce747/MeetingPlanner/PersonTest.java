package edu.sc.csce747.MeetingPlanner;

import static org.junit.Assert.*;
import org.junit.Test;

public class PersonTest {


@Test
public void testPersonCreation() {
    Person p = new Person("Charlie");
    assertEquals("Charlie", p.getName());
}

@Test
public void testPersonAddMeeting() throws TimeConflictException {
    Person p = new Person("Dana");
    Calendar c = new Calendar();
    Meeting m = new Meeting(7, 5, 13, 14, "Lunch meeting");
    c.addMeeting(m);
    assertTrue(c.isBusy(7, 5, 13, 14));
}

@Test
public void testPersonEquals() {
    Person p1 = new Person("Eve");
    Person p2 = new Person("Eve");
    assertEquals(p1, p2);
}

@Test
public void testPersonNotEqual() {
    Person p1 = new Person("Eve");
    Person p2 = new Person("Adam");
    assertNotEquals(p1, p2);
}


}
