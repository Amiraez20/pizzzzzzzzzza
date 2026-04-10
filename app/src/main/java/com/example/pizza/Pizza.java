package com.example.pizza;
public class Pizza {
    private long pi_id;
    private String type;
    private double price;
    private int pic;
    private String time;
    private String ingr;
    private String desc;
    private String steps;
    public Pizza(long id, String type, double price, int pic, String time,
                 String ingr, String desc, String steps) {
        this.pi_id = id;
        this.type = type;
        this.price = price;
        this.pic = pic;
        this.time = time;
        this.ingr = ingr;
        this.desc = desc;
        this.steps = steps;
    }
    public long getId() { return pi_id; }
    public String getNom() { return type; }
    public void setNom(String name) { this.type = name; }
    public double getPrix() { return price; }
    public void setPrix(double price) { this.price = price; }
    public int getImageRes() { return pic; }
    public void setImageRes(int picture) { this.pic = picture; }
    public String getDuree() { return time; }
    public void setDuree(String duration) { this.time = duration; }
    public String getIngredients() { return ingr; }
    public void setIngredients(String ingredients) { this.ingr = ingredients; }
    public String getDescription() { return desc; }
    public void setDescription(String description) { this.desc = description; }
    public String getEtapes() { return steps; }
    public void setEtapes(String steps) { this.steps = steps; }
    @Override
    public String toString() {
        return type + " : " + price + " $";
    }
}
