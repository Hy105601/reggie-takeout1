package org.example.reggie1.Controller;

import org.example.reggie1.Result.Result;
import org.example.reggie1.entity.Employee;
import org.example.reggie1.service.EmployeeService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/admin")
public class EmployeeController {

    private final EmployeeService employeeService;

    // 手写构造注入
    public EmployeeController(EmployeeService employeeService) {
        this.employeeService = employeeService;
    }

    @PostMapping("/employee")
    public Result<String> save(@RequestBody Employee employee) {
        employeeService.save(employee);
        return Result.success("账号创建成功");
    }

    @GetMapping("/employee/{id}")
    public Result<Employee> getEmployee(@PathVariable Long id) {
        Employee emp = employeeService.getById(id);
        return Result.success(emp);
    }
}
