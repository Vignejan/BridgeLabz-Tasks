package org.example;

import org.example.IfElse.Services;

import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        System.out.println("Ente the number form 1 to 10: ");
        Scanner sc = new Scanner(System.in);
        String a=sc.nextLine();
        Services s=new Services();
        s.mathOpreation(a);



    }
}