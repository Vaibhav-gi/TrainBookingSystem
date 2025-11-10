package com.pack1;

import java.sql.Connection;
import java.sql.PreparedStatement;

public class UserRegistrationDAO 
{
    public int insertUser(UserBean ub)
    {
        int rowCount = 0;
        try {
            Connection con = DBConnect.connect();
            PreparedStatement pstmt = con.prepareStatement("INSERT INTO validation VALUES (?, ?)");
            pstmt.setString(1, ub.getU_name());
            pstmt.setString(2, ub.getU_pass());
            rowCount = pstmt.executeUpdate();
        } 
        catch (Exception e) {
            e.printStackTrace();
        }
        return rowCount;
    }
}
