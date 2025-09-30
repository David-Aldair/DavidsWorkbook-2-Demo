package com.pluralsight;

public class Strings {

    public static void main(String[] args) {

        String myFirstString = "Big Tex says \"Howdy\"!!!";
        System.out.println(myFirstString);

        String mySecondString = "Big Tex \nsays Howdy!!!";
        System.out.println(mySecondString);

        String myThirdString = "Big Tex \rsays Howdy!!!";
        System.out.println(myThirdString);

        String stringOne = "Aldair";
        String stringTwo = "David";
        String stringThree = "     Howdy     ";

        if(stringOne.equals("aldair")){
            System.out.println("We have a match!");
        }

        if(stringOne.equalsIgnoreCase("Aldair")){
            System.out.println("We have a case sensitive match");
        }

        //asking the length of the string
        System.out.println("The length of the string is: " + stringTwo.length());

        //trimming the spaces between the string
        System.out.println("We have removed the spaces from the string!" + stringThree.trim());

        //testing what stringOne starts with
        if(stringOne.startsWith("al"));

    }
}
