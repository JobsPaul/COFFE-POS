package com.example.ynd_pos.Model;

import com.google.gson.annotations.SerializedName;

public class UsersModel {
    @SerializedName("empId")
    public int empId;
    @SerializedName("username")
    public String username;
    @SerializedName("fName")
    public String fName;


    public UsersModel() {
    }
    public UsersModel(int empId, String username, String fName) {
        this.empId = empId;
        this.username = username;
        this.fName = fName;
    }

    public int getEmpId() {
        return empId;
    }

    public void setEmpId(int empId) {
        this.empId = empId;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getfName() {
        return fName;
    }

    public void setfName(String fName) {
        this.fName = fName;
    }
}
