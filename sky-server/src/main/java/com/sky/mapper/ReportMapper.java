package com.sky.mapper;

import com.sky.dto.DataOverViewQueryDTO;
import com.sky.dto.OrderReportDTO;
import com.sky.dto.TurnoverDTO;
import com.sky.dto.UserCountDTO;
import com.sky.vo.TurnoverReportVO;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;
import java.util.Map;

@Mapper
public interface ReportMapper {
    /**
     * 查询销量排名top10
     * @param queryDTO
     * @return
     */
    List<Map<String, Object>> getSalesTop10(DataOverViewQueryDTO queryDTO);

    /**
     * 用户统计接口
     * @param queryDTO
     * @return
     */
    List<UserCountDTO> userStatistics(DataOverViewQueryDTO queryDTO);

    List<TurnoverDTO> turnoverStatistics(DataOverViewQueryDTO queryDTO);

    List<OrderReportDTO> ordersStatistics(DataOverViewQueryDTO queryDTO);
}
