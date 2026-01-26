package com.uzima.models;

/**
 * Is a model class to store data individually of the client from the Dao
 * 
 * @author Kelly
 */
public class DrillingType {
  private int id;
  private String name;
  private double downPayment;

  public DrillingType() {
  }

  public DrillingType(int id, String name, double downPayment) {
    this.id = id;
    this.name = name;
    this.downPayment = downPayment;
  }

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

  public double getDownPayment() {
    return downPayment;
  }

  public void setDownPayment(double downPayment) {
    this.downPayment = downPayment;
  }

  @Override
  public String toString() {
    return name + " (Ksh " + downPayment + ")";
  }
}
