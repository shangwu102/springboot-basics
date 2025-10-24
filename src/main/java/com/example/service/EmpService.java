package com.example.service;

import com.example.pojo.Emp;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

public interface EmpService {


        Boolean delEmp(Integer id);
        Boolean ins(Emp emp);

        Boolean upd(Emp emp);

        List<Emp> sel(Integer id);

        void updXml(Emp emp);
}
