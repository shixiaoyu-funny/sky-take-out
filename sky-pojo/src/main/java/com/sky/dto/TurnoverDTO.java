package com.sky.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDate;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class TurnoverDTO {
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private LocalDate date;

    private String totalAmount;
}
