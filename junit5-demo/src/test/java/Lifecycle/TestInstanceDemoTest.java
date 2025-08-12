package Lifecycle;

import com.github.SUT;
import org.junit.jupiter.api.*;

import static org.junit.jupiter.api.Assertions.*;

@TestInstance(TestInstance.Lifecycle.PER_CLASS)
class TestInstanceDemoTest {
    private SUT systemUnderTest;
    private int testInstanceCounter = 0;

    @BeforeAll
    void setUpClass() {
        // 注意：使用@TestInstance(Lifecycle.PER_CLASS)后，@BeforeAll方法不需要是static的
        systemUnderTest = new SUT("Shared SUT instance");
        testInstanceCounter++;
    }

    @AfterAll
    void tearDownClass() {
        // 注意：使用@TestInstance(Lifecycle.PER_CLASS)后，@AfterAll方法不需要是static的
        systemUnderTest.close();
    }

    @Test
    void testFirst() {
        assertNotNull(systemUnderTest);
        assertEquals("Shared SUT instance", systemUnderTest.getName());
        System.out.println("Test instance counter: " + testInstanceCounter);
    }

    @Test
    void testSecond() {
        assertNotNull(systemUnderTest);
        assertEquals("Shared SUT instance", systemUnderTest.getName());
        System.out.println("Test instance counter: " + testInstanceCounter);
    }
}