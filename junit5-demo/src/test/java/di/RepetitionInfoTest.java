package di;

import org.junit.jupiter.api.*;
import org.junit.jupiter.api.TestInfo;

import static org.junit.jupiter.api.Assertions.assertEquals;

// 可用于稳定性和性能测试
class RepetitionInfoTest {
    @BeforeEach
    void setUp(TestInfo testInfo, RepetitionInfo repetitionInfo) {
        if (testInfo.getDisplayName().equals("repeated test title")) {
            assertEquals(1, repetitionInfo.getCurrentRepetition());
            assertEquals(3, repetitionInfo.getTotalRepetitions());
        }
    }

    @RepeatedTest(3)
    void testRepeatedTest(RepetitionInfo repetitionInfo) {
        System.out.println("Current repetition: " + repetitionInfo.getCurrentRepetition());
        System.out.println("Total repetitions: " + repetitionInfo.getTotalRepetitions());
        assertEquals(3, repetitionInfo.getTotalRepetitions());
    }

    @RepeatedTest(value = 3, name = "{displayName} {currentRepetition}/{totalRepetitions}")
    @DisplayName("repeated test title")
    void testRepeatedTestWithTitle(TestInfo testInfo, RepetitionInfo repetitionInfo) {
        assertEquals(3, repetitionInfo.getTotalRepetitions());
        System.out.println("Executing " + testInfo.getDisplayName());
    }
}