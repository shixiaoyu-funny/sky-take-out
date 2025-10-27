package com.sky.controller.admin;

import com.sky.constant.JwtClaimsConstant;
import com.sky.context.GetBasedInfo;
import com.sky.dto.*;
import com.sky.entity.Employee;
import com.sky.properties.JwtProperties;
import com.sky.result.PageResult;
import com.sky.result.Result;
import com.sky.service.EmployeeService;
import com.sky.utils.JwtUtil;
import com.sky.vo.EmployeeLoginVO;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

/**
 * 员工管理
 */
@RestController
@RequestMapping("/admin/employee")
@Slf4j
public class EmployeeController {

    @Autowired
    private EmployeeService employeeService;
    @Autowired
    private JwtProperties jwtProperties;

    /**
     * 登录
     *
     * @param employeeLoginDTO
     * @return
     */
    @PostMapping("/login")
    public Result<EmployeeLoginVO> login(@RequestBody EmployeeLoginDTO employeeLoginDTO) {
        log.info("员工登录：{}", employeeLoginDTO);

        Employee employee = employeeService.login(employeeLoginDTO);

        //登录成功后，生成jwt令牌
        Map<String, Object> claims = new HashMap<>();
        claims.put(JwtClaimsConstant.EMP_ID, employee.getId());
        String token = JwtUtil.createJWT(
                jwtProperties.getAdminSecretKey(),
                jwtProperties.getAdminTtl(),
                claims);

        EmployeeLoginVO employeeLoginVO = EmployeeLoginVO.builder()
                .id(employee.getId())
                .userName(employee.getUsername())
                .name(employee.getName())
                .token(token)
                .build();

        return Result.success(employeeLoginVO);
    }

    /**
     * 分页获取员工信息
     * @param employeePageQueryDTO
     * @return
     */
    @GetMapping("/page")
    public Result pageSelect(EmployeePageQueryDTO employeePageQueryDTO){
        log.info("正在分页获取员工信息......");
        PageResult<Employee> employeePageResult = employeeService.pageSelect(employeePageQueryDTO);
        return Result.success(employeePageResult);
    }

    /**
     * 新增员工
     * @param employeeDTO
     * @return
     */
    @PostMapping
    public Result addEmployee(@RequestBody EmployeeDTO employeeDTO){
        log.info("正在新增员工：{}",employeeDTO.getName());
        employeeService.addEmployee(employeeDTO);
        return Result.success();
    }

    /**
     * 启用、禁用员工账号
     * @param status
     * @param id
     * @return
     */
    @PostMapping("/status/{status}")
    public Result accountStatus(@PathVariable String status,@RequestParam String id ){
        log.info("正在改变员工{}状态",id);
        employeeService.accountStatus(status,id);
        return Result.success();
    }

    /**
     * 根据id查询员工
     * @param id
     * @return
     */
    @GetMapping("/{id}")
    public Result selectEmpByID(@PathVariable String id){
        log.info("根据id查询员工：{}",id);
        Employee employee = employeeService.selectEmpByID(id);
        return Result.success(employee);
    }

    /**
     * 编辑员工信息
     * @param employeeDTO
     * @return
     */
    @PutMapping
    public Result updateEmp(@RequestBody EmployeeDTO employeeDTO){
        log.info("正在修改员工：{}",employeeDTO.getName());
        employeeService.updateEmp(employeeDTO);
        return Result.success();
    }

    /**
     * 修改密码
     * @param passwordEditDTO
     * @return
     */
    @PutMapping("/editPassword")
    public Result updatePassword(@RequestBody PasswordEditDTO passwordEditDTO){
        log.info("员工{}正在修改密码......",passwordEditDTO.getEmpId());
        employeeService.updatePassword(passwordEditDTO);
        return Result.success();
    }

    /**
     * 退出
     *
     * @return
     */
    @PostMapping("/logout")
    public Result<String> logout() {
        GetBasedInfo.removeCurrentId();
        return Result.success();

    }

}
