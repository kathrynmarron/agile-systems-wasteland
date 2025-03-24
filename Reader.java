package Wasteland;

import java.io.*;
import java.util.ArrayList;


/**@author jbkeown
 * This is a reader and translator class;
 */
public class Reader {
	
	private final static String FILE_NAME = "file_name";
	private final static String FOOD_PRODUCTION = "food_production";
	private final static String WATER_SUPPLY = "water_supply";
	private final static String POWER_GRID = "power_grid";
	private final static String KNOWLEDGE_TECH = "knowledge_tech";
	
	

public static void main (String [] args) {
	
	//readCSV();
	
}
	
public static void readCSV () {
	String line;
	String [] data;
	ArrayList <Property> properties = new ArrayList<>();
	
	
	String propertyName;
	int areaCost;
	String areaDescription;
	int upgradeCost;
	String owner;
	Field field;
	String fieldName;
	int rentBaseCost;
	int rentCost;
	int upgradeStatus;
	int maxRent;
	int maxUpgrades;
	
	
	try {
		BufferedReader reader1 = new BufferedReader (new FileReader(FILE_NAME));
		
		reader1.readLine();
		
		while ((line = reader1.readLine()) != null) {
			
			data = line.split(",");
			propertyName = data[0].isBlank() ? "null" : data[0].trim();
			areaCost = data[1].isBlank() ? null : Integer.parseInt(data[1]);
			areaDescription = data[2].isBlank() ? "null" : data[2].trim();
			upgradeCost = data[3].isBlank() ? null : Integer.parseInt(data[3]);
			owner = data[4].isBlank() ? "null" : data[4].trim();
			fieldName = data[5].isBlank() ? "null" : data[5].trim();
			field = fieldTranslator(fieldName);
			rentBaseCost = data[6].isBlank() ? null : Integer.parseInt(data[6]);
			rentCost = data[7].isBlank() ? null : Integer.parseInt(data[7]);
			upgradeStatus = data[8].isBlank() ? null : Integer.parseInt(data[8]);
			maxRent = data[9].isBlank() ? null : Integer.parseInt(data[9]);
			maxUpgrades = data[10].isBlank() ? null : Integer.parseInt(data[10]);
			
			//Property property = new Property();
			
			//properties.add(property);
			
		}
		
		
	} catch (IOException e) {
		// TODO Auto-generated catch block
		e.printStackTrace();
	}
	
	
	
}


/**
 * 
 * @param fieldName
 * @return
 */
 public static Field fieldTranslator(String fieldName) {
	 Field field;
	 
	 if (fieldName.equalsIgnoreCase(FOOD_PRODUCTION)) {
		 field = Field.FOOD_PRODUCTION;
	 } else if (fieldName.equalsIgnoreCase(WATER_SUPPLY)) {
		 field = Field.WATER_SUPPLY;
	 } else if (fieldName.equalsIgnoreCase(POWER_GRID)) {
		 field = Field.POWER_GRID;	 
	 } else if (fieldName.equalsIgnoreCase(KNOWLEDGE_TECH)) {
		 field = Field.KNOWLEDGE_TECH;
	 } else
		 field = null;
	 
	 return field;
 }
	
}
