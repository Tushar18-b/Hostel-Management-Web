package com.hms.model;

public class Student {
    private String mobileNo, name, father, mother, email;
    private String address, college, aadhaar, roomNo, status;

    public Student() {}

    public Student(String mobileNo, String name, String father, String mother,
                   String email, String address, String college,
                   String aadhaar, String roomNo, String status) {
        this.mobileNo = mobileNo;
        this.name = name;
        this.father = father;
        this.mother = mother;
        this.email = email;
        this.address = address;
        this.college = college;
        this.aadhaar = aadhaar;
        this.roomNo = roomNo;
        this.status = status;
    }

    public String getMobileNo() { return mobileNo; }
    public void setMobileNo(String mobileNo) { this.mobileNo = mobileNo; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getFather() { return father; }
    public void setFather(String father) { this.father = father; }
    public String getMother() { return mother; }
    public void setMother(String mother) { this.mother = mother; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    public String getAddress() { return address; }
    public void setAddress(String address) { this.address = address; }
    public String getCollege() { return college; }
    public void setCollege(String college) { this.college = college; }
    public String getAadhaar() { return aadhaar; }
    public void setAadhaar(String aadhaar) { this.aadhaar = aadhaar; }
    public String getRoomNo() { return roomNo; }
    public void setRoomNo(String roomNo) { this.roomNo = roomNo; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
}
