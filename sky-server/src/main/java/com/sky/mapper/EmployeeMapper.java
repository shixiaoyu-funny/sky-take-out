package com.sky.mapper;

import com.sky.annotation.AutoFill;
import com.sky.dto.EmployeeDTO;
import com.sky.entity.Employee;
import com.sky.enumeration.OperationType;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;
import org.apache.ibatis.annotations.Update;

import java.util.List;

@Mapper
public interface EmployeeMapper {

    /**
     * 根据用户名查询员工
     * @param username
     * @return
     */
    @Select("select * from employee where username = #{username}")
    Employee getByUsername(String username);

    List<Employee> pageSelect(String name);

    @AutoFill(value= OperationType.INSERT)
    void addEmployee(EmployeeDTO employeeDTO);

    @AutoFill(value= OperationType.INSERT)
    void accountStatus(Employee employee);

    Employee selectEmpByID(int id);

    @AutoFill(value= OperationType.UPDATE)
    void updateEmp(EmployeeDTO employeeDTO);

    void updatePassword(String newPassword, int id);
}
