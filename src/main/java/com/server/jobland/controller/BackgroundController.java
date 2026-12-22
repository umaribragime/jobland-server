package com.server.jobland.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.server.jobland.dto.BackgroundDto;
import com.server.jobland.entity.Background;
import com.server.jobland.service.BackgroundService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/background")
@PreAuthorize("isAuthenticated()")
public class BackgroundController {
    private final BackgroundService backgroundService;

    @PostMapping("/create")
    public ResponseEntity<Background> createBack(@Valid @RequestBody BackgroundDto.createBackground body) {

        Background result = backgroundService.createBack(body);
        return ResponseEntity.status(HttpStatus.CREATED).body(result);
    }

    @PostMapping("/update/{id}")
    public ResponseEntity<Background> updateBack(@PathVariable("id") String id,
            @Valid @RequestBody BackgroundDto.updateBackground body) {

        Background result = backgroundService.updateBack(id, body);
        return ResponseEntity.ok(result);
    }

    @GetMapping("/list")
    public ResponseEntity<Object> getMyBacks() {
        Object result = backgroundService.getMyBacks();
        return ResponseEntity.ok(result);
    }

    @PostMapping("/delete/{id}")
    public ResponseEntity<Object> deleteBack(@PathVariable("id") String id) {

        Object result = backgroundService.deleteBack(id);
        return ResponseEntity.ok(result);
    }

}
