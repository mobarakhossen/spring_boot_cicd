package com.cicd.spring_boot_cicd.controller;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class HomeControllerTest {

    @Test
    void home_ReturnsStaticWelcomeMessage() {
        HomeController controller = new HomeController();
        String result = controller.home();
        assertEquals("Java Web Application",result);
    }
}
