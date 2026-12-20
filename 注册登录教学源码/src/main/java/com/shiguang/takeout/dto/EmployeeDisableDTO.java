package com.shiguang.takeout.dto;

import jakarta.validation.constraints.NotEmpty;
import lombok.Data;

import java.util.List;

@Data
public class EmployeeDisableDTO {
    @NotEmpty(message = "选中的id列表不能为空")
    private List<Long> ids;
}

