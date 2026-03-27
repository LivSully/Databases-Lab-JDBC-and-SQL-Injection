import java.sql.*;

//#3
public class DataProvider {
    static ResultSet ResultOfStatement(Connection conn, String query) {
        try {
            Connection myConnection = conn;
            if (myConnection == null) {
                System.out.println("Failed to get a connection, cannot execute query");
                return null;
            }

            Statement myStatement = myConnection.createStatement();
            ResultSet myRelation = myStatement.executeQuery(query);
            return myRelation;
        } catch (Exception exception) {
            System.out.println("Failed to get the data from the database" + exception.getMessage());
            return null;
        }
    }
    static ResultSet ResultOfPreparedStatement(Connection conn, String query, String parameter) {
        try {
            Connection myConnection = conn;
            if (myConnection == null) {
                System.out.println("Failed to get a connection, cannot execute query");
                return null;
            }

            PreparedStatement myStatement = myConnection.prepareStatement(query);
            myStatement.setString(1, parameter);
            ResultSet myRelation = myStatement.executeQuery();
            return myRelation;
        } catch (Exception exception) {
            System.out.println("Failed to get the data from the database" + exception.getMessage());
            return null;
        }
    }
    static ResultSet ResultOfCallableStatement(Connection conn, String query, String parameter) {
        try {
            Connection myConnection = conn;
            if (myConnection == null) {
                System.out.println("Failed to get a connection, cannot execute query");
                return null;
            }

            CallableStatement myStatement = myConnection.prepareCall(query);
            myStatement.setString(1, parameter);
            ResultSet myRelation = myStatement.executeQuery();
            return myRelation;
        } catch (Exception exception) {
            System.out.println("Failed to get the data from the database" + exception.getMessage());
            return null;
        }
    }
}
