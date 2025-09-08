package com.mycompany.demoweb.model;

import java.math.BigDecimal;

public class Food {
    private Integer id;
    private String name;
    private BigDecimal price;
    private String note;

    public Food() {}

    public Food(Integer id, String name, BigDecimal price, String note) {
        this.id = id;
        this.name = name;
        this.price = price;
        this.note = note;
    }

    public Food(String name, BigDecimal price, String note) {
        this(null, name, price, note);
    }

    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public BigDecimal getPrice() { return price; }
    public void setPrice(BigDecimal price) { this.price = price; }

    public String getNote() { return note; }
    public void setNote(String note) { this.note = note; }
}
