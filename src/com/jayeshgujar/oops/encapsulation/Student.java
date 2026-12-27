package com.jayeshgujar.oops.encapsulation;

import java.net.SocketTimeoutException;

class EmployeeManagement {
    private String name;
    private int Id;
    private String department;

    public void setName(String name){
        this.name = name;
    }
    public String getName(){
        return name;
    }
    public void setId(int Id){
        this.Id = Id;
    }
    public int getId(){
        return Id;
    }
    public void setDepartment(String department){
        this.department = department;
    }
    public String getDepartment(){
        return department;

    }



    public static void main(String[] args){
        EmployeeManagement emp = new EmployeeManagement();
        emp.setName("jayesh");
        emp.setId(101);
        emp.setDepartment("CSE");

        System.out.println(emp.getName());
        System.out.println(emp.getId());
        System.out.println(emp.getDepartment());

    }
}