package com.garden.junit5sample.newfeature;


import lombok.extern.slf4j.Slf4j;
import org.junit.jupiter.api.DisplayName;

@Slf4j
public class RepeatedTest {

    @org.junit.jupiter.api.RepeatedTest(10)
    @DisplayName("重复测试")
    public void testWithRepeated() {
       log.info("testWithRepeated...");
    }

}
