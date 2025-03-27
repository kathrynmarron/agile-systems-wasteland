package monopolyFour.src.wasteland;

import java.io.*;
import java.util.ArrayList;

/**
 * Reads the game board from a CSV and sets up the tile list.
 */
public class Reader {

    private final static String FILE_NAME = "GameBoard[1].csv";
    private final static String FOOD_PRODUCTION = "food_production";
    private final static String WATER_SUPPLY = "water_supply";
    private final static String POWER_GRID = "power_grid";
    private final static String KNOWLEDGE_TECH = "knowledge_tech";
    
    public static ArrayList<Tile> tiles = readCSV();
    public static ArrayList<Tile> board = setupBoard(tiles);

    public static void main(String[] args) {
        displayBoard(board);
    }

    public static ArrayList<Tile> readCSV() {
        String line;
        String[] data;
        ArrayList<Tile> tiles = new ArrayList<>();

        try (BufferedReader reader = new BufferedReader(new FileReader(FILE_NAME))) {
            reader.readLine(); // Skip header

            while ((line = reader.readLine()) != null) {
                data = line.split(",");

                String propertyName = data[0].trim();
                int areaCost = Integer.parseInt(data[1].trim());
                String areaDescription = data[2].trim();
                int upgradeCost = Integer.parseInt(data[3].trim());
                String fieldName = data[5].trim();
                Field field = fieldTranslator(fieldName);
                int rentBaseCost = Integer.parseInt(data[6].trim());
                int rentCost = Integer.parseInt(data[7].trim());
                int upgradeStatus = Integer.parseInt(data[8].trim());
                int maxRent = Integer.parseInt(data[9].trim());
                int maxUpgrades = Integer.parseInt(data[10].trim());

                // Pass all arguments into the Property constructor
                tiles.add(new Property(propertyName, true, areaCost, areaDescription, upgradeCost, field, rentBaseCost, rentCost, upgradeStatus, maxRent, maxUpgrades));

            }
        } catch (IOException e) {
            e.printStackTrace();
        }
        return tiles;
    }


    public static ArrayList<Tile> setupBoard(ArrayList<Tile> tiles) {
        int boardSize = tiles.size() + 2; // Extra spaces for Go and Free Parking
        ArrayList<Tile> board = new ArrayList<>();

        // Initialize board
        for (int i = 0; i < boardSize; i++) {
            board.add(null);
        }

        // Add special tiles
        board.set(0, new FreeTile("Go"));
        board.set(5, new FreeTile("Free Parking"));

        // Fill remaining tiles while skipping index 5
        int boardIndex = 1;
        for (Tile tile : tiles) {
            if (boardIndex == 5) {
                boardIndex++;
            }
            board.set(boardIndex, tile);
            boardIndex++;
        }

        return board;
    }

    public static void displayBoard(ArrayList<Tile> board) {
        System.out.println("Board Setup:");
        for (int i = 0; i < board.size(); i++) {
            if (board.get(i) != null) {
                System.out.println("Index " + (i+1) + ": " + board.get(i).getAreaName());
            } else {
                System.out.println("Index " + i + ": Empty");
            }
        }
    }

    public static Field fieldTranslator(String fieldName) {
        return switch (fieldName.toLowerCase()) {
            case FOOD_PRODUCTION -> Field.FOOD_PRODUCTION;
            case WATER_SUPPLY -> Field.WATER_SUPPLY;
            case POWER_GRID -> Field.POWER_GRID;
            case KNOWLEDGE_TECH -> Field.KNOWLEDGE_TECH;
            default -> Field.WATER_SUPPLY;
        };
    }
}
