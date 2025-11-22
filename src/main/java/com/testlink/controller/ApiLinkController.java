package com.testlink.controller;

import com.testlink.dto.CreateLinkRequest;
import com.testlink.dto.LinkResponse;
import com.testlink.model.Link;
import com.testlink.service.LinkerServices;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/links")
public class ApiLinkController {

    @Autowired
    private LinkerServices service;


    public ApiLinkController(LinkerServices service) {
        this.service = service;
    }


    @GetMapping
    public List<LinkResponse> list() {
        return service.listAll().stream().map(LinkResponse::from).collect(Collectors.toList());
    }

    @PostMapping
    public ResponseEntity<?> create(@Valid @RequestBody CreateLinkRequest req) {
        Link created = service.create(req.getTargetUrl(), req.getCode());
        return ResponseEntity.status(HttpStatus.CREATED).body(LinkResponse.from(created));
    }

    @GetMapping("/{code}")
    public ResponseEntity<?> get(@PathVariable String code) {
        Link l = service.getByCode(code);
        return ResponseEntity.ok(LinkResponse.from(l));
    }

    @DeleteMapping("/{code}")
    public ResponseEntity<Void> delete(@PathVariable String code) {
        service.deleteByCode(code);
        return ResponseEntity.noContent().build();
    }
}
