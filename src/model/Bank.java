package model;

import java.io.Serializable;

/**
 * Lop Bank - dai dien cho ngan hang, chua thong tin co ban.
 */
public class Bank implements Serializable {

    private int code;
    private String name;
    private String address;

    public Bank() {
    }

    public Bank(int code, String name, String address) {
        this.code = code;
        this.name = name;
        this.address = address;
    }

    public int getCode() {
        return code;
    }

    public void setCode(int code) {
        this.code = code;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    @Override
    public String toString() {
        return "Bank{code=" + code + ", name='" + name + "', address='" + address + "'}";
    }
}
