package org.example.reggie1.Controller;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import lombok.extern.slf4j.Slf4j;
import org.example.reggie1.Result.Result;
import org.example.reggie1.Result.ResultCode;
import org.example.reggie1.entity.Employee;
import org.example.reggie1.service.EmployeeService;
import org.example.reggie1.utils.ValidateCodeUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.util.DigestUtils;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpSession;

@RestController
@RequestMapping("/admin")
@Slf4j
public class EmployeeController {

    @Autowired
    private EmployeeService employeeService;

    // ---------------- 新增：按id查询员工接口 ----------------
    @GetMapping("/employee/{id}")
    public Result<Employee> getById(
            @PathVariable Long id){
        Employee emp = employeeService.getById(id);
        return Result.success(emp);
    }

    //【原有】员工用户名密码登录
    @PostMapping("/login")
    public Result<Employee> login(@RequestBody Employee employee, HttpServletRequest request){
        // 1. 根据用户名查询数据库员工
        LambdaQueryWrapper<Employee> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(Employee::getUsername, employee.getUsername());
        Employee emp = employeeService.getOne(wrapper);

        // 2. 判断用户是否存在
        if(emp == null){
            return Result.fail(ResultCode.USER_NAME_EMPTY);
        }
        // 3. 判断密码是否匹配（课程里密码是md5加密）
        if(!emp.getPassword().equals(DigestUtils.md5DigestAsHex(employee.getPassword().getBytes()))){
            return Result.fail(ResultCode.PASSWORD_ERROR);
        }
        // 4. 判断员工状态，是否禁用
        if(emp.getStatus() == 0){
            return Result.fail(ResultCode.ACCOUNT_DISABLE);
        }
        // 5. 存入 session
        request.getSession().setAttribute("employee", emp.getId());
        return Result.success(emp);
    }

    // 【原有】退出logout方法
    @PostMapping("/logout")
    public Result<String> logout(HttpServletRequest request){
        //清除Session中保存的当前登录员工的id
        request.getSession().removeAttribute("employee");
        return Result.success("退出成功");
    }

    // ========== 新增：发送验证码接口 ==========
    @PostMapping("/sendCode")
    public Result<String> sendCode(@RequestParam String phone, HttpSession session){
        String code = ValidateCodeUtils.generateValidateCode(6);
        log.info("手机号：{}，验证码：{}", phone, code);
        session.setAttribute(phone, code);
        return Result.success("验证码发送成功");
    }

    // ========== 新增：手机号验证码登录接口 ==========
    @PostMapping("/codeLogin")
    public Result<String> codeLogin(@RequestParam String phone, @RequestParam String code, HttpSession session){
        String saveCode = (String) session.getAttribute(phone);
        if(saveCode == null || !saveCode.equals(code)){
            return Result.fail(ResultCode.CODE_ERROR);
        }
        session.setAttribute("user",phone);
        session.removeAttribute(phone);
        return Result.success("验证码登录成功");
    }
}
