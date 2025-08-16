package com.dp.models;

public class Operator {
    private String name;
    private int age;
    private String employeeId;
    private String company;
    private OperatorShift shift;

    public Operator() {
    }

    public Operator(String name, int age,
                    String employeeId, String company, OperatorShift shift) {
        this.name = name;
        this.age = age;
        this.employeeId = employeeId;
        this.company = company;
        this.shift = shift;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public String getEmployeeId() {
        return employeeId;
    }

    public void setEmployeeId(String employeeId) {
        this.employeeId = employeeId;
    }

    public String getCompany() {
        return company;
    }

    public void setCompany(String company) {
        this.company = company;
    }

    public OperatorShift getShift() {
        return shift;
    }

    public void setShift(OperatorShift shift) {
        this.shift = shift;
    }
}
