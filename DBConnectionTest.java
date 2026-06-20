package com.fashionstore.util;

import java.sql.Connection;

public class DBConnectionTest {

    public static void main(String[] args) {

        System.out.println("Testing database connection...");

        Connection conn = DBConnection.getConnection();

        if (conn != null) {
            System.out.println("✅ SUCCESS: Database Connected!");
        } else {
            System.out.println("❌ FAILED: Database NOT Connected!");
        }
    }
}