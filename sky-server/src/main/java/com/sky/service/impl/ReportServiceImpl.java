package com.sky.service.impl;

import com.sky.dto.DataOverViewQueryDTO;
import com.sky.dto.OrderReportDTO;
import com.sky.dto.TurnoverDTO;
import com.sky.dto.UserCountDTO;
import com.sky.mapper.ReportMapper;
import com.sky.service.ReportService;
import com.sky.service.WorkspaceService;
import com.sky.vo.*;
import lombok.extern.slf4j.Slf4j;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import javax.servlet.ServletOutputStream;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.InputStream;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import java.util.stream.Collectors;

@Service
@Slf4j
public class ReportServiceImpl implements ReportService {
    @Autowired
    private ReportMapper reportMapper;
    @Autowired
    private WorkspaceService workspaceService;

    /**
     * 查询销量排名top10
     *
     * @param queryDTO
     * @return
     */
    @Override
    public SalesTop10ReportVO getSalesTop10(DataOverViewQueryDTO queryDTO) {
        LocalDate newEnd = queryDTO.getEnd().plusDays(1);
        queryDTO.setEnd(newEnd);
        List<Map<String, Object>> top10 = reportMapper.getSalesTop10(queryDTO);
        log.info("查询时间：{}", queryDTO);
        if (top10 == null) {
            log.info("没有查询到数据");
            return null;
        }
        List<Object> nameList = top10.stream().map(data -> data.get("name")).collect(Collectors.toList());
        List<Object> numberList = top10.stream().map(data -> data.get("number")).collect(Collectors.toList());

        String nameListStr = nameList.toString().replace("[", "").replace("]", "");
        String numberListStr = numberList.toString().replace("[", "").replace("]", "");
        SalesTop10ReportVO salesTop10ReportVO = new SalesTop10ReportVO(nameListStr, numberListStr);
        log.info("查询结果：{}", salesTop10ReportVO);
        return salesTop10ReportVO;

    }

    /**
     * 用户统计接口
     *
     * @param queryDTO
     * @return
     */
    @Override
    public UserReportVO userStatistics(DataOverViewQueryDTO queryDTO) {
        LocalDate newEnd = queryDTO.getEnd().plusDays(1);
        queryDTO.setEnd(newEnd);
        List<UserCountDTO> userCountDTOS = reportMapper.userStatistics(queryDTO);
        if (userCountDTOS == null) {
            log.info("没有查询到数据");
            return null;
        }
        List<LocalDate> dateList = userCountDTOS.stream().map(UserCountDTO::getDate).collect(Collectors.toList());
        List<Long> totalUserList = userCountDTOS.stream().map(UserCountDTO::getTotalUsers).collect(Collectors.toList());
        List<Long> newUserList = userCountDTOS.stream().map(UserCountDTO::getNewUsers).collect(Collectors.toList());

        String dateListStr = dateList.toString().replace("[", "").replace("]", "");
        String totalUserListStr = totalUserList.toString().replace("[", "").replace("]", "");
        String newUserListStr = newUserList.toString().replace("[", "").replace("]", "");
        UserReportVO userReportVO = new UserReportVO(dateListStr, totalUserListStr, newUserListStr);
        log.info("查询结果：{}", userReportVO);
        return userReportVO;
    }

    /**
     * 营业额统计接口
     *
     * @param queryDTO
     * @return
     */
    @Override
    public TurnoverReportVO turnoverStatistics(DataOverViewQueryDTO queryDTO) {
        LocalDate newEnd = queryDTO.getEnd().plusDays(1);
        queryDTO.setEnd(newEnd);
        List<TurnoverDTO> turnoverDTOS = reportMapper.turnoverStatistics(queryDTO);
        if (turnoverDTOS == null) {
            log.info("没有查询到数据");
            return null;
        }
        List<LocalDate> dateList = turnoverDTOS.stream().map(TurnoverDTO::getDate).collect(Collectors.toList());
        List<String> totalAmountList = turnoverDTOS.stream().map(TurnoverDTO::getTotalAmount).collect(Collectors.toList());

        String dateListStr = dateList.toString().replace("[", "").replace("]", "");
        String totalAmountListStr = totalAmountList.toString().replace("[", "").replace("]", "");
        TurnoverReportVO turnoverReportVO = new TurnoverReportVO(dateListStr, totalAmountListStr);
        log.info("查询结果：{}", turnoverReportVO);
        return turnoverReportVO;
    }

    /**
     * 订单统计接口
     *
     * @param queryDTO
     * @return
     */
    @Override
    public OrderReportVO ordersStatistics(DataOverViewQueryDTO queryDTO) {
        LocalDate newEnd = queryDTO.getEnd().plusDays(1);
        queryDTO.setEnd(newEnd);
        List<OrderReportDTO> orderReportDTOS = reportMapper.ordersStatistics(queryDTO);
        if (orderReportDTOS == null) {
            log.info("没有查询到数据");
            return null;
        }
        List<LocalDate> dateList = orderReportDTOS.stream().map(OrderReportDTO::getDate).collect(Collectors.toList());
        List<Integer> orderCountList = orderReportDTOS.stream().map(OrderReportDTO::getOrderCount).collect(Collectors.toList());
        List<Integer> validOrderCountList = orderReportDTOS.stream().map(OrderReportDTO::getValidOrderCount).collect(Collectors.toList());

        int totalOrderCount = orderReportDTOS.stream().mapToInt(OrderReportDTO::getOrderCount).sum();
        int validOrderCount = orderReportDTOS.stream().mapToInt(OrderReportDTO::getValidOrderCount).sum();
        double orderCompletionRate;
        if (totalOrderCount != 0) {
            orderCompletionRate = (double) validOrderCount / totalOrderCount;
        } else {
            orderCompletionRate = 0;
        }
        String dateListStr = dateList.toString().replace("[", "").replace("]", "");
        String orderCountListStr = orderCountList.toString().replace("[", "").replace("]", "");
        String validOrderCountListStr = validOrderCountList.toString().replace("[", "").replace("]", "");

        OrderReportVO orderReportVO = new OrderReportVO(dateListStr, orderCountListStr, validOrderCountListStr, totalOrderCount, validOrderCount, orderCompletionRate);
        log.info("查询结果：{}", orderReportVO);
        return orderReportVO;

    }

    /**
     * 导出报表数据
     *
     * @param response
     */
    @Override
    public void export(HttpServletResponse response) {
        //1.指定时间区间
        LocalDate begin = LocalDate.now().minusDays(30);
        LocalDate end = LocalDate.now().minusDays(1);
        LocalDateTime beginTime = LocalDateTime.of(begin, LocalTime.MIN);
        LocalDateTime endTime = LocalDateTime.of(end, LocalTime.MAX);

        //2.查询概览数据
        BusinessDataVO businessDataVO = workspaceService.selectBusinessDateOf30Days(beginTime, endTime);
        //3.通过POI将数据写入excel：
        //利用反射获取resource目录下的模版文件，是读取内部资源的标准模式
        InputStream is = this.getClass().getClassLoader().getResourceAsStream("template/model.xlsx");
        //基于模板文件创建一个新的excel文件
        XSSFWorkbook excel = new XSSFWorkbook();
        try {
            if (is != null) {
                excel = new XSSFWorkbook(is);
            }

            //填充数据
            //时间填充
            XSSFSheet sheet1 = excel.getSheetAt(0);
            sheet1.getRow(1).getCell(1).setCellValue("时间：" + begin + "至" + end);
            //概览数据填充
            double turnover = businessDataVO.getTurnover();
            int validOrderCount = businessDataVO.getValidOrderCount();
            double orderCompletionRate = businessDataVO.getOrderCompletionRate();
            double unitPrice = businessDataVO.getUnitPrice();
            int newUsers = businessDataVO.getNewUsers();
            sheet1.getRow(3).getCell(2).setCellValue(turnover);
            sheet1.getRow(3).getCell(4).setCellValue(orderCompletionRate);
            sheet1.getRow(3).getCell(6).setCellValue(newUsers);
            sheet1.getRow(4).getCell(2).setCellValue(validOrderCount);
            sheet1.getRow(4).getCell(4).setCellValue(unitPrice);
            //明细数据填充
            DataOverViewQueryDTO dataOverViewQueryDTO = new DataOverViewQueryDTO();
            dataOverViewQueryDTO.setBegin(begin);
            dataOverViewQueryDTO.setEnd(end.plusDays(1));
            //营业额
            List<TurnoverDTO> turnoverDTOS = reportMapper.turnoverStatistics(dataOverViewQueryDTO);
            //订单数据
            List<OrderReportDTO> orderReportDTOS = reportMapper.ordersStatistics(dataOverViewQueryDTO);
            //用户数据
            List<UserCountDTO> userCountDTOS = reportMapper.userStatistics(dataOverViewQueryDTO);
            for (int i = 0; i < turnoverDTOS.size(); i++) {
                //日期填充
                sheet1.getRow(7 + i).getCell(1).setCellValue(turnoverDTOS.get(i).getDate().toString());
                //营业额填充
                sheet1.getRow(7 + i).getCell(2).setCellValue(turnoverDTOS.get(i).getTotalAmount());
                //有效订单数填充
                sheet1.getRow(7 + i).getCell(3).setCellValue(orderReportDTOS.get(i).getValidOrderCount());
                //订单完成率计算&填充
                int orderCountDetail = orderReportDTOS.get(i).getOrderCount();//总订单数
                int validOrderCountDetail = orderReportDTOS.get(i).getValidOrderCount();//有效订单数
                double orderCompletionRateDetail = (double) validOrderCountDetail / orderCountDetail;//订单完成率
                sheet1.getRow(7 + i).getCell(4).setCellValue(orderCompletionRateDetail);
                //平均客单价计算&填充
                double totalAmountDetail = Double.parseDouble(turnoverDTOS.get(i).getTotalAmount());//营业额
                double unitPriceDetail = totalAmountDetail / validOrderCountDetail;
                sheet1.getRow(7 + i).getCell(5).setCellValue(unitPriceDetail);
                try {
                    //新增用户数填充
                    sheet1.getRow(7 + i).getCell(6).setCellValue(userCountDTOS.get(i).getNewUsers());
                } catch (IndexOutOfBoundsException e) {
                    sheet1.getRow(7 + i).getCell(6).setCellValue(0);
                }
            }
            //4.下载资源
            ServletOutputStream download = response.getOutputStream();
            excel.write(download);
            //5.释放资源
            excel.close();
            if (is != null) {
                is.close();
            }
        } catch (IOException e) {
            throw new RuntimeException(e);
        }

    }
}
