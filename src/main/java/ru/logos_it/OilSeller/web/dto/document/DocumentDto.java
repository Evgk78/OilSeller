package ru.logos_it.OilSeller.web.dto.document;

import com.fasterxml.jackson.annotation.JsonFormat;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import org.hibernate.validator.constraints.Length;
import org.springframework.format.annotation.DateTimeFormat;
import ru.logos_it.OilSeller.domain.document.Status;
import ru.logos_it.OilSeller.web.dto.validation.OnCreate;
import ru.logos_it.OilSeller.web.dto.validation.OnUpdate;

import java.time.LocalDateTime;

@Data
public class DocumentDto {

    @NotNull(message = "Id must be not null!", groups = OnUpdate.class)
    private Long id;

    @NotNull(message = "Title must be not null!", groups = {OnUpdate.class, OnCreate.class})
    @Length(max = 255, message = "Title length must be smaller than 255 symbol.")
    private String title;

    @Length(max = 255, message = "Description length must be smaller than 255 symbol.")
    private String description;

    private Status status;

    @DateTimeFormat(iso = DateTimeFormat.ISO.TIME)
    @JsonFormat(pattern = "yyyy-MM-DD HH:mm")
    private LocalDateTime date;

}
