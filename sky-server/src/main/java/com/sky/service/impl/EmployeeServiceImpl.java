package com.sky.service.impl;

import com.github.pagehelper.Page;
import com.github.pagehelper.PageHelper;
import com.sky.constant.MessageConstant;
import com.sky.constant.StatusConstant;
import com.sky.context.GetBasedInfo;
import com.sky.dto.*;
import com.sky.entity.Employee;
import com.sky.exception.AccountLockedException;
import com.sky.exception.AccountNotFoundException;
import com.sky.exception.PasswordErrorException;
import com.sky.mapper.EmployeeMapper;
import com.sky.result.PageResult;
import com.sky.service.EmployeeService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.util.DigestUtils;

import java.util.List;

@Service
@Slf4j
public class EmployeeServiceImpl implements EmployeeService {

    @Autowired
    private EmployeeMapper employeeMapper;

    /**
     * 员工登录
     *
     * @param employeeLoginDTO
     * @return
     */
    public Employee login(EmployeeLoginDTO employeeLoginDTO) {
        String username = employeeLoginDTO.getUsername();
        String password = employeeLoginDTO.getPassword();

        //1、根据用户名查询数据库中的数据
        Employee employee = employeeMapper.getByUsername(username);

        //2、处理各种异常情况（用户名不存在、密码不对、账号被锁定）
        if (employee == null) {
            //账号不存在，开始注册
            log.info("账号{}不存在，正在登陆",username);
            employeeMapper.insertEmployee(employeeLoginDTO);
            throw new AccountNotFoundException(MessageConstant.ACCOUNT_NOT_FOUND);
        }
        // 对密码进行md5加密，然后再进行比对
        password=DigestUtils.md5DigestAsHex(password.getBytes());

        if (!password.equals(employee.getPassword())) {
            //密码错误
            throw new PasswordErrorException(MessageConstant.PASSWORD_ERROR);
        }

        if (employee.getStatus() == StatusConstant.DISABLE) {
            //账号被锁定
            throw new AccountLockedException(MessageConstant.ACCOUNT_LOCKED);
        }

        //3、返回实体对象
        return employee;
    }

    /**
     * 分页查询员工
     * @param employeePageQueryDTO
     * @return
     */
    @Override
    public PageResult<Employee> pageSelect(EmployeePageQueryDTO employeePageQueryDTO) {
        int pageNum=employeePageQueryDTO.getPage();
        int pageSize= employeePageQueryDTO.getPageSize();
        PageHelper.startPage(pageNum,pageSize);
        List<Employee> empList=employeeMapper.pageSelect(employeePageQueryDTO.getName());
        Page<Employee> p=(Page<Employee>)empList;
        return new PageResult<Employee>(p.getTotal(),p.getResult());
    }

    /**
     * 新增员工
     * @param employeeDTO
     */
    @Override
    public void addEmployee(EmployeeDTO employeeDTO) {
        employeeMapper.addEmployee(employeeDTO);
    }

    /**
     * 账号状态
     * @param statusStr
     * @param idstr
     */
    @Override
    public void accountStatus(String statusStr, String idstr) {
        int status=Integer.parseInt(statusStr);
        Long id=Long.parseLong(idstr);
        Employee employee=new Employee();
        employee.setId(id);
        employee.setStatus(status);
        employeeMapper.accountStatus(employee);
    }

    /**
     * 根据id查询员工信息
     * @param idStr
     * @return
     */
    @Override
    public Employee selectEmpByID(String idStr) {
        int id=Integer.parseInt(idStr);
        return employeeMapper.selectEmpByID(id);
    }

    /**
     * 修改员工
     * @param employeeDTO
     */
    @Override
    public void updateEmp(EmployeeDTO employeeDTO) {
        employeeMapper.updateEmp(employeeDTO);
    }

    /**
     * 修改密码
     * @param passwordEditDTO
     */
    @Override
    public void updatePassword(PasswordEditDTO passwordEditDTO) {
        //旧密码的比对
        String oldPasswordByEmp= DigestUtils.md5DigestAsHex(passwordEditDTO.getOldPassword().getBytes());
        String oldPasswordFromDB=employeeMapper.selectEmpByID(passwordEditDTO.getEmpId().intValue()).getPassword();
        if(!oldPasswordByEmp.equals(oldPasswordFromDB)){
            throw new PasswordErrorException(MessageConstant.PASSWORD_ERROR);
        }
        //比对成功后设置新密码
        String newPassword= DigestUtils.md5DigestAsHex(passwordEditDTO.getNewPassword().getBytes());
        employeeMapper.updatePassword(newPassword,passwordEditDTO.getEmpId().intValue());

    }

}
