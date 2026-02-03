package com.example.ZipImport.controller;

import java.util.List;

import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import com.example.ZipImport.application.service.LinkedinZipImportService;
import com.example.ZipImport.application.service.ZipInspectorService;
import com.example.ZipImport.dto.ImportResultDTO;
import com.example.ZipImport.dto.ZipEntryDTO;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/internal/linkedin")
@RequiredArgsConstructor
public class LinkedinImportController {

    private final LinkedinZipImportService service;

    @PostMapping(
        value = "/import",
        consumes = MediaType.MULTIPART_FORM_DATA_VALUE
    )
    public ResponseEntity<ImportResultDTO> importZip(
            @RequestParam("file") MultipartFile file
    ) {
        return ResponseEntity.ok(service.importZip(file));
    }

        private final ZipInspectorService zipInspectorService;

    @PostMapping(
        value = "/zip/entries",
        consumes = MediaType.MULTIPART_FORM_DATA_VALUE
    )
    public ResponseEntity<List<ZipEntryDTO>> listZipEntries(
            @RequestParam("file") MultipartFile file
    ) {
        return ResponseEntity.ok(zipInspectorService.listEntries(file));
    }
}
