package com.garden.junit5sample.basic.anno;


import lombok.extern.slf4j.Slf4j;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

@Slf4j
public class DisabledAnno {

    @Test
    @Disabled
    void testWithDisabled() {
        log.info("Not implemented yet");
    }

    @Test
    void testWithAbled() {
        log.info("Implemented");
    }

}
