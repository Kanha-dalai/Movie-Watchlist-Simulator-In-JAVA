import java.sql.*; 
import java.util.*;
public class App { 
 
    static String url = "jdbc:mysql://localhost:3306/movie"; 
    static String user = "root"; 
    static String pass = "kanha"; 
 
    public static void main(String[] args) { 
        Scanner sc = new Scanner(System.in);
        System.out.println("Welcome to Movie Watchlist Simulator.");
        while(true){
            System.out.println("Enter your choice in the movie watchlist portal");
            System.out.println("1.Add Movie \n2.View Movie \n3.Update Movie \n4.Delete Movie \n5.Exit");
            int ch = sc.nextInt();
            if(ch >= 5){
                System.out.println("Movie watchlist portal closed !! Thank You !!");
                break;
            }
            switch(ch){
                case 1:
                    sc.nextLine(); // consume newline
                    System.out.print("Enter movie name: ");
                    String name = sc.nextLine();

                    System.out.print("Enter genre: ");
                    String genre = sc.nextLine();

                    System.out.print("Enter rating(between 0-10): ");
                    double rating = sc.nextDouble();
                    sc.nextLine();
                    if(rating<0 || rating>10){
                        System.out.println("Invalid Input!");
                        break;
                    }

                    System.out.print("Enter status (Watched / Not watched): ");
                    String status = sc.nextLine();

                    insertMovie(name, genre, rating, status);
                    break;
                case 2 :
                    readMovie();
                    break;
                case 3 :
                    System.out.println("Enter the slno of movie : ");
                    int updsl=sc.nextInt();
                    System.out.println("Enter the new rating of the movie : ");
                    double updrat = sc.nextDouble();
                    sc.nextLine();
                    System.out.println("Enter the the status of the movie : ");
                    String updstatus=sc.nextLine();
                    updateMovie(updsl,updrat,updstatus);
                    break;
                case 4:
                    System.out.print("Enter movie sl number to delete: ");
                    int delSl = sc.nextInt();
                    deleteMovie(delSl);
                    break;
                default :
                    System.out.println("Invalid Input !");
            } 
        } 
        sc.close();
    } 
 
    // CREATE 
    static void insertMovie(String name, String genre, double rating,String status) { 
        String sql = "INSERT INTO watchlist (name,genre,rating,status) VALUES (?, ?, ?, ?)"; 
 
        try (Connection con = DriverManager.getConnection(url, user, pass); 
             PreparedStatement ps = con.prepareStatement(sql)) { 
 
            ps.setString(1, name); 
            ps.setString(2, genre);
            ps.setDouble(3, rating);
            ps.setString(4, status);
            ps.executeUpdate(); 
            System.out.println("Movie inserted successfully."); 
 
        } catch (Exception e) { 
            e.printStackTrace(); 
        } 
    } 
 
    // READ 
    static void readMovie() { 
        String sql = "SELECT * FROM watchlist"; 
 
        try (Connection con = DriverManager.getConnection(url, user, pass); 
             PreparedStatement ps = con.prepareStatement(sql); 
             ResultSet rs = ps.executeQuery()) { 
 
            System.out.println("---- Movie Watchlist Simulator ----"); 
            while (rs.next()) { 
                System.out.println( 
                    rs.getInt("sl") + " | " + 
                    rs.getString("name") + " | " + 
                    rs.getString("genre") + " | " +
                    rs.getDouble("rating") + " | " +
                    rs.getString("status") 
                ); 
            } 
 
        } catch (Exception e) { 
            e.printStackTrace(); 
        } 
    } 
 
    // UPDATE 
    static void updateMovie(int sl, double rating, String status) { 
        String sql = "UPDATE watchlist SET rating = ?, status = ? WHERE sl = ?"; 
 
        try (Connection con = DriverManager.getConnection(url, user, pass); 
             PreparedStatement ps = con.prepareStatement(sql)) { 
 
            ps.setDouble(1, rating); 
            ps.setString(2, status);
            ps.setInt(3, sl);
            ps.executeUpdate(); 
            System.out.println("Movie updated"); 
 
        } catch (Exception e) { 
            e.printStackTrace(); 
        } 
    } 
 
    // DELETE 
    static void deleteMovie(int sl) { 
        String sql = "DELETE FROM watchlist WHERE sl = ?"; 
 
        try (Connection con = DriverManager.getConnection(url, user, pass); 
             PreparedStatement ps = con.prepareStatement(sql)) { 
 
            ps.setInt(1, sl); 
            ps.executeUpdate(); 
            System.out.println("Movie deleted"); 
 
        } catch (Exception e) { 
            e.printStackTrace(); 
        } 
    } 
}