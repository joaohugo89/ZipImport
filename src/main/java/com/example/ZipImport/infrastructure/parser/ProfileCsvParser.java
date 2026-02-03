package com.example.ZipImport.infrastructure.parser;

import java.io.Reader;
import java.nio.file.Files;
import java.nio.file.Path;

import org.apache.commons.csv.CSVFormat;
import org.apache.commons.csv.CSVParser;
import org.springframework.stereotype.Component;
import com.example.ZipImport.dto.ProfileDTO;

@Component
public class ProfileCsvParser {

    public ProfileDTO parse(Path csvPath) throws Exception {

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
            var record = parser.getRecords().get(0);

            return new ProfileDTO(
                record.get("First Name"),
                record.get("Last Name"),
                record.get("Maiden Name"),
                record.get("Address"),
                record.get("Birth Date"),
                record.get("Headline"),
                record.get("Summary"),
                record.get("Industry"),
                record.get("Zip Code"),
                record.get("Geo Location"),
                record.get("Twitter Handles"),
                record.get("Websites"),
                record.get("Instant Messengers")
            );
        }
    }
}
