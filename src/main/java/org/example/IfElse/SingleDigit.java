package org.example.IfElse;

import java.util.Scanner;

public class SingleDigit {
        Scanner sc = new Scanner(System.in);
    public void mathOpreation(){
        System.out.println("Ente the number form 1 to 10: ");
        String a=sc.nextLine();
                if(a.equals("1")){
                    System.out.println("One");
                }
                else if(a.equals("2")){
                    System.out.println("Two");
                }
                else if(a.equals("3")){
                    System.out.println("Three");
                }
                else if(a.equals("4")){
                    System.out.println("Four");
                }
                else if(a.equals("5")){
                    System.out.println("Five");
                }
                else if(a.equals("6")){
                    System.out.println("Six");
                }
                else if(a.equals("7")){
                    System.out.println("Seven");
                }
                else if(a.equals("8")){
                    System.out.println("Eight");
                }
                else if(a.equals("9")){
                    System.out.println("Nine");
                }
                else if(a.equals("10")){
                    System.out.println("Ten");
        }

    }
    public void mathOpreation2(){
        System.out.println("Ente the number: ");
        String a=sc.nextLine();
        if(a.equals("1,10,100,1000")){
            System.out.println("unit,ten,hundred,thousand");
        }
        else if(a.equals("1")){
            System.out.println("unit");
        }
        else if(a.equals("10")){
            System.out.println("ten");
        }
        else if(a.equals("100")){
            System.out.println("hundred");
        }
        else if(a.equals("1000")){
            System.out.println("thousand");
        }
        else{
            System.out.println("Please enter a valid number");
        }

    }
}
