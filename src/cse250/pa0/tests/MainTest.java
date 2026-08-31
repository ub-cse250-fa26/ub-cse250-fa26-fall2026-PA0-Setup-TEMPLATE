package cse250.pa0.tests;

import cse250.pa0.Main;

import org.junit.Test;

import static org.junit.Assert.*;

public class MainTest {
    // To write a unit test in junit, we just need a void function that takes
    // no arguments annotated with @Test before the declaration.
    @Test
    public void basicTest() {
        // Call the function(s) we want to test and store the return values
        String actualUBIT = Main.getUBIT();
        String actualGITHUB = Main.getGITHUB();

        // Make some assertions about what the code did
        // NOTE: These are currently incorrect...you must fix these to match
        // the behavior described in the handout!

        // assertTrue will check that the expression evaluates to true
        // There is also an assertFalse method...(hint hint)
        // The first argument is optional and will be displayed if the assertion
        // fails...make sure to update that message to be consistent
        assertTrue("UBIT is empty", !actualUBIT.isEmpty());
        assertTrue("UBIT is empty", !actualGITHUB.isEmpty());

        // assertEquals will check to see if the expected result is equal to the
        // actual result. The second argument is the expected value, and the
        // third is the actual value.
        // The first argument is optional, and will be displayed if the assertion
        // fails.
        assertEquals("Incorrect UBIT", "fiadhoss", actualUBIT);
        assertEquals("Incorrect GITHUB", "dashbgw-debug", actualGITHUB);
    }
}
