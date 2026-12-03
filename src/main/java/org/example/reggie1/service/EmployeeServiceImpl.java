package org.example.reggie1.service;


import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.example.reggie1.Mapper.EmployeeMapper;
import org.example.reggie1.entity.Employee;
import org.springframework.stereotype.Service;

@Service
public class EmployeeServiceImpl extends ServiceImpl<EmployeeMapper, Employee>
        implements EmployeeService {
}

