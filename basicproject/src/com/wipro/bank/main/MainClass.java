package com.wipro.bank.main;

import java.util.Scanner;
import com.wipro.bank.service.BankService;

public class MainClass {
    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            int tenure = sc.nextInt();
            float principle = sc.nextFloat();
            int age = sc.nextInt();
            String gender = sc.next();

            BankService bs = new BankService();
            bs.calculate(principle, tenure, age, gender);
        }
    }
}
