/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package jdbc1;

import java.sql.*;
public class Dao {
    
    public Connection dbconnection() throws ClassNotFoundException, SQLException
    {
        Class.forName("org.postgresql.Driver");
       Connection c= DriverManager.getConnection("jdbc:postgresql://localhost:5432/aqsa","postgres","sabira");
        return c;
    }
  

    public void insert(int st_id, String st_name, int mark) throws ClassNotFoundException, SQLException {
       Connection c=dbconnection();
       PreparedStatement ps=c.prepareStatement("insert into student2 values(?,?,?)");
       ps.setString(2, st_name);
       ps.setInt(1, st_id);
        ps.setInt(3, mark);
       int res= ps.executeUpdate();
       if(res>0)
       {
           System.out.println("inserted");
       }
        else
        {
           System.out.println("not inserted");
        }
    }
        public void updatet(int st_id,String st_name) throws ClassNotFoundException, SQLException
        {
            Connection c=dbconnection();
            PreparedStatement ps=c.prepareStatement("update student2 set st_name=? where st_id=?");
            ps.setString(1, st_name);
            ps.setInt(2, st_id);
           int res= ps.executeUpdate();
           if(res>0)
           {
               System.out.println("updated");
           }
           else
           {
               System.out.println("not updated");
           }
         
        }
    public void delete(String st_name) throws ClassNotFoundException, SQLException
    {
          Connection c=dbconnection();
            PreparedStatement ps=c.prepareStatement("delete from student2 where st_name =?");
            ps.setString(1,st_name);
            int res=ps.executeUpdate();
            if(res>0)
            {
                System.out.println("deleted");
            }
            else
            {
                System.out.println("not deleted");
            }
    }

    void update(int id, String name) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    
    
}