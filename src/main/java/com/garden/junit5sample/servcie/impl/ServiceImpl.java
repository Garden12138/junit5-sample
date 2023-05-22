package com.garden.junit5sample.servcie.impl;

import com.garden.junit5sample.servcie.Service;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@org.springframework.stereotype.Service
public class ServiceImpl implements Service {

    @Override
    public void test() {
        log.info("service testing...");
    }

}