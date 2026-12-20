package com.shiguang.takeout.controller;

import com.shiguang.takeout.common.BaseContext;
import com.shiguang.takeout.common.Result;
import com.shiguang.takeout.dto.EmployeeDisableDTO;
import com.shiguang.takeout.entity.Employee;
import com.shiguang.takeout.service.EmployeeService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 管理端账号创建接口 + 新增【按id查询员工接口】
 */
@RestController
@RequestMapping("/admin")
@RequiredArgsConstructor
public class EmployeeController {

    private final EmployeeService employeeService;

    /**
     * 新增员工账号
     * 请求体示例：
     * {
     *   "username": "wangwu",
     *   "password": "123456",
     *   "name": "王五",
     *   "phone": "13800000002",
     *   "role": "EMPLOYEE"
     * }
     */
    @PostMapping("/employee")
    public Result<Void> save(@RequestBody Employee employee) {
        employeeService.save(employee);
        return Result.success("账号创建成功", null);
    }

    // ========== 按id查询员工 GET /admin/employee/3 ==========
    @GetMapping("/employee/{id}")
    public Result<Employee> getById(@PathVariable Long id) {
        Employee emp = employeeService.getById(id);
        if (emp == null) {
            // id不存在，返回失败提示
            return Result.error("员工不存在");
        }
        // 返回前把密码清空
        emp.setPassword(null);
        return Result.success(emp);
    }

    /**
     * 条件列表查询 GET /admin/employee?name=xxx&status=1
     * name、status 两个参数可选：不传查全部、只传一个、两个都传
     */
    @GetMapping("/employee")
    public Result<List<Employee>> list(
            @RequestParam(required = false) String name,
            @RequestParam(required = false) Integer status
    ){
        List<Employee> list = employeeService.list(name, status);
        // 遍历清空密码
        list.forEach(e -> e.setPassword(null));
        return Result.success(list);
    }
    /**
     * 批量停用员工
     * PUT /admin/employees/disable
     * 请求体：{"ids":[2,3,4]}
     */
    @PutMapping("/employees/disable")
    public Result<Void> batchDisable(@RequestBody @Valid EmployeeDisableDTO dto) {
        // 获取当前登录管理员id
        Long currentLoginId = BaseContext.getCurrentId();
        employeeService.batchDisable(dto.getIds(), currentLoginId);
        return Result.success("批量停用成功", null);
    }

}
