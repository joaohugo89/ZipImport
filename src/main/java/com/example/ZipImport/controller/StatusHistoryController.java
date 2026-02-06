package com.example.ZipImport.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.ZipImport.application.service.StatusHistoryService;
import com.example.ZipImport.dto.StatusHistoryDTO;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/internal/linkedin/import")
@RequiredArgsConstructor
public class StatusHistoryController {

    private final StatusHistoryService service;

    @GetMapping("/history")
    public ResponseEntity<List<StatusHistoryDTO>> history() {
        return ResponseEntity.ok(service.getAll());
    }

    @GetMapping("/history/last")
    public ResponseEntity<StatusHistoryDTO> last() {
        return ResponseEntity.ok(service.getLast());
    }
}
