package com.garden.junit5sample.newfeature;


import com.garden.junit5sample.entity.Person;
import lombok.extern.slf4j.Slf4j;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.TestFactory;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.assertTrue;

@Slf4j
public class DynamicTest {

    @TestFactory
    @DisplayName("动态测试")
    Stream<org.junit.jupiter.api.DynamicTest> dynamicTests() {
        List<Person> persons = new ArrayList<>();
        persons.add(new Person("Garden", 18));
        persons.add(new Person("Zjd", 19));
        return persons.stream()
                .map(person -> org.junit.jupiter.api.DynamicTest.dynamicTest(person.getName() + "-test", () -> assertTrue(person.getName().contains("Garden"))));
    }

}
