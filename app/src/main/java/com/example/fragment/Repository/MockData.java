package com.example.fragment.Repository;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

import com.example.fragment.Employee;
import com.example.fragment.R;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;

public class MockData implements IRepository{
    public ArrayList<Employee> getAll(){
        ArrayList<Employee> employees = new ArrayList<>();

        Employee em1  = new Employee(R.drawable.image1,  "A1_3412", "Trần Văn An",       "A1", 8.5f);
        Employee em2  = new Employee(R.drawable.image2,  "A1_5623", "Nguyễn Thị Bình",   "A1", 7.2f);
        Employee em3  = new Employee(R.drawable.image3,  "A1_7841", "Phạm Quốc Cẩn",     "A1", 9.1f);

        Employee em4  = new Employee(R.drawable.image4,  "A2_2298", "Lê Thị Duyên",      "A2", 6.8f);
        Employee em5  = new Employee(R.drawable.image5,  "A2_4531", "Hoàng Văn Em",      "A2", 8.0f);
        Employee em6  = new Employee(R.drawable.image6,  "A2_6704", "Vũ Thị Huỳnh",      "A2", 7.5f);

        Employee em7  = new Employee(R.drawable.image7,  "A3_1189", "Ngô Minh Gia",      "A3", 9.3f);
        Employee em8  = new Employee(R.drawable.image8,  "A3_3375", "Bùi Anh Hải",       "A3", 6.9f);
        Employee em9  = new Employee(R.drawable.image9,  "A3_5942", "Đỗ Lan Ý Như",      "A3", 7.8f);
//
//        Employee em10 = new Employee(R.drawable.image10, "A4_2047", "Lý Văn Kiệt",       "A4", 8.7f);
//        Employee em11 = new Employee(R.drawable.image11, "A4_4629", "Phan Thị Loan",     "A4", 6.5f);
//        Employee em12 = new Employee(R.drawable.image12, "A4_8391", "Đặng Quốc Mạnh",    "A4", 7.0f);
//
//        Employee em13 = new Employee(R.drawable.image13, "A5_1523", "Cao Minh Ngọc",     "A5", 8.9f);
//        Employee em14 = new Employee(R.drawable.image14, "A5_3784", "Nguyễn Hồng Oanh",  "A5", 7.6f);
//        Employee em15 = new Employee(R.drawable.image15, "A5_6940", "Phạm Hải Phúc",     "A5", 9.4f);

        employees.add(em1);
        employees.add(em2);
        employees.add(em3);
        employees.add(em4);
        employees.add(em5);
        employees.add(em6);
        employees.add(em7);
        employees.add(em8);
        employees.add(em9);
//        employees.add(em10);
//        employees.add(em11);
//        employees.add(em12);
//        employees.add(em13);
//        employees.add(em14);
//        employees.add(em15);


        return employees;
    }
}
