package com.uzima.models;

public class PlumbingCharge {
  private int id;
  private String pipeType;
  private double costPerMeter;
  private double outletCost;

  public PlumbingCharge() {
  }

  public PlumbingCharge(int id, String pipeType, double costPerMeter, double outletCost) {
    this.id = id;
    this.pipeType = pipeType;
    this.costPerMeter = costPerMeter;
    this.outletCost = outletCost;
  }

  public int getId() {
    return id;
  }

  public void setId(int id) {
    this.id = id;
  }

  public String getPipeType() {
    return pipeType;
  }

  public void setPipeType(String pipeType) {
    this.pipeType = pipeType;
  }

  public double getCostPerMeter() {
    return costPerMeter;
  }

  public void setCostPerMeter(double costPerMeter) {
    this.costPerMeter = costPerMeter;
  }

  public double getOutletCost() {
    return outletCost;
  }

  public void setOutletCost(double outletCost) {
    this.outletCost = outletCost;
  }

  @Override
  public String toString() {
    return pipeType + " (Ksh/m " + costPerMeter + ")";
  }
}
