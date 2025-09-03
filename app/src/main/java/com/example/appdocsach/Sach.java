package com.example.appdocsach;

public class Sach {
    private int Id;
    private byte[] Image;
    private String TenSach;
    private String TenTacGia;
    private String TheLoai;

    public Sach(int id, byte[] image, String tenSach, String tenTacGia, String theLoai) {
        Id = id;
        Image = image;
        TenSach = tenSach;
        TenTacGia = tenTacGia;
        TheLoai = theLoai;
    }

    public int getId() {
        return Id;
    }

    public void setId(int id) {
        Id = id;
    }

    public byte[] getImage() {
        return Image;
    }

    public void setImage(byte[] image) {
        Image = image;
    }

    public String getTenSach() {
        return TenSach;
    }

    public void setTenSach(String tenSach) {
        TenSach = tenSach;
    }

    public String getTenTacGia() {
        return TenTacGia;
    }

    public void setTenTacGia(String tenTacGia) {
        TenTacGia = tenTacGia;
    }

    public String getTheLoai() {
        return TheLoai;
    }

    public void setTheLoai(String theLoai) {
        TheLoai = theLoai;
    }
    public String getImageUri() {
        // Trả về URI của hình ảnh (nếu bạn đã lưu nó)
        return ""; // Thay thế bằng cách lấy URI thực sự
    }
}
