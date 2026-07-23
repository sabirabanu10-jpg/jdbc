/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package jdbc1;

import java.security.Provider.Service;
import java.util.Scanner;
import java.sql.*;

/**
 *
 * @author hp
 */
public class Jdbc1 {

     Scanner sc=new Scanner(System.in);
       Scanner se=new Scanner(System.in);
    public static void main(String[] args) throws ClassNotFoundException, SQLException {
        
      
       Jdbc1 jd=new Jdbc1();
       jd.menu();
        
       
    }
       
       void  menu() throws ClassNotFoundException, SQLException
       {
            Service1 ser=new Service1();
            int choice;
            do{
                
                System.out.println("**Student menu**");
                System.out.println("1.INSERT");
                System.out.println("2.UPDATE");
                System.out.println("3.DELETE");
                System.out.println("4.EXIT");
           System.out.println("enter the choice:");
           choice=sc.nextInt();
           switch(choice)
           {
               case 1:
               {
                    System.out.println("enter the name");
        String name=se.nextLine();
       System.out.println("enter the id");
       int id=sc.nextInt();
           System.out.println("enter the mark");
           int mark=sc.nextInt();
            ser.insert(name, id, mark);
            break;
                   
               }
               case 2:
               {
                   System.out.println("enter the name");
        String name=se.nextLine();
       System.out.println("enter the id");
       int id=sc.nextInt();
       ser.updatet(id, name);
       break;
               }
               case 3:
               {
           
        System.out.println("enter the name");
        String name=se.nextLine();
         ser.delete(name);
         break;
       
               }
               case 4:
               {
                   System.out.println("exit");
                   break;
               }
           }
    
            }while(choice!=4);
       
       }
}
    

