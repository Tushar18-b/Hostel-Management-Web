package com.hms.model;

public class Fee {
    private String mobileNo;
    private String month;
    private String amount;
    private String studentName;
    private String email;
    private String roomNo;

    public Fee() {}

    public Fee(String mobileNo, String month, String amount) {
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
    public String getStudentName() { return studentName; }
    public void setStudentName(String studentName) { this.studentName = studentName; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    public String getRoomNo() { return roomNo; }
    public void setRoomNo(String roomNo) { this.roomNo = roomNo; }
}
