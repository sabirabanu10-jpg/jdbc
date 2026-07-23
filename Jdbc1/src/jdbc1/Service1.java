/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package jdbc1;

import java.sql.SQLException;

/**
 *
 * @author hp
 */
public class Service1 {
    
    public void insert(String name,int id,int mark) throws ClassNotFoundException, SQLException
    {
        Dao  da=new Dao();
       da.insert(id, name, mark);
        
    }
    
   

    public void updatet(int id, String name) throws ClassNotFoundException, SQLException {
       Dao  da=new Dao();
        da.update(id, name);
    }
    public void delete(String st_name) throws ClassNotFoundException, SQLException
    {
        Dao da=new Dao();
        da.delete(st_name);
    }

   
}