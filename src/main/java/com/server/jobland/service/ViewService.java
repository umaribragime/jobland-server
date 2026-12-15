package com.server.jobland.service;

import org.springframework.stereotype.Service;

import com.server.jobland.repository.ViewRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class ViewService {
    private final ViewRepository viewRepository;

}
