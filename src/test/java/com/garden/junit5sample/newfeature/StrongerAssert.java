package com.garden.junit5sample.newfeature;

import com.garden.junit5sample.entity.Person;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.time.Duration;


public class StrongerAssert {

    @Test
    @DisplayName("分组断言测试")
    void testWithGroupedAssertion() {
        Person person = new Person("Garden", 18);
        Assertions.assertAll("person",
                () -> Assertions.assertEquals("Garden", person.getName()),
                () -> Assertions.assertEquals(18, person.getAge())
        );
    }

    @Test
    @DisplayName("异常断言测试")
    void testWithExceptionAssertion() {
        Throwable exception = Assertions.assertThrows(IllegalArgumentException.class, () -> {
            throw new IllegalArgumentException("a message");
        });
        Assertions.assertEquals("a message", exception.getMessage());
    }

    @Test
    @DisplayName("超时断言测试")
    public void testWithTimeoutAssertion() {
        Assertions.assertTimeout(Duration.ofMillis(100), () -> Thread.sleep(105));
    }

}
