package com.sky.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class OrderReportDTO {
    //日期
    private LocalDate date;

    //每日订单数
    private Integer orderCount;

    //有效订单数
    private Integer validOrderCount;

}
