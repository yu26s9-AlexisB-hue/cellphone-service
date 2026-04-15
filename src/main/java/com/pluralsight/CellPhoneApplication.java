package com.pluralsight;
import java.util.Scanner;
import com.pluralsight.CellPhone;

public class CellPhoneApplication {
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);
        //Prompting the user.
        System.out.print("What is your serial number? ");
        long seriNum = scanner.nextLong();
        scanner.nextLine();
        System.out.print("What model is the phone? ");
        String ModNum = scanner.nextLine();
        System.out.print("Who is the carrier? ");
        String Carr = scanner.nextLine();
        System.out.print("What is the phone number? ");
        String PHNum = scanner.nextLine();
        System.out.print("Who is the owner of the phone? ");
        String Owner = scanner.nextLine();

        //making sense of the information.
        CellPhone cellPhone = new CellPhone();

        cellPhone.setSerialNumber(seriNum);
        cellPhone.setModelName(ModNum);
        cellPhone.setCarrier(Carr);
        cellPhone.setPhoneNumber(PHNum);
        cellPhone.setOwnerName(Owner);

        System.out.println(cellPhone.getSerialNumber());
        System.out.println(cellPhone.getModelName());
        System.out.println(cellPhone.getCarrier());
        System.out.println(cellPhone.getPhoneNumber());
        System.out.println(cellPhone.getOwnerName());
    }
}
