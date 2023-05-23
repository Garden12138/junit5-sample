package com.garden.junit5sample.basic.anno;


import lombok.extern.slf4j.Slf4j;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Test;

@Slf4j
public class AfterEachAnno {

    @AfterEach
    void tearDown() {
        log.info("@AfterEach - executed after each test method.");
    }

    @Test
    void test1() {
        log.info("executes test1 before @AfterEach");
    }

    @Test
    void test2() {
        log.info("executes test2 before @AfterEach");
    }

}
