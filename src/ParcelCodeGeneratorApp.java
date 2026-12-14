/*
 M Ellison
 ParcelCodeGeneratorApp.java
 Commenced: 08-12-26
*/

/* Software Development CA #2 */

// imports

import java.util.Scanner;

// code body

public class ParcelCodeGeneratorApp{
	public static void main(String[] args){
		
		// declare variables
		String userName = "";
		String destinationTown = "";
		String[] specialCharacters = new String[]{"@", "#", "$", "%", "&", "*"};
		String specialCharacterChoice = "";
		int parcelNumber = 0;
		boolean anotherParcel = true;
		String processChoice = "";
		
		// check input validation
		boolean validLength = false;
		boolean validChars = false;
		boolean validation = false;
		boolean validSpecial = false;
		int letterCount = 0;
		
		// declare and create objects
		ParcelCodeGenerator code;
		code = new ParcelCodeGenerator();
		
		// initialise scanner utility
		Scanner scan = new Scanner(System.in);
		
		// capture & validate user input
		System.out.println("");
		System.out.println("ROCKY MOUNTAIN FREIGHT");
		System.out.println("----------------------\n");
		System.out.println("The Fastest Deliveries in the West!\n");
		
		// loop for Task 1c
		while (anotherParcel == true){
			validation = false;
			validSpecial = false;
			parcelNumber = 0;
			processChoice = "";
		
				// first name
			System.out.println("\nPlease Enter Sender's First Name:");
			
			while (validation == false){
				validation = false;
				validLength = false;
				validChars = true;
				
				userName = scan.nextLine().trim();
				
				if (userName.length() >= 3){
					validLength = true;
					for (int i = 0; i < userName.length(); i++){
						char character = userName.charAt(i);
						
						if ((character >= 'a' && character <= 'z') || (character >= 'A' && character <= 'Z')){
							// valid character - do nothing!
						}
						else{
							validChars = false;
						}
					}
					
					if ((validLength == true) && (validChars == true)){
							validation = true;
					}
					else if (validChars == false){
						System.out.println("\nPlease use letters only when inputting sender's name.\n");
					}
					
				}
				else{
					System.out.println("\nPlease ensure sender's name is three or more characters long.\n");
				}
				
				code.setUserName(userName); // record name
			}
				
				// destination town
			System.out.println("\nEnter Parcel's Destination Town.");
			validation = false;
			
			while (validation == false){
				validation = false;
				validLength = false;
				validChars = true;
				letterCount = 0;
				
				destinationTown = scan.nextLine().trim();
				
				for (int i = 0; i < destinationTown.length(); i++){
					char character = destinationTown.charAt(i);
					
					if ((character >= 'a' && character <= 'z') || (character >= 'A' && character <= 'Z')){
						letterCount++;
					}
				}
				
				if (letterCount >= 2){
					validLength = true;
					for (int i = 0; i < destinationTown.length(); i++){
						char character = destinationTown.charAt(i);
						
						if ((character >= 'a' && character <= 'z') || (character >= 'A' && character <= 'Z') || (character == ' ')){
							// valid character - do nothing!
						}
						else{
							validChars = false;
						}
					}
					
					if ((validLength == true) && (validChars == true)){
						validation = true;
					}
					else if (validChars == false){
						System.out.println("\nPlease use letters only when inputting destination town.\n");
					}
				}
				else{
					System.out.println("\nPlease ensure destination town's name is two or more characters long.\n");
				}
			}
			
			code.setDestinationTown(destinationTown);
			
				// special character
			System.out.println("\nPlease select a special character from a choice of @, #, $, %, & or * for tracking code generation.\n");
			
			while (validSpecial == false){
				specialCharacterChoice = scan.nextLine();
				
				for (int i = 0; i < specialCharacters.length; i++){
					if (specialCharacterChoice.equals(specialCharacters[i])){
						validSpecial = true;
					}
				}
				
				if (validSpecial == false){
					System.out.println("\nInvalid input. Please choose a symbol from @, #, $, %, &, or *.\n");
				}
			}
			
			code.setSpecialCharacterChoice(specialCharacterChoice);
			
				// parcel number
			System.out.println("\nPlease input the parcel number.\n");
			
			while (parcelNumber <= 0){
				parcelNumber = scan.nextInt();
				
				if (parcelNumber <= 0){
					System.out.println("\nPlease enter a positive whole number for parcel tracking.\n");
				}
			}
			
			scan.nextLine();
			
			code.setParcelNumber(parcelNumber);
			
			// display parcel details & print letter count
			System.out.println("");
			System.out.println("Sender: " + userName);
			System.out.println("Destination: " + destinationTown);
			System.out.println("Parcel No.: " + parcelNumber);
			
			// generate & display tracking code
			code.generateTrackingCode();
			System.out.println("Tracking Code: " + code.getTrackingCode());
			
			// display letter count
			System.out.println("No. of Letters in Code: " + code.countCodeLetters());
			
			
			// offer another parcel
			System.out.println("\n\n");
			System.out.println("Would you like to process another parcel? [Yes/No]");
			
			while ((!processChoice.equals("no")) && (!processChoice.equals("yes"))){
				processChoice = scan.nextLine().toLowerCase();
				
				if (processChoice.equals("yes")){
					anotherParcel = true;
				}
				else if (processChoice.equals("no")){
					anotherParcel = false;
				}
				else{
					System.out.println("\nInvalid option. Please answer Yes or No.\n");
				}
			}
		}
	}
}
