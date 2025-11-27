package com.axlab.airxelerateflight;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.context.ApplicationContext;

import java.util.Date;

import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest
class AirxelerateFlightApplicationTests {

    @Autowired
    private ApplicationContext applicationContext;
    @Test
    void contextLoads() {
        assertThat(applicationContext).isNotNull();
        assertThat(new Date(applicationContext.getStartupDate())).isNotNull();
    }
}
