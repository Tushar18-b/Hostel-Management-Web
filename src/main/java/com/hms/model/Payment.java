package com.hms.model;

public class Payment {
    private String mobileNo;
    private String month;
    private String amount;
    private String employeeName;
    private String email;
    private String designation;

    public Payment() {}

    public Payment(String mobileNo, String month, String amount) {
        this.mobileNo = mobileNo;
        this.month = month;
        this.amount = amount;
    }

    public String getMobileNo() { return mobileNo; }
    public void setMobileNo(String mobileNo) { this.mobileNo = mobileNo; }
    public String getMonth() { return month; }
    public void setMonth(String month) { this.month = month; }
    public String getAmount() { return amount; }
    public void setAmount(String amount) { this.amount = amount; }
    public String getEmployeeName() { return employeeName; }
    public void setEmployeeName(String employeeName) { this.employeeName = employeeName; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    public String getDesignation() { return designation; }
    public void setDesignation(String designation) { this.designation = designation; }
}
