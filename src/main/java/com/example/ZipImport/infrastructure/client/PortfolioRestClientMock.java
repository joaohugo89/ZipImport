package com.example.ZipImport.infrastructure.client;

import java.util.List;

import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Component;

import com.example.ZipImport.dto.ExperienceDTO;

@Profile("local")
@Component
public class PortfolioRestClientMock implements PortfolioRestClient {

    @Override
    public void send(List<ExperienceDTO> experiences) {
        System.out.println("🚀 MOCK Portfolio");
        experiences.forEach(e ->
            System.out.println("• " + e.role() + " @ " + e.company())
        );
    }
}