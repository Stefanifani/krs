package com.mycompany.krs;


import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author USER
 */
public class connection {
    /*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author User
 */

    final String host = "jdbc:mysql://localhost:3306/sistem_krs";
    final String username = "root";
    final String password = "";

    public Connection koneksi() {
        Connection connection = null;

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            connection = DriverManager.getConnection(host, username, password);
            System.out.println("Koneksi Berhasil!");
        } catch (ClassNotFoundException e) {
            System.err.println("Class Not Found : " + e.getMessage());
        } catch (SQLException e) {
            System.err.println("SQL Error : " + e.getMessage());
        }

        return connection;
    }

    Object readDB (String kolom, String tabel, String kondisi) {
        Connection con = koneksi();

        if (con != null) {
            try {
                String query = "SELECT " + kolom + " FROM " + tabel + " WHERE " + kondisi + ";";
                Statement st = con.createStatement();
                ResultSet rs = st.executeQuery(query);

                return rs;
            } catch (SQLException e) {
                System.err.println("SQL Error : " + e.getMessage());
            }
        }

        return null;
    }

    boolean createDB(String tabel, String kolom, String nilai) {
        Connection con = koneksi();

        if (con != null) {
            try {
                String query = "INSERT INTO " + tabel + " (" + kolom + ") VALUES (" + nilai + ");";
                Statement st = con.createStatement();
                st.executeUpdate(query);
                con.close();
                return true;
            } catch (SQLException e) {
                System.err.println("SQL Error : " + e.getMessage());
            }
        }

        return false;
    }

    boolean updateDB(String tabel, String set, String kondisi) {
        Connection con = koneksi();

        if (con != null) {
            try {
                String query = "UPDATE " + tabel + " SET " + set + " WHERE " + kondisi + ";";
                Statement st = con.createStatement();
                st.executeUpdate(query);
                con.close();
                return true;
            } catch (SQLException e) {
                System.err.println("SQL Error : " + e.getMessage());
            }
        }

        return false;
    }

    boolean deleteDB(String tabel, String kondisi) {
        Connection con = koneksi();

        if (con != null) {
            try {
                String query = "DELETE FROM " + tabel + " WHERE " + kondisi + ";";
                Statement st = con.createStatement();
                st.executeUpdate(query);
                con.close();
                return true;
            } catch (SQLException e) {
                System.err.println("SQL Error : " + e.getMessage());
            }
        }

        return false;
    }
}