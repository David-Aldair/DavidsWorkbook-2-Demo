package com.pluralsight;

public class PaersingStrings {

    public static void main(String[] args) {

        //this is an example product code
        String productCode = "ACME-12213";

        //what position is the dash in?
        int dashPosition = productCode.indexOf("-");


        //get just the vendor
        String vendor = productCode.substring(0, dashPosition);
        System.out.println(vendor);

        //just get the productNum
        String productNum = productCode.substring(dashPosition + 1);
        System.out.println(productNum);
    }
}