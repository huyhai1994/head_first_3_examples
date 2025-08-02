package com.headfirst.chapter12;

import java.io.Serializable;
import java.util.List;

public class Weapon implements Serializable {

    private List<String> detail;

    public Weapon(List<String> detail) {
        this.detail = detail;
    }

    public Weapon() {
    }

    public List<String> getDetail() {
        return detail;
    }

    public void setDetail(List<String> detail) {
        this.detail = detail;
    }
}
