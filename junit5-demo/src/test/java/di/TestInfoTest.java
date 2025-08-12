package di;

import org.junit.jupiter.api.*;
import org.junit.jupiter.api.TestInfo;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

class TestInfoTest {
    TestInfoTest(TestInfo testInfo) {
        assertEquals("TestInfoTest", testInfo.getDisplayName());
    }

    @BeforeEach
    void setUp(TestInfo testInfo) {
        String displayName = testInfo.getDisplayName();
        assertTrue(displayName.equals("display name of the method") ||
                displayName.equals("testGetNameOfTheMethod(TestInfo)") ||
                displayName.equals("testGetNameOfTheMethodWithDisplayNameAnnotation(TestInfo)"));
    }

    @Test
    void testGetNameOfTheMethod(TestInfo testInfo) {
        assertEquals("testGetNameOfTheMethod(TestInfo)",
                testInfo.getDisplayName());
        assertEquals(Optional.empty(), testInfo.getTestMethod());
        assertEquals(TestInfoTest.class, testInfo.getTestClass().get());
        assertEquals(0, testInfo.getTags().size());
    }

    @Test
    @DisplayName("display name of the method")
    void testGetNameOfTheMethodWithDisplayNameAnnotation(TestInfo testInfo) {
        assertEquals("display name of the method",
                testInfo.getDisplayName());
    }
}