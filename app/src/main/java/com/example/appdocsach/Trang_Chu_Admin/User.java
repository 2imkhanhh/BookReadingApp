package com.example.appdocsach.Trang_Chu_Admin;

import java.io.Serializable;

public class User implements Serializable {
    private int id;
    private String name;
    private String password;
    private String email;
    private String loaiTaiKhoan;
    private String hoTen;
    private String sdt;

    // Constructor với 7 tham số
    public User(int id, String name, String password, String email, String loaiTaiKhoan, String hoTen, String sdt) {
        this.id = id;
        this.name = name;
        this.password = password;
        this.email = email;
        this.loaiTaiKhoan = loaiTaiKhoan;
        this.hoTen = hoTen;
        this.sdt = sdt;
    }

    // Getter và Setter cho tất cả các thuộc tính
    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getPassword() {
        return password;
    }

    public String getEmail() {
        return email;
    }

    public String getLoaiTaiKhoan() {
        return loaiTaiKhoan;
    }

    public String getHoTen() {
        return hoTen;
    }

    public String getSdt() {
        return sdt;
    }

    public void setId(int id) {
        this.id = id;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public void setLoaiTaiKhoan(String loaiTaiKhoan) {
        this.loaiTaiKhoan = loaiTaiKhoan;
    }

    public void setHoTen(String hoTen) {
        this.hoTen = hoTen;
    }

    public void setSdt(String sdt) {
        this.sdt = sdt;
    }
}