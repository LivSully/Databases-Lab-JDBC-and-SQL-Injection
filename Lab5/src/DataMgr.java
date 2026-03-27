import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Scanner;

//#2
public class DataMgr {
    String userName;
    String password;
    Connection mealPlanningConnection;
    Connection arcadeConnection;

    DataMgr(Scanner userInformation) {
        System.out.println("Enter username and password:");
        // String input
        userName = userInformation.nextLine();
        password = userInformation.nextLine();
        mealPlanningConnection = getMySQLConnection("MealPlanning", userName, password);
        arcadeConnection = getMySQLConnection("ArcadeGames", userName, password);
    }

    static Connection getMySQLConnection(String databaseName, String user, String password) {
        try {
            return DriverManager.getConnection("jdbc:mysql://localhost:3306/" + databaseName, user, password);
        } catch (SQLException exception) {
            System.out.println("Failed to connect to the database" + exception.getMessage());
            return null;
        }
    }
}
