package com.garden.junit5sample.servcie.impl;

import lombok.extern.slf4j.Slf4j;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import static org.junit.jupiter.api.Assertions.*;

@Slf4j
@SpringBootTest
class ServiceImplTest {

    @Autowired
    private ServiceImpl service;

    @BeforeEach
    void setUp() {
    }

    @AfterEach
    void tearDown() {
    }

    @Test
    void test1() {
        service.test();
    }

    /** 测试TagFilter，若需再mvn clean test 命中TagFilter的话 需要再main/java下创建类，然后以该类创建测试类  **/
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