package com.hms.model;

import java.math.BigDecimal;

public class Employee {
    private String mobileNo, name, father, mother, email, address, aadhaar, designation, status;
    private BigDecimal monthlySalary = BigDecimal.ZERO;

    public Employee() {}

    public Employee(String mobileNo, String name, String father, String mother,
                    String email, String address, String aadhaar,
                    String designation, String status) {
        this.mobileNo = mobileNo;
        this.name = name;
        this.father = father;
        this.mother = mother;
        this.email = email;
        this.address = address;
        this.aadhaar = aadhaar;
        this.designation = designation;
        this.status = status;
    }

    public String getMobileNo() { return mobileNo; }
    public void setMobileNo(String v) { mobileNo = v; }
    public String getName() { return name; }
    public void setName(String v) { name = v; }
    public String getFather() { return father; }
    public void setFather(String v) { father = v; }
    public String getMother() { return mother; }
    public void setMother(String v) { mother = v; }
    public String getEmail() { return email; }
    public void setEmail(String v) { email = v; }
    public String getAddress() { return address; }
    public void setAddress(String v) { address = v; }
    public String getAadhaar() { return aadhaar; }
    public void setAadhaar(String v) { aadhaar = v; }
    public String getDesignation() { return designation; }
    public void setDesignation(String v) { designation = v; }
    public String getStatus() { return status; }
    public void setStatus(String v) { status = v; }
    public BigDecimal getMonthlySalary() { return monthlySalary; }
    public void setMonthlySalary(BigDecimal v) {
        monthlySalary = v == null ? BigDecimal.ZERO : v;
    }
}