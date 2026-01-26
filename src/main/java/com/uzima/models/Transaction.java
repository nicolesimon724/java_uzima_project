package com.uzima.models;

import java.time.LocalDateTime;

public class Transaction {
  private int id;
  private int clientId;
  private Integer drillingTypeId;
  private Integer pumpTypeId;
  private Integer tankChargeId;
  private Integer plumbingId;
  private int depthM;
  private int heightM;
  private double pipeLengthM;
  private double pipeDiameterIn;
  private int outlets;
  private double surveyFee;
  private double localAuthorityFee;
  private LocalDateTime createdAt;

  public Transaction() {
  }

  public int getId() {
    return id;
  }

  public void setId(int id) {
    this.id = id;
  }

  public int getClientId() {
    return clientId;
  }

  public void setClientId(int clientId) {
    this.clientId = clientId;
  }

  public Integer getDrillingTypeId() {
    return drillingTypeId;
  }

  public void setDrillingTypeId(Integer drillingTypeId) {
    this.drillingTypeId = drillingTypeId;
  }

  public Integer getPumpTypeId() {
    return pumpTypeId;
  }

  public void setPumpTypeId(Integer pumpTypeId) {
    this.pumpTypeId = pumpTypeId;
  }

  public Integer getTankChargeId() {
    return tankChargeId;
  }

  public void setTankChargeId(Integer tankChargeId) {
    this.tankChargeId = tankChargeId;
  }

  public Integer getPlumbingId() {
    return plumbingId;
  }

  public void setPlumbingId(Integer plumbingId) {
    this.plumbingId = plumbingId;
  }

  public int getDepthM() {
    return depthM;
  }

  public void setDepthM(int depthM) {
    this.depthM = depthM;
  }

  public int getHeightM() {
    return heightM;
  }

  public void setHeightM(int heightM) {
    this.heightM = heightM;
  }

  public double getPipeLengthM() {
    return pipeLengthM;
  }

  public void setPipeLengthM(double pipeLengthM) {
    this.pipeLengthM = pipeLengthM;
  }

  public double getPipeDiameterIn() {
    return pipeDiameterIn;
  }

  public void setPipeDiameterIn(double pipeDiameterIn) {
    this.pipeDiameterIn = pipeDiameterIn;
  }

  public int getOutlets() {
    return outlets;
  }

  public void setOutlets(int outlets) {
    this.outlets = outlets;
  }

  public double getSurveyFee() {
    return surveyFee;
  }

  public void setSurveyFee(double surveyFee) {
    this.surveyFee = surveyFee;
  }

  public double getLocalAuthorityFee() {
    return localAuthorityFee;
  }

  public void setLocalAuthorityFee(double localAuthorityFee) {
    this.localAuthorityFee = localAuthorityFee;
  }

  public LocalDateTime getCreatedAt() {
    return createdAt;
  }

  public void setCreatedAt(LocalDateTime createdAt) {
    this.createdAt = createdAt;
  }
}
