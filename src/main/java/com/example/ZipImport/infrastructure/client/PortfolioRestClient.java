package com.example.ZipImport.infrastructure.client;

import java.util.List;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;

import com.example.ZipImport.dto.ExperienceDTO;

@FeignClient(name = "portfolio", url = "${portfolio.service.url}")
public interface PortfolioRestClient {

    @PostMapping("/internal/profile/experiences")
    void send(List<ExperienceDTO> experiences);
}