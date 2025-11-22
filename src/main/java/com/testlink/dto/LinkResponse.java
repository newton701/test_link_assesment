package com.testlink.dto;

import com.testlink.model.Link;

import java.time.LocalDateTime;

public class LinkResponse {
    private Long id;
    private String code;
    private String targetUrl;
    private int clicks;
    private LocalDateTime createdAt;
    private LocalDateTime lastClicked;

    public static LinkResponse from(Link l) {
        LinkResponse r = new LinkResponse();
        r.id = l.getId();
        r.code = l.getCode();
        r.targetUrl = l.getTargetUrl();
        r.clicks = l.getClicks();
        r.createdAt = l.getCreatedAt();
        r.lastClicked = l.getLastClicked();
        return r;
    }

    public Long getId() {
        return id;
    }
    public String getCode() {
        return code;
    }
    public String getTargetUrl() {
        return targetUrl;
    }
    public int getClicks() {
        return clicks;
    }
    public LocalDateTime getCreatedAt() {
        return createdAt;
    }
    public LocalDateTime getLastClicked() {
        return lastClicked;
    }
}
