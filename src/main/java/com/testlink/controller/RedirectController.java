package com.testlink.controller;

import com.testlink.model.Link;
import com.testlink.service.LinkerServices;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import java.io.IOException;

@Controller
public class RedirectController {

    private final LinkerServices service;

    public RedirectController(LinkerServices service) {
        this.service = service;
    }

    @GetMapping("/{code}")
    public void redirect(@PathVariable String code, HttpServletResponse response) throws IOException {
        Link l = service.incrementAndGet(code);
        response.setStatus(HttpStatus.FOUND.value());
        response.setHeader("Location", l.getTargetUrl());
    }
}