package com.webServicePart2.webServicePart2.model;

public class Version_2 {
    private int id;
    private String name;
    private String Address;
    private String password;

    public Version_2(int id, String name, String address, String password) {
        this.id = id;
        this.name = name;
        Address = address;
        this.password = password;
    }

    public String getAddress() {
        return Address;
    }

    public void setAddress(String address) {
        Address = address;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}
