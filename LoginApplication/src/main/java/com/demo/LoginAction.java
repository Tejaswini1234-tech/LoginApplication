package com.demo;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import com.opensymphony.xwork2.ActionSupport;

public class LoginAction extends ActionSupport {

    private String username;
    private String password;
    private String name;

    public String execute() {

        Connection conn = null;

        try {
        	
        	String URL = "jdbc:mysql://localhost/struts_tutorial";
            //Load Driver (optional in newer versions but safe)
            Class.forName("com.mysql.cj.jdbc.Driver");

            //DB Connection
            conn = DriverManager.getConnection(
               URL,
                "root",
                "root123"
            );

            //SQL Query
            String sql = "SELECT name FROM login WHERE username=? AND password=?";
            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setString(1, username);
            ps.setString(2, password);

            ResultSet rs = ps.executeQuery();

            //If user exists
            if (rs.next()) {

                name = rs.getString("name");

                // admin login
                if ("admin".equals(username)) {
                    return "admin";
                }

                //normal user login
                else {
                    return "user";
                }
            }

            //if user not found
            else {
                return ERROR;
            }

        } catch (Exception e) {
            e.printStackTrace();
            return ERROR;
        } finally {
            //Close connection
            if (conn != null) {
                try {
                    conn.close();
                } catch (Exception e) {}
            }
        }
    }


    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}