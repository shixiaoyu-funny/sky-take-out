package com.sky.service;

import com.sky.dto.*;
import com.sky.entity.Employee;
import com.sky.result.PageResult;

public interface EmployeeService {

    /**
     * 员工登录
     * @param employeeLoginDTO
     * @return
     */
    Employee login(EmployeeLoginDTO employeeLoginDTO);

    PageResult pageSelect(EmployeePageQueryDTO employeePageQueryDTO);

    void addEmployee(EmployeeDTO employeeDTO);

    void accountStatus(String status, String id);

    Employee selectEmpByID(String id);

    void updateEmp(EmployeeDTO employeeDTO);

    void updatePassword(PasswordEditDTO passwordEditDTO);
}
