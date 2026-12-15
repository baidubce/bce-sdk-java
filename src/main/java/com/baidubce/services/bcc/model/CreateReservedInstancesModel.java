package com.baidubce.services.bcc.model;


import java.time.LocalDateTime;


public class CreateReservedInstancesModel {

    public String getReservedInstanceName() {
        return reservedInstanceName;
    }

    public void setReservedInstanceName(String reservedInstanceName) {
        this.reservedInstanceName = reservedInstanceName;
    }

    private String reservedInstanceName;

    public int getInstanceCount() {
        return instanceCount;
    }

    public void setInstanceCount(int instanceCount) {
        this.instanceCount = instanceCount;
    }

    private String offeringType;

    private int instanceCount;

    public String getOfferingType() {
        return offeringType;
    }

    public void setOfferingType(String offeringType) {
        this.offeringType = offeringType;
    }

    public int getReservedInstanceCount() {
        return reservedInstanceCount;
    }

    public void setReservedInstanceCount(int reservedInstanceCount) {
        this.reservedInstanceCount = reservedInstanceCount;
    }

    public int getReservedInstanceTime() {
        return reservedInstanceTime;
    }

    public void setReservedInstanceTime(int reservedInstanceTime) {
        this.reservedInstanceTime = reservedInstanceTime;
    }

    public String getEhcClusterId() {
        return ehcClusterId;
    }

    public void setEhcClusterId(String ehcClusterId) {
        this.ehcClusterId = ehcClusterId;
    }

    public LocalDateTime getEffectiveTime() {
        return effectiveTime;
    }

    public void setEffectiveTime(LocalDateTime effectiveTime) {
        this.effectiveTime = effectiveTime;
    }

    public boolean isAutoRenew() {
        return autoRenew;
    }

    public void setAutoRenew(boolean autoRenew) {
        this.autoRenew = autoRenew;
    }

    public int getAutoRenewTime() {
        return autoRenewTime;
    }

    public void setAutoRenewTime(int autoRenewTime) {
        this.autoRenewTime = autoRenewTime;
    }

    private int reservedInstanceCount;

    public String getReservedInstanceTimeUnit() {
        return reservedInstanceTimeUnit;
    }

    public void setReservedInstanceTimeUnit(String reservedInstanceTimeUnit) {
        this.reservedInstanceTimeUnit = reservedInstanceTimeUnit;
    }

    public String getAutoRenewTimeUnit() {
        return autoRenewTimeUnit;
    }

    public void setAutoRenewTimeUnit(String autoRenewTimeUnit) {
        this.autoRenewTimeUnit = autoRenewTimeUnit;
    }

    private int reservedInstanceTime;

    private String reservedInstanceTimeUnit;

    private String autoRenewTimeUnit;

    private int autoRenewTime;

    private boolean autoRenew;

    private LocalDateTime effectiveTime;

    private String ehcClusterId;


}
