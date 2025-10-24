package com.example.demo;

import com.example.controller.EmpController;
import com.example.dao.EmpDao;
import com.example.mapper.EmpMapper;
import com.example.mapper.UserMapper;
import com.example.pojo.Emp;
import com.example.pojo.User;
import com.example.utils.Result;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@SpringBootTest
class Demo1ApplicationTests {
    @Autowired
    private UserMapper userMapper;
    @Autowired
    private EmpDao empDao;
    @Autowired
    private EmpController empController;
    @Autowired
    private EmpMapper empMapper;
    @Test
    void contextLoads() {
        List<User> list = userMapper.list();
        for(User user : list) {
            System.out.println(user);
        }
    }
    @Test
    void fun() {
        List<Emp> empList = empDao.listEmp();
        System.out.println(empList);
    }
    @Test
    void del() {
        Result result = empController.delEmp(4);
        System.out.println(result);
    }
    @Test
    void ins() {
        Emp emp = new Emp();
        emp.setName("汤姆888");
        emp.setUsername("6626");
        emp.setGender((short) 15);
        emp.setJob((short) 15);
        emp.setImage("图像");
        emp.setEntrydate(LocalDate.parse("2025-08-26"));
        emp.setDeptId(15);
        empController.ins(emp);
        System.out.println(emp.getId());
    }
    @Test
    void upd() {
        Emp emp = new Emp();
        emp.setUsername("9999");
        emp.setId(6);
        empController.upd(emp);
    }
    @Test
    void sel() {
        Emp emp = new Emp();
        emp.setId(6);
        Result result = empController.sel(6);
        System.out.println(result);
    }
    @Test
    void listAll() {
        // 模拟查询参数
        String name = "张";                 // 模糊匹配姓名中包含“张”
        Integer gender = 1;                // 1：男，0：女（根据你的表定义）
        LocalDate begin = LocalDate.of(2002, 1, 1); // 入职开始日期
        LocalDate end = LocalDate.of(2025, 12, 31); // 入职结束日期

        // 调用 Mapper 方法
        List<Emp> list = empMapper.list(name, gender, begin, end);
        System.out.println(list);
    }
    @Test
    void listOne() {
        // 模拟查询参数
        String name = "张";                 // 模糊匹配姓名中包含“张”
        // 调用 Mapper 方法
        List<Emp> list = empMapper.list(null, 1, null, null);
        System.out.println(list);
    }

    @Test
    void updXml() {
        Emp emp = new Emp();
        emp.setId(8);
        emp.setUsername("355");
        emp.setName("qiq66");
        emp.setGender((short) 1);
        emp.setUpdateTime(LocalDateTime.now());
        empController.updXml(emp);
    }
    @Test
    void delByIds() {
        List<Integer> list = new ArrayList<>();
        list.add(6);
        list.add(7);
        list.add(8);
        list.add(9);
        empMapper.delByIds(list);
    }
}
