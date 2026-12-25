package ru.logos_it.OilSeller.domain.document;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class Document {

    private Long id;
    private String title;
    private String description;
    private Status status;
    private LocalDateTime date;
}
