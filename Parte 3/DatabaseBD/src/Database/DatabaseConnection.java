package Database;

import java.sql.*;


//Classe per la gestione della connessione al Database
public class DatabaseConnection {
    private static Connection connection;

    private static final String URL = "jdbc:mysql://localhost:3306/DatabaseBD";
    private static final String USER = "root";
    private static final String PASSWORD = "root";

    public static Connection getConnection(){
        try{
            if(connection == null || connection.isClosed()){
                Class.forName("com.mysql.cj.jdbc.Driver");
                connection = DriverManager.getConnection(URL, USER, PASSWORD);
                System.out.println("Connessione al database riuscita!");
            }
        } catch (ClassNotFoundException e){
            System.out.println("Driver JDBC non trovato: " + e.getMessage());
        }catch (SQLException e){
            System.out.println("Errore nella connessione: " + e.getMessage());
        }
        return connection;
    }

    public static void closeConnection(){
        try{
            if(connection != null && !connection.isClosed()){
                connection.close();
                System.out.println("Connessione interrotta!");
            }
        } catch(SQLException e){
            System.out.println("Errore nella connessione in chiusura:" + e.getMessage());
        }
    }
}
