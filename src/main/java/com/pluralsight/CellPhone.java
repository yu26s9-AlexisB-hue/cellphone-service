package com.pluralsight;

public class CellPhone {
    private String ownerName;
    private String phoneNumber;
    private String carrier;
    private String modelName;
    private long serialNumber;

//    public CellPhone(String ownerName,String phoneNumber,String carrier,String modelName, long serialNumber){
//       this.ownerName = " ";
//       this.phoneNumber = " ";
//       this.carrier = " ";
//       this.modelName = " ";
//       this.serialNumber = 0;
//
//    //Getting and Setting info for serial numbers.
//    }


    public CellPhone(){
        this.ownerName = " ";
        this.phoneNumber = " ";
        this.carrier = " ";
        this.modelName = " ";
        this.serialNumber = 0;

        //Getting and Setting info for serial numbers.
    }

    public long getSerialNumber(){
        return this.serialNumber;
    }
    public void setSerialNumber(long serialNumber){
        this.serialNumber = serialNumber;
    }

    //Getting and Setting info for Model Name
    public String getModelName(){
        return this.modelName;
    }
    public void setModelName(String modelName){
        this.modelName = modelName;
    }

    //Getting and Setting info for Carriers
    public String getCarrier(){
        return this.carrier;
    }
    public void setCarrier(String carrier){
        this.carrier = carrier;
    }

    //Getting and Setting info for Phone Numbers.
    public String getPhoneNumber(){
        return this.phoneNumber;
    }
    public void setPhoneNumber(String phoneNumber){
        this.phoneNumber = phoneNumber;
    }

    //Getting and Setting info for serial numbers
    public String getOwnerName(){
        return this.ownerName;
    }
    public void setOwnerName(String ownerName){
        this.ownerName = ownerName;
    }
}
