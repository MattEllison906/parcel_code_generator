/*
 M Ellison
 ParcelCodeGenerator.java
 Commenced: 8-12-26
*/

/* Software Development CA #2 */

public class ParcelCodeGenerator{
	
	// declare variables
	private String userName;
	private String destinationTown;
	private StringBuilder townLetters;
	private String specialCharacterChoice;
	private int parcelNumber;
	private char[] vowels;
	private StringBuilder withSpecialChars;
	private String senderPrefix;
	private String trackingCode;
	private int sumParcelNo;
	private String parcelDigits;
	private int letterCount;
	
	// constructor
	public ParcelCodeGenerator(){
		userName = "";
		destinationTown = "";
		townLetters = new StringBuilder();
		specialCharacterChoice = "";
		parcelNumber = 0;
		vowels = new char[] {'a', 'e', 'i', 'o', 'u'};
		withSpecialChars = new StringBuilder();
		senderPrefix = "";
		trackingCode = "";
		sumParcelNo = 0;
		parcelDigits = "";
		letterCount = 0;
	}
	
	// set methods
	public void setUserName(String userName){
		this.userName = userName;
	}
	
	public void setDestinationTown(String destinationTown){
		this.destinationTown = destinationTown;
	}

	public void setSpecialCharacterChoice(String specialCharacterChoice){
		this.specialCharacterChoice = specialCharacterChoice;
	}
	
	public void setParcelNumber(int parcelNumber){
		this.parcelNumber = parcelNumber;
	}
	
	// compute methods
	
		// generate tracking code per Section 1a
	public void generateTrackingCode(){
		
		// reset StringBuilders for subsequent parcels
		townLetters = new StringBuilder();
		withSpecialChars = new StringBuilder();
		
		// render in lower case
		destinationTown = destinationTown.toLowerCase();
		
		// remove spaces from town name
		for (int i = 0; i < destinationTown.length(); i++){
			if (destinationTown.charAt(i) != ' '){
				townLetters.append(destinationTown.charAt(i));
			}
		}
		
		destinationTown = townLetters.toString();
		
		// insert special characters per Student ID 0 - 3 Rule (before every vowel)
		for (int i = 0; i < destinationTown.length(); i++){
			for (int j = 0; j < vowels.length; j++){
				if (destinationTown.charAt(i) == vowels[j]){
						withSpecialChars.append(specialCharacterChoice);
				}
			}
			withSpecialChars.append(destinationTown.charAt(i));
		}
		
		destinationTown = withSpecialChars.toString();
		
		// convert first three letters of sender's name to upper case
		String senderPrefix = userName.substring(0, 3).toUpperCase();
		
		// concatenate name prefix + special character + town
		trackingCode = senderPrefix + specialCharacterChoice + destinationTown;
		
		// calculate sum of digits of parcel number
		parcelDigits = "" + parcelNumber;
		sumParcelNo = 0;
		
		for (int i = 0; i < parcelDigits.length(); i++){
			sumParcelNo = sumParcelNo + Integer.parseInt(parcelDigits.substring(i, i + 1));
		}
		
		// finalise tracking code
		trackingCode = trackingCode + "-" + sumParcelNo;
	}
	
		// count letters in tracking code & return integer
	public int countCodeLetters(){
		letterCount = 0;
		
		for (int i = 0; i < trackingCode.length(); i++){
			char character = trackingCode.charAt(i);
			
			if ((character >= 'a' && character <= 'z') || (character >= 'A' && character <= 'Z')){
				letterCount++;
			}
		}
		
		return letterCount;
	}
	
	// get methods
	public String getTrackingCode(){
		return trackingCode;
	}
}
