package com.eventsphere.gateway;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.web.context.reactive.ReactiveWebApplicationContext;
import org.springframework.context.ApplicationContext;

import static org.junit.jupiter.api.Assertions.assertInstanceOf;

@SpringBootTest
class ApiGatewayApplicationTest {

    @Test
    void contextLoads(ApplicationContext context) {
        assertInstanceOf(ReactiveWebApplicationContext.class, context);
    }
}
