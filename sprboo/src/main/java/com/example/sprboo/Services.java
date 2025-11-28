package com.example.sprboo;

import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.*;
@Service
public class Services {
    List<Students> student= new ArrayList<>(

    Arrays.asList(new Students(1,"gun"),new Students(2,"gna")));

    public List<Students> getStudents() {
        return student;
    }

    public Students getstu(int rno) {
        return student.get(rno-1);
    }

    public void addstu(Students stu) {
        student.add(stu);
    }

    public void update(Students stu) {
        int index=stu.getId()-1;
        student.set(index,stu);
    }

    public void delete(int rno) {
        int index = rno - 1;

        if (index >= 0 && index < student.size()) {
            student.remove(index);
        } else {
            System.out.println("Error: No data found for roll number " + rno);
        }
    }
 }
