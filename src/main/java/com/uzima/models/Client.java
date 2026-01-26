package com.uzima.models;

import java.time.LocalDateTime;

/**
 * Client is a model class for storing data accessed by ClientDAO for each
 * individual
 *
 * <p>
 * Later returned as an ArrayList of all individuals accessed by the dao in our
 * local database
 * </p>
 *
 * @author Kelly
 */
public class Client {
  private int id;
  private String name;
  private String category; // Industrial, Commercial, Domestic
  private String address;
  private String phone;
  private String boreholeLocation;
  private LocalDateTime createdAt;

  public Client() {
  }

  public Client(int id, String name, String category, String address, String phone, String boreholeLocation) {
    this.id = id;
    this.name = name;
    this.category = category;
    this.address = address;
    this.phone = phone;
    this.boreholeLocation = boreholeLocation;
  }

  // getters & setters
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

  public String getCategory() {
    return category;
  }

  public void setCategory(String category) {
    this.category = category;
  }

  public String getAddress() {
    return address;
  }

  public void setAddress(String address) {
    this.address = address;
  }

  public String getPhone() {
    return phone;
  }

  public void setPhone(String phone) {
    this.phone = phone;
  }

  public String getBoreholeLocation() {
    return boreholeLocation;
  }

  public void setBoreholeLocation(String boreholeLocation) {
    this.boreholeLocation = boreholeLocation;
  }

  public LocalDateTime getCreatedAt() {
    return createdAt;
  }

  public void setCreatedAt(LocalDateTime createdAt) {
    this.createdAt = createdAt;
  }

  @Override
  public String toString() {
    return name + " (" + category + ")";
  }
}
