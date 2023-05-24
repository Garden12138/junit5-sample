package com.garden.junit5sample.newfeature;


import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.MethodSource;
import org.junit.jupiter.params.provider.ValueSource;

import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

@DisplayName("参数化测试")
public class ParamTest {

    @ParameterizedTest
    @ValueSource(strings = {"p1", "p2", "p3"})
    @DisplayName("值入参")
    public void testWithValueSource(String v) {
        assertTrue("p1".equals(v));
    }

    @ParameterizedTest
    @MethodSource("singleParam")
    @DisplayName("方法入参（单个参数）")
    public void testWithSingleParamMethodSource(String v) {
        assertTrue("apple".equals(v));
    }
    private static Stream<String> singleParam() {
        return Stream.of("apple", "banana");
    }


    @ParameterizedTest
    @MethodSource("manyParam")
    @DisplayName("方法入参（多个参数）")
    public void testWithManyParamMethodSource(String k, String v) {
        assertTrue("apple".equals(k) && "banana".equals(v));
    }
    private static Stream<Arguments> manyParam() {
        return Stream.of(
                Arguments.of("apple", "banana")
        );
    }

    @ParameterizedTest
    @CsvSource({"Garden,18", "Zjd,24"})
    @DisplayName("csv入参")
    public void testWithCsvSource(String name, Integer age) {
        assertNotNull(name);
        assertTrue(age > 18);
    }

}
