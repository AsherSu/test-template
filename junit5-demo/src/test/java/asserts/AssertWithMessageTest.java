package asserts;

import com.github.SUT;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class AssertWithMessageTest {
    private SUT systemUnderTest = new SUT("Our system under test");

    @Test
    @DisplayName("SUT should be under current verification")
    void testSystemUnderVerification() {
        systemUnderTest.verify();
        assertTrue(systemUnderTest.isVerified(), 
            () -> "System should be under verification");
    }

    @Test
    @DisplayName("SUT should not be under current verification")
    void testSystemNotUnderVerification() {
        assertFalse(systemUnderTest.isVerified(), 
            () -> "System should not be under verification.");
    }

    @Test
    @DisplayName("SUT should have no current job")
    void testNoJob() {
        assertNull(systemUnderTest.getCurrentJob(), 
            () -> "There should be no current job");
    }
}