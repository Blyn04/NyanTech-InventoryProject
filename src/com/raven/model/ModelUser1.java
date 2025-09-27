package com.raven.model;

import javax.swing.Icon;
import javax.swing.ImageIcon;

public class ModelUser1 {

    public String getName() {
        return Name;
    }

    public void setName(String Name) {
        this.Name = Name;
    }

    public String getAddress() {
        return Address;
    }

    public void setAddress(String Address) {
        this.Address = Address;
    }
    
    public String getNumber() {
        return Number;
    }

    public void setNumber(String Number) {
        this.Number = Number;
    }
    
    public String getEmail() {
        return Email;
    }

    public void setEmail(String Email) {
        this.Email = Email;
    }

    public ModelUser1(String Name, String Address, String Number, String Email) {
        this.Name = Name;
        this.Address = Address;
        this.Number = Number;
        this.Email = Email;
    }

    public ModelUser1() {
    }

    
    private String Name;
    private String Address;
    private String Number;
    private String Email;
}
