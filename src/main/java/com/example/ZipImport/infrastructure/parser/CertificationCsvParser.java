package com.example.ZipImport.infrastructure.parser;

import java.io.Reader;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

import org.apache.commons.csv.CSVFormat;
import org.apache.commons.csv.CSVParser;
import org.apache.commons.csv.CSVRecord;
import org.springframework.stereotype.Component;

import com.example.ZipImport.dto.CertificationDTO;

@Component
public class CertificationCsvParser {
    
    public List<CertificationDTO> parse(Path csvPath) throws Exception {
        CSVFormat format = CSVFormat.DEFAULT.builder()
            .setHeader()
            .setSkipHeaderRecord(true)
            .setIgnoreHeaderCase(true)
            .setTrim(true)
            .build();

        try (
            Reader reader = Files.newBufferedReader(csvPath);
            CSVParser parser = CSVParser.parse(reader, format)
        ) {
            List<CertificationDTO> list = new ArrayList<>();
            
            for (CSVRecord record : parser) {
                list.add(new CertificationDTO(
                    record.get("Name"),
                    record.get("Url"),
                    record.get("Authority"),
                    record.get("Started On"),
                    record.get("Finished On"),
                    record.get("License Number")
                ));
            }
            return list;
        }
    }
}
