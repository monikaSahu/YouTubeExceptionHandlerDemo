package com.exceptionHandler.exceptionHandler.service;

import com.exceptionHandler.exceptionHandler.model.Product;
import com.exceptionHandler.exceptionHandler.model.Student;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class StudentServiceImpl implements StudentService{
    public static ArrayList<Student> studentArrayList = new ArrayList<>();
    @Override
    public boolean save(Student student) {
        boolean isSaved = studentArrayList.add(student);
        return isSaved;
    }
//    /**
//     *
//     */
//    public EmployeeDao() {
//
//        employee1List = new ArrayList<>(mockData());
//    }
//
//    private List<Employee1> employee1List =  new ArrayList<>();
//
//
//    private List<Employee1> mockData() {
//        Employee1 e1 = Employee1.builder().empId(1).name("Monu").employeeAge((short) 25).build();
//        Employee1 e2 = Employee1.builder().empId(2).name("Sonu").employeeAge((short) 25).build();
//        Employee1 e3 = Employee1.builder().empId(3).name("Tonu").employeeAge((short) 25).build();
//        return List.of(e1, e2, e3);
//    }
//
//    public boolean addEmployee(Employee1 employee1) {
//        return employee1List.add(employee1);
//    }
}
