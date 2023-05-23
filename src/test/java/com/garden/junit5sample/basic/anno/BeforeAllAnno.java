package com.garden.junit5sample.basic.anno;


import lombok.extern.slf4j.Slf4j;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

@Slf4j
public class BeforeAllAnno {

    @BeforeAll
    static void setup() {
        log.info("@BeforeAll - executes once before all test methods in this class");
    }

    @Test
    void test1() {
        log.info("executes test1 after @BeforeAll");
    }

    @Test
    void test2() {
        log.info("executes test2 after @BeforeAll");
    }

}
