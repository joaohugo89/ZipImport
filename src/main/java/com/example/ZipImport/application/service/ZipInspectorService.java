package com.example.ZipImport.application.service;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.zip.ZipEntry;
import java.util.zip.ZipInputStream;

import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.example.ZipImport.dto.ZipEntryDTO;

@Service
public class ZipInspectorService {

    public List<ZipEntryDTO> listEntries(MultipartFile file) {

        List<ZipEntryDTO> entries = new ArrayList<>();

        try (ZipInputStream zis = new ZipInputStream(file.getInputStream())) {

            ZipEntry entry;

            while ((entry = zis.getNextEntry()) != null) {
                entries.add(new ZipEntryDTO(
                    entry.getName(),
                    entry.getSize(),
                    entry.isDirectory()
                ));
            }

        } catch (IOException e) {
            throw new RuntimeException("Failed to read zip file", e);
        }

        return entries;
    }
}
