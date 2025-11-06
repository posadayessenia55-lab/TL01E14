package com.example.tl01examen323020014;

public class Contact {
    private int id;
    private String name;
    private String phone;
    private String image;

    public Contact(int id, String name, String phone, String image) {
        this.id = id;
        this.name = name;
        this.phone = phone;
        this.image = image;
    }

    public Contact(String name, String phone, String image) {
        this.name = name;
        this.phone = phone;
        this.image = image;
    }

    public int getId() { return id; }
    public String getName() { return name; }
    public String getPhone() { return phone; }
    public String getImage() { return image; }

    public void setId(int id) { this.id = id; }
    public void setName(String name) { this.name = name; }
    public void setPhone(String phone) { this.phone = phone; }
    public void setImage(String image) { this.image = image; }
}
