package com.sky.service;

import com.sky.dto.DataOverViewQueryDTO;
import com.sky.vo.OrderReportVO;
import com.sky.vo.SalesTop10ReportVO;
import com.sky.vo.TurnoverReportVO;
import com.sky.vo.UserReportVO;

import javax.servlet.http.HttpServletResponse;

public interface ReportService {
    /**
     * 查询销量排名top10
     * @param queryDTO
     * @return
     */
    SalesTop10ReportVO getSalesTop10(DataOverViewQueryDTO queryDTO);

    /**
     * 用户统计接口
     * @param queryDTO
     * @return
     */
    UserReportVO userStatistics(DataOverViewQueryDTO queryDTO);

    /**
     * 营业额统计接口
     * @param queryDTO
     * @return
     */
    TurnoverReportVO turnoverStatistics(DataOverViewQueryDTO queryDTO);

    /**
     * 订单数据接口
     * @param queryDTO
     * @return
     */
    OrderReportVO ordersStatistics(DataOverViewQueryDTO queryDTO);

    /**
     * 导出报表数据
     * @param response
     */
    void export(HttpServletResponse response);
}
