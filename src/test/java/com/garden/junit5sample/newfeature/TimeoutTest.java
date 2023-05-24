package com.garden.junit5sample.newfeature;


import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Timeout;

import java.util.concurrent.TimeUnit;


public class TimeoutTest {

    @Test
    @Timeout(value = 1000, unit = TimeUnit.MILLISECONDS)
    void testWithFailsIfExecutionTimeExceeds1000Milliseconds() {
        try {
            Thread.sleep(900);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
        //或使用超时断言方式：Assertions.assertTimeout(Duration.ofMillis(1000), () -> Thread.sleep(1500));
    }

}
