package com.sky.controller.admin;

import com.sky.dto.DataOverViewQueryDTO;
import com.sky.result.Result;
import com.sky.service.ReportService;
import com.sky.vo.OrderReportVO;
import com.sky.vo.SalesTop10ReportVO;
import com.sky.vo.TurnoverReportVO;
import com.sky.vo.UserReportVO;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.servlet.http.HttpServletResponse;

@RestController
@RequestMapping("/admin/report")
public class ReportController {
    @Autowired
    private ReportService reportService;

    /**
     * 查询销量排名top10
     * @param queryDTO
     * @return
     */
    @GetMapping("/top10")
    @ApiOperation("查询销量排名top10")
    public Result top10(DataOverViewQueryDTO queryDTO){
        SalesTop10ReportVO salesTop10 = reportService.getSalesTop10(queryDTO);
        return Result.success(salesTop10);
    }

    /**
     * 用户统计接口
     * @param queryDTO
     * @return
     */
    @GetMapping("/userStatistics")
    @ApiOperation("用户统计")
    public Result userStatistics(DataOverViewQueryDTO queryDTO){
        UserReportVO userReportVO=reportService.userStatistics(queryDTO);
        return Result.success(userReportVO);
    }

    /**
     * 营业额统计
     * @param queryDTO
     * @return
     */
    @GetMapping("/turnoverStatistics")
    @ApiOperation("营业额统计")
    public Result turnoverStatistics(DataOverViewQueryDTO queryDTO){
        TurnoverReportVO turnoverStatistics =reportService.turnoverStatistics(queryDTO);
        return Result.success(turnoverStatistics);
    }

    /**
     * 订单统计
     * @param queryDTO
     * @return
     */
    @GetMapping("/ordersStatistics")
    @ApiOperation("订单统计")
    public Result ordersStatistics(DataOverViewQueryDTO queryDTO){
        OrderReportVO orderReportVO=reportService.ordersStatistics(queryDTO);
        return Result.success(orderReportVO);
    }

    /**
     * 导出报表数据
     * @param response
     * @return
     */
    @GetMapping("export")
    @ApiOperation("导出报表数据")
    public Result export(HttpServletResponse response){
        reportService.export(response);
        return Result.success();
    }
}
