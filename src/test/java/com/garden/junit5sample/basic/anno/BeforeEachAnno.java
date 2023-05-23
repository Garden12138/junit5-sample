package com.garden.junit5sample.basic.anno;

import lombok.extern.slf4j.Slf4j;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

@Slf4j
public class BeforeEachAnno {

    @BeforeEach
    void init() {
        log.info("@BeforeEach - executes before each test method in this class");
    }

    @Test
    void test1() {
        log.info("executes test1 after @BeforeEach");
    }

    @Test
    void test2() {
        log.info("executes test2 after @BeforeEach");
    }

}
