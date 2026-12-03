package org.example.reggie1.Mapper;



import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import  org.example.reggie1.entity.Employee;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface EmployeeMapper extends BaseMapper<Employee> {
}


