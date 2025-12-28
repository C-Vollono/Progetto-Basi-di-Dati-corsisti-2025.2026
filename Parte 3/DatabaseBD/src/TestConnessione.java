import Database.DatabaseConnection;

public class TestConnessione {
    public static void main(String[] args){
        var conn = DatabaseConnection.getConnection();

        if(conn !=null){
            System.out.println("OK");
        }else {
            System.out.println("NOT OK");
        }
        DatabaseConnection.closeConnection();
    }
}
