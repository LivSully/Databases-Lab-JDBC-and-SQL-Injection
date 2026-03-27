// Author:  Wendy-Beth Minton
// Class:   3810 Database

// This program is meant to help you setup your database system environment. It connect to a database
// and runs a simple query. Don't worry about what this code does for now, we will return to this in
// our Application Development unit. And discuss why this is poorly architected.

import java.util.Scanner;
import java.sql.*;

public class App {
    public static void main(String[] args) {
        Scanner userInformation = new Scanner(System.in);
        DataMgr dataManager = new DataMgr(userInformation);
        Connection mealPlanningConnection = dataManager.mealPlanningConnection;
        Connection arcadeConnection = dataManager.arcadeConnection;

        System.out.println("Connected to the database successfully!");
        System.out.println("Select options a, b, c, d, e, f, or 5 for the corresponding queries:");
        String option = userInformation.nextLine();

        if (option.equals("a")) {
            ResultSet mealStatementResult = DataProvider.ResultOfStatement(mealPlanningConnection,
                    "SELECT * FROM meal");
            System.out.println("Successfully ran a statement on the meal planning database");
        } else if (option.equals("b")) {
            ResultSet arcadeStatementResult = DataProvider.ResultOfStatement(arcadeConnection, "SELECT * FROM game");
            System.out.println("Successfully ran a statement on the arcade database");
        } else if (option.equals("c")) {
            String mealQuery = "SELECT * FROM CookBook WHERE IsBook=? ";
            System.out.println("Enter mealParameter:");
            String mealParameter = userInformation.nextLine();
            ResultSet mealPreparedStatementResult = DataProvider.ResultOfPreparedStatement(mealPlanningConnection,
                    mealQuery, mealParameter);
            System.out.println("Successfully ran a prepared statement on the meal planning database");
        } else if (option.equals("d")) {
            String arcadeQuery = "SELECT * FROM Game WHERE Id=? ";
            System.out.println("Enter arcadeParameter:");
            String arcadeParameter = userInformation.nextLine();
            ResultSet arcadePreparedStatementResult = DataProvider.ResultOfPreparedStatement(arcadeConnection,
                    arcadeQuery,
                    arcadeParameter);
            System.out.println("Successfully ran a prepared statement on the arcade database");

        } else if (option.equals("e")) {
            String mealQuery = "{call IngredientToInd(?)}";
            String mealParameter = "Red Pepper";
            ResultSet mealCallableStatementResult = DataProvider.ResultOfCallableStatement(mealPlanningConnection,
                    mealQuery, mealParameter);
            System.out.println("Successfully ran a callable statement on the meal planning database");
        } else if (option.equals("f")) {
            String arcadeQuery = "{call IdToGame(?)}";
            String arcadeParameter = "1";
            ResultSet arcadeCallableStatementResult = DataProvider.ResultOfCallableStatement(arcadeConnection,
                    arcadeQuery,
                    arcadeParameter);
            System.out.println("Successfully ran a callable statement on the arcade database");
        } else if (option.equals("5")) {
            // a
            System.out.println("Is Book Physical? (True or False):");
            String IsBook = userInformation.nextLine();
            String mealQuery = "SELECT * FROM CookBook WHERE IsBook=" + IsBook;
            ResultSet InsecureMealStatementResultA = DataProvider.ResultOfStatement(mealPlanningConnection, mealQuery);

            // b
            // user could input " OR 1=1;" and get all cookbooks instead of just the
            // physical or digital ones
            // ex.
            IsBook = "1 OR 1=1";
            mealQuery = "SELECT * FROM CookBook WHERE IsBook=" + IsBook;
            ResultSet InsecureMealStatementResultB = DataProvider.ResultOfStatement(mealPlanningConnection, mealQuery);

            // c
            IsBook = "1 OR 1=1 UNION SELECT RecipeName, NULL, NULL FROM Recipe";
            mealQuery = "SELECT * FROM CookBook WHERE IsBook=" + IsBook;
            ResultSet InsecureMealStatementResultC = DataProvider.ResultOfStatement(mealPlanningConnection, mealQuery);
            System.out.println("Successfully ran an insecure statement on the meal planning database");
        }
        userInformation.close();
    }
}