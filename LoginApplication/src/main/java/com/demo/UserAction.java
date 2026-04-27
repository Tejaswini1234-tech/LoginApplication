package com.demo;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import com.opensymphony.xwork2.ActionSupport;

public class UserAction extends ActionSupport {

    private String username;
    private String password;
    private String name;

    private List<UserAction> userList = new ArrayList<>();

    Connection conn;

    //DB Connection
    public Connection getConnection() throws Exception {
        return DriverManager.getConnection(
            "jdbc:mysql://localhost/struts_tutorial","root","root123");
    }

    //ADD USER
    public String addUser() {
        try {
            conn = getConnection();
            String sql = "INSERT INTO login(username,password,name) VALUES(?,?,?)";
            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setString(1, username);
            ps.setString(2, password);
            ps.setString(3, name);

            ps.executeUpdate();

        } catch(Exception e) {
            e.printStackTrace();
        }
        return SUCCESS;
    }

    //VIEW USERS 
    public String getUsers() {
        try {
            conn = getConnection();
            String sql = "SELECT * FROM login";
            PreparedStatement ps = conn.prepareStatement(sql);

            ResultSet rs = ps.executeQuery();

            while(rs.next()) {
                UserAction u = new UserAction();
                u.setUsername(rs.getString("username"));
                u.setPassword(rs.getString("password"));
                u.setName(rs.getString("name"));

                userList.add(u);
            }

        } catch(Exception e) {
            e.printStackTrace();
        }
        return SUCCESS;
    }

    //UPDATE USER
    public String updateUser() {
        try {
            conn = getConnection();
            String sql = "UPDATE login SET password=?, name=? WHERE username=?";
            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setString(1, password);
            ps.setString(2, name);
            ps.setString(3, username);

            ps.executeUpdate();

        } catch(Exception e) {
            e.printStackTrace();
        }
        return SUCCESS;
    }

    //DELETE USER
    public String deleteUser() {
        try {
            conn = getConnection();
            String sql = "DELETE FROM login WHERE username=?";
            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setString(1, username);

            ps.executeUpdate();

        } catch(Exception e) {
            e.printStackTrace();
        }
        return SUCCESS;
    }

    // getters & setters
    public String getUsername() { return username; }
    public void setUsername(String username) { this.username = username; }

    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public List<UserAction> getUserList() { return userList; }
    public void setUserList(List<UserAction> userList) { this.userList = userList; }
}