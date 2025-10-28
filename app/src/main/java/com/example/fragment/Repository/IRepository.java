package com.example.fragment.Repository;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

import com.example.fragment.Employee;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;

public interface IRepository {
    public ArrayList<Employee> getAll();
}
