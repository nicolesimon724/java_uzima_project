package com.uzima.models;

public class TankCharge {
  private int id;
  private int capacityLitres;
  private double cost;

  public TankCharge() {
  }

  public TankCharge(int id, int capacityLitres, double cost) {
    this.id = id;
    this.capacityLitres = capacityLitres;
    this.cost = cost;
  }

  public int getId() {
    return id;
  }

  public void setId(int id) {
    this.id = id;
  }

  public int getCapacityLitres() {
    return capacityLitres;
  }

  public void setCapacityLitres(int capacityLitres) {
    this.capacityLitres = capacityLitres;
  }

  public double getCost() {
    return cost;
  }

  public void setCost(double cost) {
    this.cost = cost;
  }

  @Override
  public String toString() {
    return capacityLitres + "L - Ksh " + cost;
  }
}
