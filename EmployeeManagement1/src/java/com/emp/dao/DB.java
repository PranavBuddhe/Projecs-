/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.emp.dao;

import java.sql.*;
public class DB {
    
    public static Connection con = null;
    public static Connection getcon(){
        try{
            Class.forName("com.mysql.jdbc.Driver");
            con=DriverManager.getConnection("jdbc:mysql://localhost:3306/test","root","");
        }
        catch(Exception e){
            System.out.println(e);
            
        }
        return con;
    }
}
