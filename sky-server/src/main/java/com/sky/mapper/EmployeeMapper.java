package com.sky.mapper;

import com.sky.annotation.AutoFill;
import com.sky.dto.EmployeeDTO;
import com.sky.dto.EmployeeLoginDTO;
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

    /**
     * 分页查询
     * @param name
     * @return
     */
    List<Employee> pageSelect(String name);

    /**
     * 新增员工
     * @param employeeDTO
     */
    @AutoFill(value= OperationType.INSERT)
    void addEmployee(EmployeeDTO employeeDTO);

    /**
     * 账号状态
     * @param employee
     */
    @AutoFill(value= OperationType.INSERT)
    void accountStatus(Employee employee);

    /**
     * 根据id查询员工
     * @param id
     * @return
     */
    Employee selectEmpByID(int id);

    /**
     * 修改员工
     * @param employeeDTO
     */
    @AutoFill(value= OperationType.UPDATE)
    void updateEmp(EmployeeDTO employeeDTO);

    /**
     * 修改密码
     * @param newPassword
     * @param id
     */
    void updatePassword(String newPassword, int id);

    /**
     * 员工注册
     * @param employeeLoginDTO
     */
    @AutoFill(value= OperationType.INSERT)
    void insertEmployee(EmployeeLoginDTO employeeLoginDTO);
}
