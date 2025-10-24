package com.example.controller;



import com.example.mapper.EmpMapper;
import com.example.pojo.Emp;
import com.example.service.EmpService;
import com.example.utils.Result;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;


@RestController
public class EmpController {
    @Autowired
    private EmpService empService;
    @RequestMapping("/delEmp")
    public Result delEmp(Integer id){
        empService.delEmp(id);
        return Result.success("删除成功");
    }
    @RequestMapping("/insEmp")
    public Result ins(Emp emp) {
        empService.ins(emp);
        return Result.success();
    }
    @RequestMapping("/updEmp")
    public Result upd(Emp emp) {
        empService.upd(emp);
        return Result.success();
    }
    @RequestMapping("/selEmp")
    public Result sel(Integer id) {
        List<Emp> list = empService.sel(id);
        return Result.success(list);
    }
    @RequestMapping("/updXmlEmp")
    public Result updXml(Emp emp) {
        empService.updXml(emp);
        return Result.success();
    }

}
