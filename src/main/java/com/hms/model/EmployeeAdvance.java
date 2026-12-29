package com.hms.model;

import java.math.BigDecimal;
import java.sql.Date;

public class EmployeeAdvance {

    private long id;
    private String employeeMobileNo;
    private BigDecimal amount;
    private BigDecimal recoveredAmount;
    private BigDecimal monthlyRecoveryAmount;
    private Date advanceDate;
    private String note;

    public EmployeeAdvance() {
    }

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public String getEmployeeMobileNo() {
        return employeeMobileNo;
    }

    public void setEmployeeMobileNo(String employeeMobileNo) {
        this.employeeMobileNo = employeeMobileNo;
    }

    public BigDecimal getAmount() {
        return amount;
    }

    public void setAmount(BigDecimal amount) {
        this.amount = amount;
    }

    public BigDecimal getRecoveredAmount() {
        return recoveredAmount;
    }

    public void setRecoveredAmount(BigDecimal recoveredAmount) {
        this.recoveredAmount = recoveredAmount;
    }

    public BigDecimal getMonthlyRecoveryAmount() {
        return monthlyRecoveryAmount;
    }

    public void setMonthlyRecoveryAmount(BigDecimal monthlyRecoveryAmount) {
        this.monthlyRecoveryAmount = monthlyRecoveryAmount;
    }

    public Date getAdvanceDate() {
        return advanceDate;
    }

    public void setAdvanceDate(Date advanceDate) {
        this.advanceDate = advanceDate;
    }

    public String getNote() {
        return note;
    }

    public void setNote(String note) {
        this.note = note;
    }
}