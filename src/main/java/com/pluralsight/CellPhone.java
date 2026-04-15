package com.pluralsight;

public class CellPhone {
    private String ownerName;
    private String phoneNumber;
    private String carrier;
    private String modelName;
    private long SerialNumber;

    public CellPhone(String ownerName,String phoneNumber,String carrier,String modelName, long serialNumber){
       this.ownerName = " ";
       this.phoneNumber = " ";
       this.carrier = " ";
       this.modelName = " ";
       this.SerialNumber = 0;
    }
    public long getSerialNumber(){
        return this.SerialNumber;
    }

    public String getModelName(){
        return this.modelName;
    }

    public String getCarrier(){
        return this.carrier;
    }

    public String getPhoneNumber(){
        return this.phoneNumber;
    }

    public String getOwnerName(){
        return this.ownerName;
    }
}
