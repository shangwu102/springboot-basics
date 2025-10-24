package com.example.service.impl;

import com.example.mapper.EmpMapper;
import com.example.pojo.Emp;
import com.example.service.EmpService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;


@Service
public class EmpServiceImpl implements EmpService {
    @Autowired
    private EmpMapper empMapper;
    @Override
    public Boolean delEmp(Integer id) {
        Boolean res = empMapper.del(id);
        return res;
    }

    @Override
    public Boolean ins(Emp emp) {
        emp.setCreateTime(LocalDateTime.now());
        emp.setUpdateTime(LocalDateTime.now());
        return empMapper.ins(emp);

    }

    @Override
    public Boolean upd(Emp emp) {
        Emp newEmp = new Emp();
        newEmp.setUsername(emp.getUsername());
        newEmp.setId(emp.getId());
        return empMapper.upd(newEmp);
    }

    @Override
    public List<Emp> sel(Integer id) {
        List<Emp> list = empMapper.sel(id);
        return list;
    }

    @Override
    public void updXml(Emp emp) {
        empMapper.updXml(emp);
    }
}
