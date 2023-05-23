package com.garden.junit5sample.basic.anno;


import lombok.extern.slf4j.Slf4j;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.Test;

@Slf4j
public class AfterAllAnno {

    @AfterAll
    static void done() {
        log.info("@AfterAll - executed after all test methods.");
    }

    @Test
    void test1() {
        log.info("executes test1 before @AfterAll");
    }

    @Test
    void test2() {
        log.info("executes test2 before @AfterAll");
    }

}
