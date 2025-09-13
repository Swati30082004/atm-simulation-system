//1.create connection

package bank.mangment.system;
import java.sql.*;


public class Conn {
    Connection c;
    Statement s;
    public Conn(){
        try{
           
            c=DriverManager.getConnection("jdbc:mysql:///bankmanagmentsystem","root","Swatia@1998");
            s=c.createStatement();
        
        } catch (Exception e){
            System.out.println(e);
        }
    }

    
   
}
