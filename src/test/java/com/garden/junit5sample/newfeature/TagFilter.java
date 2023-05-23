package com.garden.junit5sample.newfeature;


import lombok.extern.slf4j.Slf4j;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

/**
 *
 * mvn clean test -Dgroups="dev,test"
 * mvn clean test -DexcludedGroups="prod"
 *
 */
@Slf4j
public class TagFilter {

    @Test
    @Tag("dev")
    void testWithDevTag() {
        log.info("welcome to dev tag test method :)");
    }

    @Test
    @Tag("test")
    void testWithTestTag() {
        log.info("welcome to test tag test method :)");
    }

    @Test
    @Tag("prod")
    public void testWithProdTag() {
        log.info("welcome to prod tag test method :)");
    }

}
