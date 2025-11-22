package com.testlink.service;

import com.testlink.exception.ResourceNotFoundException;
import com.testlink.model.Link;
import com.testlink.repository.LinkRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.net.URI;
import java.net.URISyntaxException;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Random;

@Service
public class LinkerServices {

    @Autowired
    private final LinkRepository repo;
    private final Random random = new Random();

    public LinkerServices(LinkRepository repo) {

        this.repo = repo;
    }

    public List<Link> listAll() {
        return repo.findAll();
    }

    public Link getByCode(String code) {
        return repo.findByCode(code).orElseThrow(() -> new ResourceNotFoundException("Link not found"));
    }

    public Link create(String targetUrl, String customCode) {


        String code = customCode != null && !customCode.isBlank() ? customCode : generateCode(6);

        if (!code.matches("^[A-Za-z0-9]{6,8}$")) {
            throw new IllegalArgumentException("Code must match [A-Za-z0-9]{6,8}");
        }

        if (repo.existsByCode(code)) {
            throw new IllegalArgumentException("Code already exists");
        }

        Link link = new Link();
        link.setCode(code);
        link.setTargetUrl(targetUrl);
        return repo.save(link);
    }

    @Transactional
    public Link incrementAndGet(String code) {
        Link link = repo.findByCode(code).orElseThrow(() -> new ResourceNotFoundException("Not found"));
        link.setClicks(link.getClicks() + 1);
        link.setLastClicked(LocalDateTime.now());
        return repo.save(link);
    }

    public void deleteByCode(String code) {
        Link link = repo.findByCode(code).orElseThrow(() -> new ResourceNotFoundException("Not found"));
        repo.delete(link);
    }

    
    private String generateCode(int len) {
        String alphabet = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789";
        for (int attempt = 0; attempt < 10; attempt++) {
            StringBuilder sb = new StringBuilder(len);
            for (int i = 0; i < len; i++) {
                sb.append(alphabet.charAt(random.nextInt(alphabet.length())));
            }
            String cand = sb.toString();
            if (!repo.existsByCode(cand)) return cand;
        }
        throw new IllegalStateException("Unable to generate unique code");
    }
}
