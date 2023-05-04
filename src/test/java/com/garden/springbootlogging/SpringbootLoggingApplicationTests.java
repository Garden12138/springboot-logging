package com.garden.springbootlogging;


import lombok.extern.slf4j.Slf4j;
import org.junit.jupiter.api.Test;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.test.context.SpringBootTest;

@Slf4j
@SpringBootTest
class SpringbootLoggingApplicationTests {

    private static Logger logger = LoggerFactory.getLogger(SpringbootLoggingApplicationTests.class);

    @Test
    void loggerTest() {
        logger.info("loggerTest => logback testing");
    }

    @Test
    void lombokTest() {
        logger.info("lombokTest => logback testing");
    }

}
