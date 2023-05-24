package com.garden.junit5sample.newfeature;


import org.junit.jupiter.api.*;


import static org.junit.jupiter.api.Assertions.*;

public class ConstructInjection {

    @Test
    @DisplayName("test-first")
    @Tag("my-tag")
    void test1(TestInfo testInfo) {
        assertEquals("test-first", testInfo.getDisplayName());
        assertTrue(testInfo.getTags().contains("my-tag"));
    }

    @Test
    @DisplayName("test-second")
    @Tag("my-tag")
    void test2(TestReporter testReporter) {
        testReporter.publishEntry("a key", "a value");
    }

}
