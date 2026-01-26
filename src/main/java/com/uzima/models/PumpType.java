package com.uzima.models;

/**
 * Model Class to PumpDao to get info from server
 * 
 * @author Kelly
 */
public class PumpType {
  private int id;
  private String name;
  private double baseCost;

  public PumpType() {
  }

  public PumpType(int id, String name, double baseCost) {
    this.id = id;
    this.name = name;
    this.baseCost = baseCost;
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

  public double getBaseCost() {
    return baseCost;
  }

  public void setBaseCost(double baseCost) {
    this.baseCost = baseCost;
  }

  @Override
  public String toString() {
    return name + " (Ksh " + baseCost + ")";
  }
}
