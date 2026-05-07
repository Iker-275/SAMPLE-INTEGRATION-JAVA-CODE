/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.products;




public class ProductModel {

    private String _id;
    private String name;
    private double price;
    private boolean featured;
    private String company;

    // Empty Constructor
    public ProductModel() {
    }

    // Constructor without ID
    public ProductModel(String name, double price, boolean featured, String company) {
        this.name = name;
        this.price = price;
        this.featured = featured;
        this.company = company;
    }

    // Full Constructor
    public ProductModel(String _id, String name, double price, boolean featured, String company) {
        this._id = _id;
        this.name = name;
        this.price = price;
        this.featured = featured;
        this.company = company;
    }

    // GETTERS AND SETTERS

    public String get_id() {
        return _id;
    }

    public void set_id(String _id) {
        this._id = _id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public boolean isFeatured() {
        return featured;
    }

    public void setFeatured(boolean featured) {
        this.featured = featured;
    }

    public String getCompany() {
        return company;
    }

    public void setCompany(String company) {
        this.company = company;
    }

    // toString Method
    @Override
    public String toString() {
        return "Product{" +
                "_id='" + _id + '\'' +
                ", name='" + name + '\'' +
                ", price=" + price +
                ", featured=" + featured +
                ", company='" + company + '\'' +
                '}';
    }
}