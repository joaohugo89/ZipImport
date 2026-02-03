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

import com.example.ZipImport.dto.ExperienceDTO;

@Component
public class ExperienceCsvParser {

    public List<ExperienceDTO> parse(Path csvPath) throws Exception {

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
            List<ExperienceDTO> list = new ArrayList<>();

            for (CSVRecord record : parser) {
                list.add(new ExperienceDTO(
                    record.get("Company Name"),
                    record.get("Title"),
                    record.get("Description"),
                    record.get("Started On"),
                    record.get("Finished On")
                ));
            }
            return list;
        }
    }
}
