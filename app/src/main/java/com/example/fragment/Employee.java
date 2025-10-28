package com.example.fragment;

public class Employee {
    public Integer ava;
    public String ids;
    public String names;

    public String classes;
    public float avgPoints;
    public Employee(Integer Avatar, String ID, String Name, String Class, float AvgP)
    {
        this.ava = Avatar;
        this.ids = ID;
        this.names = Name;
        this.classes = Class;
        this.avgPoints = AvgP;
    }

    public Integer getAva() {return ava;}
    public String getids() {return ids;}
    public String getclass() {return classes;}
    public String getName() {return names;}
    public float getAvgP() {return avgPoints;}
}
