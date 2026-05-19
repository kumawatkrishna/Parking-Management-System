package com.controller;

import java.util.Scanner;

import com.services.Vechale;
import com.services.IMPL.allVechicalePark;

public class UserController {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("========Parking Mangement System======");
		boolean flag = true;
		Vechale parking = new allVechicalePark();
		while(flag) {
			System.out.println("===========================================");
			System.out.println("1.Park Vechicle......! ");
			System.out.println("2.Display All vechicle.....!");
			//System.out.println("3.Display Particular Vechicle.....!");
			System.out.println("3.Search Vechicle park or not.....!");
			System.out.println("4.Total Count of Vechicle......!");
			//System.out.println("6.Count of different Vechicle...!");
			System.out.println("5.Exit vechicle for parking...!");
			System.out.println("6.Exit...!");
			System.out.println("Enter your Choice");
			System.out.println("===============================================");
			int ch = sc.nextInt();
			switch(ch) {
			case 1:
				parking.addvechicle();
				break;
			case 2:
				parking.displayvechicle();
				break;
			case 3:
				parking.searchvechicle();
				break;
			case 4:
				parking.countvechiclesByType();
				break;
			case 5:
				parking.exitVechicle();
				break;
			case 6:
				flag = false;
				System.out.println("Exit");
				break;
				default:
					System.out.println("Invalied choice pls proper choice enter...!");
					break;
				
			}
		}
	}

}
//void addvechicle();
//
//void displayvechicle();
//
//void searchvechicle();
//
//void countvechiclesByType();