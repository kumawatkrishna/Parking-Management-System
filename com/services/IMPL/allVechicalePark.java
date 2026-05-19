package com.services.IMPL;

import java.util.Scanner;

import com.model.Parking;
import com.services.Vechale;

public class allVechicalePark implements Vechale {
	Scanner sc = new Scanner(System.in);
	Parking[] parkingspace = new Parking[50];
	boolean isVehicleParked = false;
	int count = 0;
	int countCar = 0;
	int countBike = 0;
	int countAuto = 0;
	boolean flag = true;

	@Override
	public void addvechicle() {

		System.out.println("Enter vechale to park....");
		int n = sc.nextInt();

		if (n <= parkingspace.length) {

			for (int i = 0; i < n; i++) {

				Parking parking = new Parking();

				System.out.println("Enter vechical number : ");
				String number = sc.next();
				parking.setVnumber(number);

				System.out.println("Enter vechicale type : ");
				String vtype = sc.next();
				parking.setVtype(vtype);

				sc.nextLine();

				System.out.println("Enter Owner Name : ");
				String name = sc.nextLine();
				parking.setOwnerName(name);

				parkingspace[i] = parking;
				isVehicleParked = true;
				count++;
			}

		} else {
			System.out.println("Parking space not available pls wait some time...");
		}
	}

	@Override
	public void displayvechicle() {
		if (isVehicleParked) {
			for (int i = 0; i < count; i++) {
				System.out.println(parkingspace[i]);
			}

		} else {
			System.out.println("Parking is empty.....!");
		}

	}
//	for (Parking parking : parkingspace) {
//	System.out.println(parking);
//}

	@Override
	public void searchvechicle() {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter vechicle number : ");
		String num = sc.next();

		boolean found = false;

		for (int i = 0; i < count; i++) {
			if (parkingspace[i].getVnumber().equals(num)) {
				System.out.println("Vechicle are found : " + parkingspace[i]);
				found = true;
				break;
			}
		}

		if (!found) {
			System.out.println("Vechicle is not park...!");
		}
	}

	@Override
	public void countvechiclesByType() {

		Scanner sc = new Scanner(System.in);

		if (isVehicleParked) {

			for (int i = 0; i < count; i++) {

				if (parkingspace[i] != null) {

					if (parkingspace[i].getVtype().equalsIgnoreCase("car")) {

						countCar++;

					} else if (parkingspace[i].getVtype().equalsIgnoreCase("bike")) {

						countBike++;

					} else if (parkingspace[i].getVtype().equalsIgnoreCase("auto")) {

						countAuto++;
					}
				}
			}

		} else {
			System.out.println("Parking is empty.....!");

		}

		boolean flag = true;

		while (flag) {

			System.out.println("1.Count of Bike..!");
			System.out.println("2.Count of Car..!");
			System.out.println("3.Count of Auto");
			System.out.println("4.Count of all Vehicles");
			System.out.println("5.Exit");
			System.out.println("Enter your choice....!");

			int ch = sc.nextInt();

			switch (ch) {

			case 1:
				System.out.println("Count of Bike : " + countBike);
				break;

			case 2:
				System.out.println("Count of Car : " + countCar);
				break;

			case 3:
				System.out.println("Count of Auto : " + countAuto);
				break;

			case 4:
				System.out.println("Count of all Vehicles : " + count);
				break;

			case 5:
				flag = false;
				break;

			default:
				System.out.println("Invalid choice pls try again...!");
			}
		}
	}

	@Override
	public void exitVechicle() {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter vechicle number : ");
		String num = sc.next();
		boolean found = false;

		for (int i = 0; i < count; i++) {
			if (parkingspace[i].getVnumber().equals(num)) {
				 parkingspace[i]=null;
				 System.out.println("Vechicle exit ");
				found = true;
				break;
			}
		}

		if (!found) {
			System.out.println("Vechicle is not park...!");
		}
	}
		
	

}
