
package Factory;
import java.sql.Connection;
import java.sql.DriverManager;
public class ConexaoFactory {
    public static Connection conectar(){
    try { 
        return
                DriverManager.getConnection(
                "jdbc:mysql://127.0.0.1:3306/biblioteca",
                        "root",
                        "26758244_Aa"
                );
    } catch(Exception e) {
        e.printStackTrace();
    return null;
    }
    }
    
    
}
